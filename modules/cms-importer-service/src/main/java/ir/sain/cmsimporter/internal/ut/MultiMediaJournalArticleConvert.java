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
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.internal.ut.configuration.UTMultiMediaJournalArticleConvertConfiguration;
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
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.ut.configuration.UTMultiMediaJournalArticleConvertConfiguration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + UTOrganizationService.JOURNAL_KEY,
		"cms.importer.convert.resource.key=" + UTLinkListJournalArticleConvert.KEY
	},
	service = ConvertProcess.class
)
public class MultiMediaJournalArticleConvert
	extends Liferay6BaseJournalConvert {

	public static final String KEY = "ut-multi-media-journal";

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
			"MultiMediaJournalArticleConvert has been Activated successfully");
		utMultiMediaJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				UTMultiMediaJournalArticleConvertConfiguration.class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call MultiMediaJournalArticleConvert.doConvert");

		_ddmStructureId =
			utMultiMediaJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			utMultiMediaJournalArticleConvertConfiguration.templateId();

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

				Element rootElement = XMLLUtil.readRootElement(content);

				Document document = SAXReaderUtil.createDocument();

				Element newRootElement = JournalUtil.getRootElement(
					document, XMLLUtil.getAvailableLocals(content));

				String lead = XMLLUtil.getFieldValue(rootElement, "lead");

				String author = XMLLUtil.getFieldValue(rootElement, "author");

				String contentField = XMLLUtil.getFieldValue(
					rootElement, "content");
				Element[] innerVideoElements = XMLLUtil.getElements(
					rootElement, "inner-video");
				Element[] simpleImagesElements = XMLLUtil.getElements(
					rootElement, "simple-images");
				Element[] imagesElements = XMLLUtil.getElements(
					rootElement, "images");

				if (Validator.isNotNull(contentField)) {
					contentField = replaceOldLinks(contentField);
				}

				addDynamicElement(
					newRootElement, "lead", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), lead);

				addDynamicElement(
					newRootElement, "author", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					author);

				addDynamicElement(
					newRootElement, "content",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					contentField);

				addMultipleImageElements(
					newRootElement, "simple_images", simpleImagesElements,
					null);

				addMultipleImageElements(
					newRootElement, "images", imagesElements, null);

				for (Element innerVideoElement : innerVideoElements) {
					String innerVideoElementContent = XMLLUtil.getContent(
						innerVideoElement);

					if (Validator.isNotNull(innerVideoElementContent)) {
						String innerVideoContent = XMLLUtil.getFieldValue(
							innerVideoElement, "inner-content");
						String isAudio = XMLLUtil.getFieldValue(
							innerVideoElement, "is-audio");

						Element newInnerVideoElement =
							addDynamicDocumentElement(
								newRootElement, "inner_video",
								JournalUtil.DOCUMENT_TYPE_DOCUMENT,
								JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
								JournalUtil.ELEMENT_INDEX_TYPE_NONE,
								getInstanceId(),
								getLiferayFileEntry(innerVideoElementContent));

						addDynamicElement(
							newInnerVideoElement, "inner_content",
							JournalUtil.ELEMENT_TYPE_TEXT_AREA,
							JournalUtil.ELEMENT_INDEX_TYPE_TEXT,
							getInstanceId(), innerVideoContent);

						addDynamicElement(
							newInnerVideoElement, "is_audio",
							JournalUtil.ELEMENT_TYPE_BOOLEAN,
							JournalUtil.ELEMENT_INDEX_TYPE_NONE,
							getInstanceId(), isAudio);
					}
				}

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

	protected volatile UTMultiMediaJournalArticleConvertConfiguration
		utMultiMediaJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "2485353";

	private static final Log _log = LogFactoryUtil.getLog(
		MultiMediaJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}