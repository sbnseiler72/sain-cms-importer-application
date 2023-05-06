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
import ir.sain.cmsimporter.internal.basu.configuration.BasuUniversitySeminarJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.Map;

/**
 * @author Nader Jafari
 */
@Component(
        immediate = true,
//        enabled = false,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.basu.configuration.BasuUniversitySeminarJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + BasuUniversityOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + BasuUniversitySeminarJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
public class BasuUniversitySeminarJournalArticleConvert extends Liferay6BaseJournalConvert {

	static final String KEY = "basu-university-seminar";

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
		_log.warn(
				this.getClass(
				).getName() + " has been Activated successfully");
		_basuUniversitySeminarJournalArticleConvertConfiguration =
				ConfigurableUtil.createConfigurable(
						BasuUniversitySeminarJournalArticleConvertConfiguration.class,
						properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
			throws Exception {

		_log.warn("Call BasuUniversitySeminarJournalArticleConvert.doConvert");

		_ddmStructureId =
				_basuUniversitySeminarJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
				_basuUniversitySeminarJournalArticleConvertConfiguration.templateId();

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

				String[] availableLocales = XMLLUtil.getAvailableLocals(
						content);

				Element rootElement = XMLLUtil.readRootElement(content);
				Document document = SAXReaderUtil.createDocument();

				Element newRootElement = JournalUtil.getRootElement(
						document, availableLocales);

				Map<String, String> partType = XMLLUtil.getFieldValuesMap(
						rootElement, "partType");

				addDynamicElement(
						newRootElement, "partType", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partType);

				Map<String, String> partSection = XMLLUtil.getFieldValuesMap(
						rootElement, "partSection");

				addDynamicElement(
						newRootElement, "partSection", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partSection);

				Map<String, String> partAbstract = XMLLUtil.getFieldValuesMap(
						rootElement, "partAbstract");

				addDynamicElement(
						newRootElement, "partAbstract", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partAbstract);

				Map<String, String> partName = XMLLUtil.getFieldValuesMap(
						rootElement, "partName");

				addDynamicElement(
						newRootElement, "partName", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partName);

				Map<String, String> partSupervisors = XMLLUtil.getFieldValuesMap(
						rootElement, "partSupervisors");

				addDynamicElement(
						newRootElement, "partSupervisors", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partSupervisors);

				Map<String, String> partAdvisory = XMLLUtil.getFieldValuesMap(
						rootElement, "partAdvisory");

				addDynamicElement(
						newRootElement, "partAdvisory", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partAdvisory);

				Map<String, String> partReferee = XMLLUtil.getFieldValuesMap(
						rootElement, "partReferee");

				addDynamicElement(
						newRootElement, "partReferee", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partReferee);

				Map<String, String> partDate = XMLLUtil.getFieldValuesMap(
						rootElement, "partDate");

				addDynamicElement(
						newRootElement, "partDate", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partDate);

				Map<String, String> partPlace = XMLLUtil.getFieldValuesMap(
						rootElement, "partPlace");

				addDynamicElement(
						newRootElement, "partPlace", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), partPlace);

				String partFile = XMLLUtil.getFieldValue(rootElement, "partFile");

				addDynamicDocumentElement(
						newRootElement, "partFile", JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						getLiferayFileEntry(partFile));

				_log.debug("Final Content: " + document.asXML());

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
			} catch (Exception e) {
				_log.error(e);
			}
		}

		_log.warn(
				"Completed - Finished Converting Journal Articles with size: " +
						journalArticleIds.length);
	}

	protected volatile BasuUniversitySeminarJournalArticleConvertConfiguration
			_basuUniversitySeminarJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "1832657";

	private static final Log _log = LogFactoryUtil.getLog(
			BasuUniversitySeminarJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}
