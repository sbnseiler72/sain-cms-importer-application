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
import ir.sain.cmsimporter.internal.iic.configuration.IICMessageJournalArticleConvertConfiguration;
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
                "ir.sain.cmsimporter.internal.iic.configuration.IICMessageJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        immediate = true,
//		enabled = false,
        property = {
                "cms.importer.source.organization.key=" + IICOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + IICMessageJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)

// ساختار پیام بیمه ، نشریه چشم انداز نو
public class IICMessageJournalArticleConvert extends Liferay6BaseJournalConvert {
	public static final String KEY = "iic-message";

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
		Class<? extends IICMessageJournalArticleConvert> selClass = getClass();

		_log.warn(selClass.getName() + " has been Activated successfully");

		iicMessageJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				IICMessageJournalArticleConvertConfiguration.class, properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call " + getClass().getName() + "  doConvert ");

		_ddmStructureId =
			iicMessageJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			iicMessageJournalArticleConvertConfiguration.templateId();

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

				Map<String, String> nashrieSecondTitle =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-second-title");

				String nashriePicture = XMLLUtil.getFieldValue(
					rootElement, "nashrie-picture");

				Map<String, String> nashrieContent = XMLLUtil.getFieldValuesMap(
					rootElement, "nashrie-content");

				Map<String, String> nashrieIssue = XMLLUtil.getFieldValuesMap(
					rootElement, "nashrie-issue");

				Map<String, String> nashrieReleasedate =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-releasedate");

				String nashrieFile = XMLLUtil.getFieldValue(
					rootElement, "nashrie-file");

				Map<String, String> nashrieNumberofpages =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-numberofpages");

				Map<String, String> nashrieConcessionaire =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-concessionaire");

				Map<String, String> nashrieManagingDirectoEditor =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-managing-directo-editor");

				Map<String, String> nashriePrinting =
					XMLLUtil.getFieldValuesMap(rootElement, "nashrie-printing");

				Map<String, String> nashrieCirculation =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-circulation");

				Map<String, String> nashrieEditor = XMLLUtil.getFieldValuesMap(
					rootElement, "nashrie-editor");

				Map<String, String> nashrieReporter =
					XMLLUtil.getFieldValuesMap(rootElement, "nashrie-reporter");

				Map<String, String> nashrieTypicalreader =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-typicalreader");

				Map<String, String> nashrieCompositor =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-compositor");

				Map<String, String> nashrieImportnatTitles =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-importnat-titles");

				Map<String, String> nashrieDescription =
					XMLLUtil.getFieldValuesMap(
						rootElement, "nashrie-description");

				if (nashrieContent != null) {
					nashrieContent = replaceOldLinks(nashrieContent);
				}

				addDynamicElement(
					newRootElement, "nashrie_second_title",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieSecondTitle);

				addDynamicDocumentElement(
					newRootElement, "nashrie_picture",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(nashriePicture));

				addDynamicElement(
					newRootElement, "nashrie_content",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieContent);

				addDynamicElement(
					newRootElement, "nashrie_issue",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieIssue);

				addDynamicElement(
					newRootElement, "nashrie_releasedate",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieReleasedate);

				addDynamicDocumentElement(
					newRootElement, "nashrie_picture",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(nashriePicture));

				addDynamicDocumentElement(
					newRootElement, "nashrie_file",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(nashrieFile));

				addDynamicElement(
					newRootElement, "nashrie_numberofpages",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieNumberofpages);

				addDynamicElement(
					newRootElement, "nashrie_concessionaire",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieConcessionaire);

				addDynamicElement(
					newRootElement, "nashrie_managing_directo_editor",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieManagingDirectoEditor);

				addDynamicElement(
					newRootElement, "nashrie_printing",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashriePrinting);

				addDynamicElement(
					newRootElement, "nashrie_circulation",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieCirculation);

				addDynamicElement(
					newRootElement, "nashrie_editor",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieEditor);

				addDynamicElement(
					newRootElement, "nashrie_reporter",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieReporter);

				addDynamicElement(
					newRootElement, "nashrie_typicalreader",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieTypicalreader);

				addDynamicElement(
					newRootElement, "nashrie_compositor",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieCompositor);

				addDynamicElement(
					newRootElement, "nashrie_importnat_titles",
					JournalUtil.ELEMENT_TYPE_TEXT_BOX,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieImportnatTitles);

				addDynamicElement(
					newRootElement, "nashrie_description",
					JournalUtil.ELEMENT_TYPE_TEXT_BOX,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					nashrieDescription);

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

	protected volatile IICMessageJournalArticleConvertConfiguration
		iicMessageJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "27960";

	private static final Log _log = LogFactoryUtil.getLog(
		IICMessageJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}