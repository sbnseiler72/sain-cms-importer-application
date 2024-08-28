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

package ir.sain.cmsimporter.internal.scu;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.internal.scu.configuration.SCUQuickAccessLinkJournalArticleConvertConfiguration;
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
                "ir.sain.cmsimporter.internal.scu.configuration.SCUQuickAccessLinkJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + SCUOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + SCUQuickAccessLinkJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
public class SCUQuickAccessLinkJournalArticleConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "scu-quick-access-link";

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
		journalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				SCUQuickAccessLinkJournalArticleConvertConfiguration.class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call " + getClass().getName() + " doConvert");

		_ddmStructureId = journalArticleConvertConfiguration.structureId();
		_ddmTemplateId = journalArticleConvertConfiguration.templateId();

		_log.info("_ddmStructureId = " + _ddmStructureId);
		_log.info("_ddmTemplateId = " + _ddmTemplateId);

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

				validateSourceJournalArticle(
					sourceJournalArticle, _SRC_STRUCTURE_ID);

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

				Element[] groupNames = XMLLUtil.getElements(
					rootElement, "groupName");

				for (Element groupNameElement : groupNames) {
					Map<String, String> linkNameMap =
						XMLLUtil.getFieldDynamicContentMap(groupNameElement);

					Map<String, String> groupURLMap =
						XMLLUtil.getFieldValuesMap(
							groupNameElement, "groupUrl");

					Map<String, String> replacedGroupURLMap = new HashMap<>();

					_log.warn("groupURLMap = " + groupURLMap);
					_log.warn("linkNameMap = " + linkNameMap);

					for (Map.Entry<String, String> entry :
							groupURLMap.entrySet()) {

						replacedGroupURLMap.put(
							entry.getKey(),
							getLiferayFileLink(entry.getValue(), true));
					}

					_log.warn("replacedGroupURLMap = " + replacedGroupURLMap);

					Element newGroupNameElement = addDynamicElement(
						newRootElement, "groupName",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						linkNameMap);

					addDynamicElement(
						newGroupNameElement, "groupUrl",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						replacedGroupURLMap);

					Element[] submenuNames = XMLLUtil.getElements(
						groupNameElement, "submenuName");

					for (Element submenuNameElement : submenuNames) {
						Map<String, String> submenuNameMap =
							XMLLUtil.getFieldDynamicContentMap(
								submenuNameElement);

						Map<String, String> submenuURLMap =
							XMLLUtil.getFieldValuesMap(
								groupNameElement, "submenuUrl");

						Map<String, String> replacedsubMenuURLMap =
							new HashMap<>();

						_log.warn("submenuNameMap = " + submenuNameMap);
						_log.warn("submenuURLMap = " + submenuURLMap);

						for (Map.Entry<String, String> entry :
								submenuURLMap.entrySet()) {

							replacedsubMenuURLMap.put(
								entry.getKey(),
								getLiferayFileLink(entry.getValue(), true));
						}

						Element newsubMenuNameElement = addDynamicElement(
							newGroupNameElement, "submenuName",
							JournalUtil.ELEMENT_TYPE_TEXT,
							JournalUtil.ELEMENT_INDEX_TYPE_TEXT,
							getInstanceId(), submenuNameMap);

						addDynamicElement(
							newsubMenuNameElement, "submenuUrl",
							JournalUtil.ELEMENT_TYPE_TEXT,
							JournalUtil.ELEMENT_INDEX_TYPE_TEXT,
							getInstanceId(), replacedsubMenuURLMap);
					}
				}

				_log.warn("Final Content: " + document.formattedString());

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

	protected volatile SCUQuickAccessLinkJournalArticleConvertConfiguration
		journalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "18140";

	private static final Log _log = LogFactoryUtil.getLog(
		SCUQuickAccessLinkJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}