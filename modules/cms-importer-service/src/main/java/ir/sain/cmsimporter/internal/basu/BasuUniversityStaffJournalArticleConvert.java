/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package ir.sain.cmsimporter.internal.basu;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.basu.configuration.BasuUniversityStaffJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;

import java.io.File;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

/**
 * @author Yousef Ghadiri
 */
@Component(
        immediate = true,
//        enabled = false,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.basu.configuration.BasuUniversityStaffJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + BasuUniversityOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + BasuUniversityStaffJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
public class BasuUniversityStaffJournalArticleConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "basu-university-staffs";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		_log.warn(getClass().getName() + " has been Activated successfully");
		basuUniversityStaffJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				BasuUniversityStaffJournalArticleConvertConfiguration.class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call BasuUniversityStaffJournalArticleConvert.doConvert");

		_ddmStructureId =
			basuUniversityStaffJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			basuUniversityStaffJournalArticleConvertConfiguration.templateId();

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_ddmStructureId);
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_ddmTemplateId);

		_ddmStructureKey = ddmStructure.getStructureKey();
		_ddmTemplateKey = ddmTemplate.getTemplateKey();

		//        Service contexts

		ServiceContext layoutPageTemplateEntryServiceContext =
			getServiceContext(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
			JournalFolder.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
			AssetDisplayPageEntry.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
			addOrFetchLayoutPageTemplateEntry(
				_ddmStructureId, ddmStructure.getName(getDefaultLocale()),
				organizationMap.getDesGroupId(),
				layoutPageTemplateEntryServiceContext);

		FileEntry defaultFileEntry = getDefaultFileEntry(organizationMap);

		String[] journalArticleIds = getJournalArticleIds(
			getSourceOrganizationCompanyId(), organizationMap.getSrcGroupId(),
			_SRC_STRUCTURE_ID);

		_log.warn(
			"STARTING Convert Journal Articles with size : " +
				journalArticleIds.length);

		for (String journalArticleId : journalArticleIds) {
			try {
				_log.warn(
					"START converting Journal Article Id: " + journalArticleId);

				SourceJournalArticle sourceJournalArticle = getJournalArticle(
					getSourceOrganizationCompanyId(),
					organizationMap.getSrcGroupId(), journalArticleId);

				if (journalMapLocalService.alreadyConverted(
						sourceJournalArticle.getExternalReferenceCode())) {

					continue;
				}

				ServiceContext journalServiceContext =
					getJournalArticleServiceContext(
						sourceJournalArticle, httpServletRequest);

				String smallImageURL = getSmallImageURL(sourceJournalArticle);
				File smallImageFile = getSmallImageFile(sourceJournalArticle);

				String content = sourceJournalArticle.getContent();

				String[] availableLocals = XMLLUtil.getAvailableLocals(content);

				Element rootElement = XMLLUtil.readRootElement(content);

				Document document = SAXReaderUtil.createDocument();

				Element newRootElement = JournalUtil.getRootElement(
					document, availableLocals);

				Element[] links = XMLLUtil.getElements(rootElement, "partName");

				for (Element linkElement : links) {
					Map<String, String> partNameMap =
						XMLLUtil.getFieldDynamicContentMap(linkElement);

					Element newInnerElement = addDynamicElement(
						newRootElement, "partName",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						partNameMap);

					String partImg = XMLLUtil.getFieldValue(
						linkElement, "partImg");

					FileEntry partImgFileEntry = defaultFileEntry;

					if (partImg != null) {
						partImgFileEntry = getLiferayFileEntry(partImg);
					}

					addDynamicDocumentElement(
						newInnerElement, "partImg",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						partImgFileEntry);

					Map<String, String> partPostMap =
						XMLLUtil.getFieldValuesMap(linkElement, "partPost");
					Map<String, String> replacedPartPostMap = new HashMap<>();

					for (Map.Entry<String, String> entry :
							partPostMap.entrySet()) {

						replacedPartPostMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					addDynamicElement(
						newInnerElement, "partPost",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedPartPostMap);

					Map<String, String> partEducationMap =
						XMLLUtil.getFieldValuesMap(
							linkElement, "partEducation");
					Map<String, String> replacedPartEducationMap =
						new HashMap<>();

					for (Map.Entry<String, String> entry :
							partEducationMap.entrySet()) {

						replacedPartEducationMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					addDynamicElement(
						newInnerElement, "partEducation",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedPartEducationMap);

					Map<String, String> partMailMap =
						XMLLUtil.getFieldValuesMap(linkElement, "partMail");
					Map<String, String> replacedPartMailMap = new HashMap<>();

					for (Map.Entry<String, String> entry :
							partMailMap.entrySet()) {

						replacedPartMailMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					addDynamicElement(
						newInnerElement, "partMail",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedPartMailMap);

					Map<String, String> partTelMap = XMLLUtil.getFieldValuesMap(
						linkElement, "partTel");
					Map<String, String> replacedPartTelMap = new HashMap<>();

					for (Map.Entry<String, String> entry :
							partTelMap.entrySet()) {

						replacedPartTelMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					addDynamicElement(
						newInnerElement, "partTel",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedPartTelMap);

					Map<String, String> partLocalTelMap =
						XMLLUtil.getFieldValuesMap(linkElement, "partLocalTel");
					Map<String, String> replacedPartLocalTelMap =
						new HashMap<>();

					for (Map.Entry<String, String> entry :
							partLocalTelMap.entrySet()) {

						replacedPartLocalTelMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					addDynamicElement(
						newInnerElement, "partLocalTel",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedPartLocalTelMap);
				}

				_log.warn("Final Content: " + document.asXML());

				journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					sourceJournalArticle.getExternalReferenceCode(), getKey(),
					organizationMap.getDesGroupId(), StringPool.BLANK,
					ddmStructure.getName(getDefaultLocale()),
					getFieldMap(sourceJournalArticle.getTitleMap()),
					getFieldMap(sourceJournalArticle.getDescriptionMap()),
					document.asXML(), _ddmStructureKey, _ddmStructureId,
					_ddmTemplateKey, sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					layoutPageTemplateEntry, true,
					((smallImageFile != null) && smallImageFile.exists()) ||
					Validator.isNotNull(smallImageURL),
					smallImageURL, smallImageFile, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn(
					"Finished converting of Journal Article with Id: " +
						journalArticleId);
			}
			catch (Exception exception) {
				_log.error(exception);
			}
		}

		_log.warn(
			"Completed - Finished Converting Journal Articles with size: " +
				journalArticleIds.length);
	}

	protected volatile BasuUniversityStaffJournalArticleConvertConfiguration
		basuUniversityStaffJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "1000564";

	private static final Log _log = LogFactoryUtil.getLog(
		BasuUniversityStaffJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}