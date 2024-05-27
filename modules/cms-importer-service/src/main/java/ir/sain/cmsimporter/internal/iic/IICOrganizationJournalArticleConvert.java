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
import ir.sain.cmsimporter.internal.iic.configuration.IICOrganizationJournalArticleConvertConfiguration;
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
                "ir.sain.cmsimporter.internal.iic.configuration.IICOrganizationJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        immediate = true,
//        enabled = false,
        property = {
                "cms.importer.source.organization.key=" + IICOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + IICOrganizationJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
//ساختار نیروی انسانی-جایگاه سازمانی
public class IICOrganizationJournalArticleConvert extends Liferay6BaseJournalConvert {
	public static final String KEY = "iic-organization";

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
		Class<? extends IICOrganizationJournalArticleConvert> selClass =
			getClass();

		_log.warn(selClass.getName() + " has been Activated successfully");

		iicOrganizationJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				IICOrganizationJournalArticleConvertConfiguration.class,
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
			iicOrganizationJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			iicOrganizationJournalArticleConvertConfiguration.templateId();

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

				Map<String, String> jobTitle = XMLLUtil.getFieldValuesMap(
					rootElement, "job-title");

				Map<String, String> unitManager = XMLLUtil.getFieldValuesMap(
					rootElement, "unit-manager");

				Map<String, String> semat = XMLLUtil.getFieldValuesMap(
					rootElement, "semat");

				String managerPortrait = XMLLUtil.getFieldValue(
					rootElement, "manager-portrait");

				//edu history and edu item
				Map<String, String> eduHistory = XMLLUtil.getFieldValuesMap(
					rootElement, "edu-history");

				Element eduHistoryElement = XMLLUtil.getElement(
					rootElement, "edu-history");

				Element[] eduItemElements = XMLLUtil.getElements(
					eduHistoryElement, "edu-item");

				//work history and working item
				Map<String, String> workingHistory = XMLLUtil.getFieldValuesMap(
					rootElement, "work-history");

				Element workingHistoryElement = XMLLUtil.getElement(
					rootElement, "work-history");

				Element[] workingItemElements = XMLLUtil.getElements(
					workingHistoryElement, "work-item");

				//taghdir history and taghdir item
				Map<String, String> taghdirHistory = XMLLUtil.getFieldValuesMap(
					rootElement, "taghdir-history");

				Element taghdirHistoryElement = XMLLUtil.getElement(
					rootElement, "taghdir-history");

				Element[] taghdirItemElements = XMLLUtil.getElements(
					taghdirHistoryElement, "taghdir-item");

				//taghdir history and taghdir item
				Map<String, String> talifHistory = XMLLUtil.getFieldValuesMap(
					rootElement, "talif-history");

				Element talifHistoryElement = XMLLUtil.getElement(
					rootElement, "talif-history");

				Element[] talifItemElements = XMLLUtil.getElements(
					talifHistoryElement, "talif-item");

				//other history and oitem
				Element[] otherHistoryElements = XMLLUtil.getElements(
					rootElement, "other-history");

				for (Element otherHistoryElement : otherHistoryElements) {
					Map<String, String> otherHistory =
						XMLLUtil.getFieldDynamicContentMap(otherHistoryElement);

					Element[] oitemItemElements = XMLLUtil.getElements(
						otherHistoryElement, "oitem");

					Element addOtherHistoryElement = addDynamicElement(
						newRootElement, "other_history",
						JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						otherHistory);

					addMultipleDynamicElements(
						addOtherHistoryElement, "oitem", oitemItemElements);
				}

				Map<String, String> phoneNumber = XMLLUtil.getFieldValuesMap(
					rootElement, "phone-number");

				Map<String, String> email = XMLLUtil.getFieldValuesMap(
					rootElement, "email");

				Map<String, String> faxNumber = XMLLUtil.getFieldValuesMap(
					rootElement, "fax-number");

				addDynamicElement(
					newRootElement, "job_title", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					jobTitle);

				addDynamicElement(
					newRootElement, "unit_manager",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					unitManager);

				addDynamicElement(
					newRootElement, "semat", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					semat);

				addDynamicDocumentElement(
					newRootElement, "manager_portrait",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(managerPortrait));

				Element addEduHistoryElement = addDynamicElement(
					newRootElement, "edu_history",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					eduHistory);

				addMultipleDynamicElements(
					addEduHistoryElement, "edu_item", eduItemElements);

				Element addWorkHistoryElement = addDynamicElement(
					newRootElement, "work_history",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					workingHistory);

				addMultipleDynamicElements(
					addWorkHistoryElement, "work_item", workingItemElements);

				Element addTaghdirHistoryElement = addDynamicElement(
					newRootElement, "taghdir_history",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					taghdirHistory);

				addMultipleDynamicElements(
					addTaghdirHistoryElement, "taghdir_item",
					taghdirItemElements);

				Element addTalifHistoryElement = addDynamicElement(
					newRootElement, "talif_history",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					talifHistory);

				addMultipleDynamicElements(
					addTalifHistoryElement, "talif_item", talifItemElements);

				addDynamicElement(
					newRootElement, "phone-number",
					JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					phoneNumber);

				addDynamicElement(
					newRootElement, "email", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					email);

				addDynamicElement(
					newRootElement, "fax-number", JournalUtil.ELEMENT_TYPE_TEXT,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					faxNumber);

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

	protected volatile IICOrganizationJournalArticleConvertConfiguration
		iicOrganizationJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "14722";

	private static final Log _log = LogFactoryUtil.getLog(
		IICOrganizationJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}
