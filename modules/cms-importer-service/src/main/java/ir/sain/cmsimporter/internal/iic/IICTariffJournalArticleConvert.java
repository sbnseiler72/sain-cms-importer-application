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
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.iic.configuration.IICTariffJournalArticleConvertConfiguration;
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
                "ir.sain.cmsimporter.internal.iic.configuration.IICTariffJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        immediate = true,
//		enabled = false,
        property = {
                "cms.importer.source.organization.key=" + IICOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + IICTariffJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)

//ساختار بخشنامه ها و تعرفه ها
public class IICTariffJournalArticleConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "iic-tariff";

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
		Class<? extends IICTariffJournalArticleConvert> selClass = getClass();

		_log.warn(selClass.getName() + " has been Activated successfully");

		iicTariffJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				IICTariffJournalArticleConvertConfiguration.class, properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call " + getClass().getName() + "  doConvert ");

		_ddmStructureId =
			iicTariffJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			iicTariffJournalArticleConvertConfiguration.templateId();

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

				Map<String, String> bnNo = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-no");

				Map<String, String> bnDate = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-date");

				Map<String, String> bnTopic = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-topic");

				Map<String, String> bnExecutionTime =
					XMLLUtil.getFieldValuesMap(
						rootElement, "bn-execution-time");

				Map<String, String> bnContacts = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-contacts");

				Map<String, String> bnPublisher = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-publisher");

				Map<String, String> contentField = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-content");

				Map<String, String> bnIdNumber = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-id-number");

				Map<String, String> bnSignature = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-signature");

				Element[] filesElements = XMLLUtil.getElements(
					rootElement, "bn-attachment");

				Element[] bnAttachments = XMLLUtil.getElements(
					rootElement, "bn-attachment");

				for (Element bnAttachmentElement : bnAttachments) {
					String bnAttachment = XMLLUtil.getFieldDynamicContent(
						bnAttachmentElement);

					Map<String, String> bnFileName = XMLLUtil.getFieldValuesMap(
						bnAttachmentElement, "bn-file-name");

					Element newBnAttachmentElement = addDynamicDocumentElement(
						newRootElement, "bn_attachment",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						getLiferayFileEntry(bnAttachment));

					addDynamicElement(
						newBnAttachmentElement, "bn_file_name",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						bnFileName);
				}

				Map<String, String> bnCopy = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-copy");

				Map<String, String> bnDescription = XMLLUtil.getFieldValuesMap(
					rootElement, "bn-description");

				if (contentField != null) {
					contentField = replaceOldLinks(contentField);
				}

				addDynamicElement(
					newRootElement, "bn_no", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), bnNo);

				addDynamicElement(
					newRootElement, "bn_date", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnDate);

				addDynamicElement(
					newRootElement, "bn_topic", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnTopic);

				addDynamicElement(
					newRootElement, "bn_execution_time",
					JournalUtil.ELEMENT_TYPE_TEXT_BOX,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnExecutionTime);

				addDynamicElement(
					newRootElement, "bn_contacts",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnContacts);

				addDynamicElement(
					newRootElement, "bn_publisher",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnPublisher);

				addDynamicElement(
					newRootElement, "bn_content",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					contentField);

				addDynamicElement(
					newRootElement, "bn_id_number",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnIdNumber);

				addDynamicElement(
					newRootElement, "bn_signature",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnSignature);

				addMultipleDocumentElements(
					newRootElement, "bn_attachment", filesElements,
					defaultFileEntry);

				addDynamicElement(
					newRootElement, "bn_copy",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnCopy);

				addDynamicElement(
					newRootElement, "bn_description",
					JournalUtil.ELEMENT_TYPE_TEXT_BOX,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					bnDescription);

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

	protected volatile IICTariffJournalArticleConvertConfiguration
		iicTariffJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "25874";

	private static final Log _log = LogFactoryUtil.getLog(
		IICTariffJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}