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

package ir.sain.cmsimporter.internal.ut;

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
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.internal.ut.configuration.UTSimpleLinkJournalArticleConvertConfiguration;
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
 * @author Nader Jafari
 */
@Component(
        immediate = true,
//        enabled = false,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.ut.configuration.UTSimpleLinkJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + UTOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + UTSimpleLinkJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
public class UTSimpleLinkJournalArticleConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "ut-simple-link";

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
			"UTSimpleLinkJournalArticleConvert has been Activated " +
				"successfully");
		utSimpleLinkJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				UTSimpleLinkJournalArticleConvertConfiguration.class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call UTSimpleLinkJournalArticleConvert.doConvert");

		_ddmStructureId =
			utSimpleLinkJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			utSimpleLinkJournalArticleConvertConfiguration.templateId();

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_ddmStructureId);
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_ddmTemplateId);

		_ddmStructureKey = ddmStructure.getStructureKey();

		FileEntry defaultFileEntry = getDefaultFileEntry(organizationMap);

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

				switch (sourceJournalArticle.getTemplateId()) {
					case "37465078":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId37465078());
					case "37830732":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId37830732());
					case "37831320":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId37831320());
					case "38023418":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId38023418());
					case "38882213":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId38882213());
					case "45572849":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId45572849());
					case "58765215":
						ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
							utSimpleLinkJournalArticleConvertConfiguration.
								templateId58765215());
				}

				_ddmTemplateKey = ddmTemplate.getTemplateKey();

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

				Element[] names = XMLLUtil.getElements(rootElement, "name");

				String hasCAS = XMLLUtil.getFieldValue(rootElement, "has-cas");

				String notIEMessage = XMLLUtil.getFieldValue(
					rootElement, "not-ie-message");

				for (Element nameElement : names) {
					Map<String, String> linkNameMap =
						XMLLUtil.getFieldDynamicContentMap(nameElement);

					Map<String, String> linkURLMap = XMLLUtil.getFieldValuesMap(
						nameElement, "link");

					Element linkElement = XMLLUtil.getElement(
						nameElement, "link");

					String boldTxt = XMLLUtil.getFieldValue(
						linkElement, "bold-txt");

					String redBG = XMLLUtil.getFieldValue(
						linkElement, "red-bg");

					String onlyIE = XMLLUtil.getFieldValue(
						linkElement, "only-ie");

					String lockIcon = XMLLUtil.getFieldValue(
						linkElement, "lock-icon");

					String cas = XMLLUtil.getFieldValue(linkElement, "cas");

					String limitedAccess = XMLLUtil.getFieldValue(
						linkElement, "limited-access");

					Element[] iconElements = XMLLUtil.getElements(
						nameElement, "icon");

					_log.warn("iconElements Elements " + iconElements.length);

					Map<String, String> replacedLinkURLMap = new HashMap<>();

					_log.warn("linkURLMap = " + linkURLMap);
					_log.warn("linkNameMap = " + linkNameMap);

					for (Map.Entry<String, String> entry :
							linkURLMap.entrySet()) {

						replacedLinkURLMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					_log.warn("replacedLinkURLMap = " + replacedLinkURLMap);

					Element newNameElement = addDynamicElement(
						newRootElement, "name", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						linkNameMap);

					Element newLinkElement = addDynamicElement(
						newNameElement, "link", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedLinkURLMap);

					addDynamicElement(
						newLinkElement, "bold_txt",
						JournalUtil.ELEMENT_TYPE_BOOLEAN,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						boldTxt);

					addDynamicElement(
						newLinkElement, "red_bg",
						JournalUtil.ELEMENT_TYPE_BOOLEAN,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						redBG);

					addDynamicElement(
						newLinkElement, "only_ie",
						JournalUtil.ELEMENT_TYPE_BOOLEAN,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						onlyIE);

					addDynamicElement(
						newLinkElement, "lock_icon",
						JournalUtil.ELEMENT_TYPE_BOOLEAN,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						lockIcon);

					addDynamicElement(
						newLinkElement, "cas", JournalUtil.ELEMENT_TYPE_BOOLEAN,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						cas);

					addDynamicElement(
						newLinkElement, "limited_access",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						limitedAccess);

					addMultipleDocumentElements(
						newNameElement, "icon", iconElements, defaultFileEntry);
				}

				addDynamicElement(
					newRootElement, "has_cas", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					hasCAS);

				addDynamicElement(
					newRootElement, "not_ie_message",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					notIEMessage);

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

	protected volatile UTSimpleLinkJournalArticleConvertConfiguration
		utSimpleLinkJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "37464890";

	private static final Log _log = LogFactoryUtil.getLog(
		UTSimpleLinkJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}