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
import ir.sain.cmsimporter.internal.basu.configuration.BasuUniversityLaboratoryJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;

import java.io.File;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

/**
 * @author Nader Jafari
 */
@Component(
        immediate = true,
//        enabled = false,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.basu.configuration.BasuUniversityLaboratoryJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + BasuUniversityOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + BasuUniversityLaboratoryJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
public class BasuUniversityLaboratoryJournalArticleConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "basu-university-laboratory";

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
			"BasuUniversityLaboratoryJournalArticleConvert has been " +
				"Activated successfully");
		basuUniversityLaboratoryJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				BasuUniversityLaboratoryJournalArticleConvertConfiguration.
					class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn(
			"Call BasuUniversityLaboratoryJournalArticleConvert.doConvert");

		_ddmStructureId =
			basuUniversityLaboratoryJournalArticleConvertConfiguration.
				structureId();
		_ddmTemplateId =
			basuUniversityLaboratoryJournalArticleConvertConfiguration.
				templateId();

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

				Map<String, String> groupName = XMLLUtil.getFieldValuesMap(
					rootElement, "group-name");

				addDynamicElement(
					newRootElement, "group_name", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					groupName);

				Map<String, String> labName = XMLLUtil.getFieldValuesMap(
					rootElement, "lab-name");

				addDynamicElement(
					newRootElement, "lab_name", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					labName);

				Map<String, String> sarparast = XMLLUtil.getFieldValuesMap(
					rootElement, "sarparast");

				addDynamicElement(
					newRootElement, "sarparast", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					sarparast);

				Map<String, String> martabeElmi = XMLLUtil.getFieldValuesMap(
					rootElement, "martabe-elmi");

				addDynamicElement(
					newRootElement, "martabe_elmi",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					martabeElmi);

				Map<String, String> tell = XMLLUtil.getFieldValuesMap(
					rootElement, "tell");

				addDynamicElement(
					newRootElement, "tell", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), tell);

				Map<String, String> tellDakheli = XMLLUtil.getFieldValuesMap(
					rootElement, "tell-dakheli");

				addDynamicElement(
					newRootElement, "tell_dakheli",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					tellDakheli);

				Map<String, String> email = XMLLUtil.getFieldValuesMap(
					rootElement, "email");

				addDynamicElement(
					newRootElement, "email", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					email);

				Map<String, String> homePage = XMLLUtil.getFieldValuesMap(
					rootElement, "home-page");

				addDynamicElement(
					newRootElement, "home_page", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					homePage);

				Map<String, String> karshenas = XMLLUtil.getFieldValuesMap(
					rootElement, "karshenas");

				addDynamicElement(
					newRootElement, "karshenas", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					karshenas);

				Map<String, String> kLink = XMLLUtil.getFieldValuesMap(
					rootElement, "k-link");

				addDynamicElement(
					newRootElement, "39o4", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					kLink);

				Map<String, String> tavanmandiha = XMLLUtil.getFieldValuesMap(
					rootElement, "tavanmandiha");

				if (tavanmandiha != null) {
					tavanmandiha = replaceOldLinks(tavanmandiha);
				}

				addDynamicElement(
					newRootElement, "tavanmandiha",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					tavanmandiha);

				Element[] imagesElements = XMLLUtil.getElements(
					rootElement, "pic");

				addMultipleImageElements(
					newRootElement, "pic", imagesElements, defaultFileEntry);

				Map<String, String> tozih = XMLLUtil.getFieldValuesMap(
					rootElement, "tozih");

				if (tozih != null) {
					tozih = replaceOldLinks(tozih);
				}

				addDynamicElement(
					newRootElement, "tozih", JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					tozih);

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
			}
			catch (Exception exception) {
				_log.error(exception);
			}
		}

		_log.warn(
			"Completed - Finished Converting Journal Articles with size: " +
				journalArticleIds.length);
	}

	protected volatile
		BasuUniversityLaboratoryJournalArticleConvertConfiguration
			basuUniversityLaboratoryJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "1126162";

	private static final Log _log = LogFactoryUtil.getLog(
		BasuUniversityLaboratoryJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}