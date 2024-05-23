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

package ir.sain.cmsimporter.internal.iic;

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
import ir.sain.cmsimporter.internal.iic.configuration.IICIndemnityJournalArticleConvertConfiguration;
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
 * @author Mokhtar Hatampoor
 */
@Component(
        configurationPid = {
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.iic.configuration.IICIndemnityJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        immediate = true,
//        enabled = false,
        property = {
                "cms.importer.source.organization.key=" + IICOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + IICArticleJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
//ساختار خسارت بزرگ پرداختی
public class IICIndemnityJournalArticleConvert extends Liferay6BaseJournalConvert {
	public static final String KEY = "iic-indemnity";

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
		Class<? extends IICIndemnityJournalArticleConvert> selClass =
			getClass();

		_log.warn(selClass.getName() + " has been Activated successfully");

		iicIndemnityJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				IICIndemnityJournalArticleConvertConfiguration.class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call " + getClass().getName() + "  doConvert ");

		_ddmStructureId =
			iicIndemnityJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			iicIndemnityJournalArticleConvertConfiguration.templateId();

		System.out.println("_ddmStructureId = " + _ddmStructureId);
		System.out.println("_ddmTemplateId = " + _ddmTemplateId);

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

				Map<String, String> indemnityTitle = XMLLUtil.getFieldValuesMap(
					rootElement, "indemnity-title");

				String indemnityPicture = XMLLUtil.getFieldValue(
					rootElement, "indemnity-picture");

				Map<String, String> indemnityPlace = XMLLUtil.getFieldValuesMap(
					rootElement, "indemnity-place");

				Map<String, String> indemnityDate = XMLLUtil.getFieldValuesMap(
					rootElement, "indemnity-date");

				Map<String, String> indemnityReason =
					XMLLUtil.getFieldValuesMap(rootElement, "indemnity-reason");

				Map<String, String> indemnityPayed = XMLLUtil.getFieldValuesMap(
					rootElement, "indemnity-payed");

				Map<String, String> indemnityInsurer =
					XMLLUtil.getFieldValuesMap(
						rootElement, "indemnity-insurer");

				Map<String, String> indemnityDescription =
					XMLLUtil.getFieldValuesMap(
						rootElement, "indemnity-description");

				if (indemnityDescription != null) {
					indemnityDescription = replaceOldLinks(
						indemnityDescription);
				}

				addDynamicElement(
					newRootElement, "indemnity_title",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityTitle);

				addDynamicDocumentElement(
					newRootElement, "indemnity_picture",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(indemnityPicture));

				addDynamicElement(
					newRootElement, "indemnity_place",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityPlace);

				addDynamicElement(
					newRootElement, "indemnity_date",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityDate);

				addDynamicElement(
					newRootElement, "indemnity_reason",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityReason);

				addDynamicElement(
					newRootElement, "indemnity_payed",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityPayed);

				addDynamicElement(
					newRootElement, "indemnity_insurer",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityInsurer);

				addDynamicElement(
					newRootElement, "indemnity_description",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					indemnityDescription);

				_log.info("Final Content: " + document.asXML());

				//				if (true) {
				//					continue;
				//				}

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

	protected volatile IICIndemnityJournalArticleConvertConfiguration
		iicIndemnityJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "18823";

	private static final Log _log = LogFactoryUtil.getLog(
		IICIndemnityJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}
