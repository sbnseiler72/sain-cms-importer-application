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

package ir.sain.cmsimporter.internal.auto;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.constants.DDMStructureConstants;
import com.liferay.dynamic.data.mapping.constants.DDMTemplateConstants;
import com.liferay.dynamic.data.mapping.model.DDMForm;
import com.liferay.dynamic.data.mapping.model.DDMFormLayout;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalServiceUtil;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalServiceUtil;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ClassNameLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.PwdGenerator;
import com.liferay.portal.kernel.util.TempFileEntryUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import com.liferay.upload.UniqueFileNameProvider;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.exception.NoSuchStructureMapException;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.model.StructureMap;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.StructureMapLocalService;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.UnicodePropertiesSettingUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.XMLParserUtil;
import ir.sain.cmsimporter.util.XSDToDDMFormConverter;

import java.io.File;
import java.io.IOException;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author S.Abolfazl Eftekhari
 */
@Component(
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + AutoOrganizationService.JOURNAL_KEY,
		"cms.importer.convert.resource.key=" + AutoJournalConvert.KEY
	},
	service = ConvertProcess.class
)
public class AutoJournalConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "auto-structure-template-journal";

	public String getInstanceId() {
		return PwdGenerator.getPassword(PwdGenerator.KEY3, 8, false);
	}

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public boolean isEnabled() {
		return super.isEnabled();
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws ClassNotFoundException, IOException, PortalException,
			   SQLException {

		_log.warn("Call AutoJournalConvert.doConvert");

		try {
			ServiceContext ddmStrutureServiceContext = getServiceContext(
				DDMStructure.class.getName(), httpServletRequest);

			Group globalGroup = groupLocalService.getCompanyGroup(
				organizationMap.getCompanyId());

			Liferay6Finder liferay6Finder = _liferay6FinderUtils.getFinder();

			List<HashMap<String, Object>> liferay6Structures =
				liferay6Finder.findJournalStructureByGroupId(
					organizationMap.getSrcGroupId());

			List<Long> exceptionStructures =
				UnicodePropertiesSettingUtil.getExceptionStructures();

			_convertStructure(
				organizationMap, ddmStrutureServiceContext, liferay6Finder,
				liferay6Structures, exceptionStructures);

			// Convert journals for global structures

			_convertAllJournalArticles(
				organizationMap, httpServletRequest, ddmStrutureServiceContext,
				globalGroup, exceptionStructures);

			Group group = GroupLocalServiceUtil.getGroup(
				organizationMap.getDesGroupId());

			if (group.getGroupId() != globalGroup.getGroupId()) {

				//   Convert Journals for site structures

				_convertAllJournalArticles(
					organizationMap, httpServletRequest,
					ddmStrutureServiceContext, group, exceptionStructures);
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();

			_log.error(exception.getMessage());
		}
	}

	private void _convertAllJournalArticles(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest,
			ServiceContext serviceContext, Group structureGroup,
			List<Long> exceptionStructures)
            throws ClassNotFoundException, PortalException,
            SQLException {

		List<DDMStructure> ddmStructures =
			DDMStructureLocalServiceUtil.getStructures(
				structureGroup.getGroupId());

		for (DDMStructure ddmStructure : ddmStructures) {
			long desStructureId = ddmStructure.getStructureId();

			StructureMap structureMap = null;

			try {
				structureMap = _structureMapLocalService.getStructureMapByDG_DS(
					structureGroup.getGroupId(), desStructureId);
			}
			catch (NoSuchStructureMapException noSuchStructureMapException) {
				_log.warn(
					"No structure map for this structure: " + desStructureId +
						"::" + ddmStructure.getName(LocaleUtil.getDefault()));

				continue;
			}

			_log.warn(
				">>> Start convert journals for this structure: " +
					desStructureId + "::" +
						ddmStructure.getName(LocaleUtil.getDefault()));

			long srcStructureId = GetterUtil.getLong(
				structureMap.getSrcStructureId());

//            if (srcStructureId != 2989279) {
//                _log.info("Skip for debugging! Src Structure Id: " + srcStructureId);
//                continue;
//            }

			if (!_exception(exceptionStructures, srcStructureId)) {
				List<DDMTemplate> ddmTemplates =
					DDMTemplateLocalServiceUtil.getTemplates(
						structureGroup.getGroupId(),
						ClassNameLocalServiceUtil.getClassNameId(
							DDMStructure.class.getName()),
						desStructureId);

				_log.warn(
					"DDM Templates size: " +
						((ddmTemplates == null) ? 0 : ddmTemplates.size()));

				for (DDMTemplate ddmTemplate : ddmTemplates) {
					_log.info(
						"Convert Journal for DDM Template: " +
							ddmTemplate.getTemplateKey() + " :: " +
								ddmTemplate.getName(LocaleUtil.getDefault()));
					_processJournal(
						organizationMap.getSrcGroupId(), srcStructureId,
						ddmStructure, ddmTemplate, httpServletRequest,
						organizationMap, serviceContext);
				}
			}
			else {
				_log.warn("Skip structure by settings... " + desStructureId);
			}

			_log.warn(
				"<<< Finish convert journals for this structure: " +
					desStructureId + "::" +
						ddmStructure.getName(LocaleUtil.getDefault()));
		}
	}

	private void _convertStructure(
			OrganizationMap organizationMap,
			ServiceContext ddmStrutureServiceContext,
			Liferay6Finder liferay6Finder,
			List<HashMap<String, Object>> liferay6Structures,
			List<Long> exceptionStructures)
		throws Exception {

		for (HashMap<String, Object> liferay6Structure : liferay6Structures) {
			long srcStructureId = GetterUtil.getLong(
				String.valueOf(liferay6Structure.get("structureid")));

			StructureMap structureMap = null;

			try {
				structureMap = _structureMapLocalService.getStructureMapBySG_SS(
					organizationMap.getSrcGroupId(),
					String.valueOf(liferay6Structure.get("structureid")));
			}
			catch (NoSuchStructureMapException noSuchStructureMapException) {
			}

			if (structureMap != null) {
				long desStructureId = structureMap.getDesStructureId();

				String title = structureMap.getTitle(LocaleUtil.getDefault());

				_log.info(
					"Structure with id " + srcStructureId +
						" Already converted! Structure: " + desStructureId +
							" :: " + title);

				continue;
			}

			if (!_exception(exceptionStructures, srcStructureId)) {
				_log.info(
					"Process convert structure with src structure ID:: " +
						srcStructureId + " And name: " +
							liferay6Structure.get("name"));
				_processStructure(
					liferay6Structure, ddmStrutureServiceContext,
					organizationMap, liferay6Finder);
			}
		}
	}

	private boolean _exception(
		List<Long> exceptionStructures, long srcStructureId) {

		boolean exception = false;

		for (long exceptionStructure : exceptionStructures) {
			if (srcStructureId == exceptionStructure) {
				exception = true;
				_log.info("Skip: " + srcStructureId);

				break;
			}
		}

		return exception;
	}

	private boolean _exists(long groupId, long userId, String curFileName) {
		try {
			FileEntry tempFileEntry = TempFileEntryUtil.getTempFileEntry(
				groupId, userId, _TEMP_FOLDER_NAME, curFileName);

			if (tempFileEntry != null) {
				return true;
			}

			return false;
		}
		catch (PortalException portalException) {
			if (_log.isDebugEnabled()) {
				_log.debug(portalException, portalException);
			}

			return false;
		}
	}

	private String _getSuccessMessage(
		String type, long id, Map<Locale, String> names, Locale locale) {

		return String.format(
			"Created new %s with id::: %d and Name::: %s successfully.", type,
			id, names.get(locale));
	}

	private String _mapType(String liferay6Type) {
		switch (liferay6Type) {
			case "text_area":
				return "text_area";
			case "image":
				return "image";
			case "document_library":
				return "document_library";
			case "boolean":
				return "boolean";
			case "list":
				return "list";
			case "multi-list":
				return "multi-list";
			case "link_to_layout":
				return "link_to_layout";
			default:
				return "text";
		}
	}

	private void _processElement(
            long groupId, long userId, Element rootElement, Element newRootElement,
            FileEntry defaultFileEntry, String parentName, String defaultGroupLanguageId) {

		try {

			// Process all direct dynamic-elements

			for (Element element : rootElement.elements("dynamic-element")) {
				String name = element.attributeValue("name");

				String type = element.attributeValue("type");

				String liferay7Type = _mapType(type);

				_log.info(
					"Field converted: [" + name + "]" + type + " >> " +
						liferay7Type);

				Map<String, String> fieldValues =
					XMLLUtil.getFieldDynamicContentMap(element);

				for (Map.Entry<String, String> stringStringEntry :
						fieldValues.entrySet()) {

					String key = stringStringEntry.getKey();
					String value = stringStringEntry.getValue();

					_log.info(
						parentName + "/" + name + "@" + type + "[" + key +
							"]:: " + value);
				}

				String liferay7ElementName =
					XSDToDDMFormConverter.generateUniqueName(name, parentName);

				// Get field values based on type

				Element newNestedParent = null;

				if (type.equals(JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY) ||
					type.equals(JournalUtil.ELEMENT_TYPE_IMAGE)) {

					String fieldValue = XMLLUtil.getContent(element);

					FileEntry fileEntry = null;

					if (type.equals(JournalUtil.ELEMENT_TYPE_IMAGE) &&
						fieldValue.startsWith("/image/")) {

						Optional<String> imgId = extractImgId(fieldValue);

						if (imgId.isPresent()) {
							_log.info("Image ID= " + imgId);

							File smallImageFile = getSmallImageFile(
								Long.parseLong(imgId.get()));

							if ((smallImageFile != null) &&
								smallImageFile.exists()) {

								String fileName = smallImageFile.getName();

								String contentType =
									MimeTypesUtil.getContentType(
										smallImageFile);

								ServiceContext serviceContext =
									new ServiceContext();

								serviceContext.setAddGroupPermissions(true);
								serviceContext.setAddGuestPermissions(true);

								String uniqueFileName =
									_uniqueFileNameProvider.provide(
										fileName,
										curFileName -> _exists(
											groupId, userId, curFileName));

								fileEntry = TempFileEntryUtil.addTempFileEntry(
									groupId, userId, _TEMP_FOLDER_NAME,
									uniqueFileName, smallImageFile,
									contentType);
							}
						}
						else {
							fileEntry = getLiferayFileEntry(fieldValue);
						}
					}
					else {
						fileEntry = getLiferayFileEntry(fieldValue);
					}

					// Handle document/image type

					if ((fileEntry == null) && (defaultFileEntry != null)) {
						fileEntry = defaultFileEntry;
					}

					Map<String, FileEntry> fileEntries = new HashMap<>();

					String defaultLocale = rootElement.attributeValue(
						"default-locale");

					if (Validator.isNull(defaultLocale)) {
						defaultLocale = LocaleUtil.toLanguageId(
							LocaleUtil.getDefault());
					}

					fileEntries.put(defaultLocale, fileEntry);

                    if(!defaultLocale.equals(defaultGroupLanguageId)){
                        fileEntries.put(defaultGroupLanguageId, fileEntry);
                    }

					newNestedParent = addDynamicDocumentElement(
						newRootElement, liferay7ElementName,
						JournalUtil.DOCUMENT_TYPE_DOCUMENT, liferay7Type,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						fileEntries);
				}
				else {
					if (type.equals(JournalUtil.ELEMENT_TYPE_TEXT_AREA)) {
						fieldValues = replaceOldLinks(fieldValues);
					}

					// Add the element

					newNestedParent = addDynamicElement(
						newRootElement, liferay7ElementName, liferay7Type,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						fieldValues);
				}

				// Process nested dynamic-elements recursively

				List<Element> nestedDynamicElements = element.elements(
					"dynamic-element");

				if (!nestedDynamicElements.isEmpty()) {
					_processElement(
						groupId, userId, element, newNestedParent,
						defaultFileEntry, liferay7ElementName, defaultGroupLanguageId );
				}
			}
		}
		catch (Exception exception) {
			_log.error("Error processing element", exception);
		}
	}

	private void _processJournal(
			String srcGroupId, long srcStructureId, DDMStructure ddmStructure,
			DDMTemplate ddmTemplate, HttpServletRequest httpServletRequest,
			OrganizationMap organizationMap, ServiceContext serviceContext)
            throws ClassNotFoundException, SQLException, PortalException {

		if ((liferay6Configuration.sourceLiferayVersion() == 6.2) &&
			Validator.isNull(ddmStructure.getStructureKey())) {

			_log.warn("Structure key is required to convert liferay 6.2");
		}

//        _log.warn("Site default language is: "+ LocaleUtil.getSiteDefault().getLanguage());

        Group group = GroupLocalServiceUtil.getGroup(organizationMap.getDesGroupId());

        String defaultLanguageId = group.getDefaultLanguageId();

        _log.warn("Site default language is: "+ defaultLanguageId);

        String[] journalArticleIds = getJournalArticleIds(
			getSourceOrganizationCompanyId(), srcGroupId,
			(liferay6Configuration.sourceLiferayVersion() == 6.2) ?
				ddmStructure.getStructureKey() :
					String.valueOf(srcStructureId));

		try {
			for (String journalArticleId : journalArticleIds) {

//                if (!journalArticleId.equals("672964")) {
//                    continue;
//                }

				SourceJournalArticle sourceJournalArticle = getJournalArticle(
					getSourceOrganizationCompanyId(), srcGroupId,
					journalArticleId);

				String templateId = sourceJournalArticle.getTemplateId();

				if (!templateId.equals(ddmTemplate.getTemplateKey())) {
					_log.warn(
						"Skip structure with ID: " +
							sourceJournalArticle.getStructureId());

					continue;
				}

				if (journalMapLocalService.alreadyConverted(
						sourceJournalArticle.getExternalReferenceCode())) {

					continue;
				}

				_log.warn(
					"START converting Journal Article Id: " + journalArticleId);

				String smallImageURL = getSmallImageURL(sourceJournalArticle);

				_log.info("smallImageURL = " + smallImageURL);

				File smallImageFile = getSmallImageFile(sourceJournalArticle);

				FileEntry defaultFileEntry = getDefaultFileEntry(
					organizationMap);

				_log.info(sourceJournalArticle.getSmallImageURL());

				String content = sourceJournalArticle.getContent();

				_log.info("Before content = " + content);

				_log.info("<<<------------------->>>");

				content = _transformXml(
					organizationMap.getDesGroupId(),
					organizationMap.getUserId(), content, defaultFileEntry,defaultLanguageId );

				_log.info("-------------------");

				_log.info("After content = " + content);

				_log.info(">>>-------------------<<<");

				ServiceContext journalServiceContext =
					getJournalArticleServiceContext(
						sourceJournalArticle, httpServletRequest);

				ServiceContext journalFolderServiceContext = getServiceContext(
					JournalFolder.class.getName(), httpServletRequest);

				ServiceContext assetDisplayPageEntryServiceContext =
					getServiceContext(
						AssetDisplayPageEntry.class.getName(),
						httpServletRequest);

				ServiceContext layoutPageTemplateEntryServiceContext =
					getServiceContext(
						LayoutPageTemplateEntry.class.getName(),
						httpServletRequest);

				LayoutPageTemplateEntry layoutPageTemplateEntry =
					addOrFetchLayoutPageTemplateEntry(
						ddmStructure.getStructureId(),
						ddmStructure.getName(getDefaultLocale()),
						organizationMap.getDesGroupId(),
						layoutPageTemplateEntryServiceContext);

				/*if (true) {
					continue;
				}*/

				JournalMap journalMap = _journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					sourceJournalArticle.getExternalReferenceCode(),
					"type-" + srcStructureId, organizationMap.getDesGroupId(),
					StringPool.BLANK, ddmStructure.getName(getDefaultLocale()),
					getFieldMap(sourceJournalArticle.getTitleMap()),
					getFieldMap(sourceJournalArticle.getDescriptionMap()),
					content, ddmStructure.getStructureKey(),
					ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
					sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					layoutPageTemplateEntry, true,
					((smallImageFile != null) && smallImageFile.exists()) ||
					Validator.isNotNull(smallImageURL),
					smallImageURL, smallImageFile, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				String successMessage = _getSuccessMessage(
					"JournalArticle", journalMap.getDesJournalId(),
					getFieldMap(sourceJournalArticle.getTitleMap()),
					serviceContext.getLocale());

				_log.info(successMessage);
			}
		}
		catch (Exception exception) {
			_log.error("Journal Was Failed: " + exception.getMessage());
		}
	}

	private void _processStructure(
			HashMap<String, Object> liferay6Structure,
			ServiceContext serviceContext, OrganizationMap organizationMap,
			Liferay6Finder liferay6Finder)
		throws Exception {

		long srcStructureId = GetterUtil.getLong(
			String.valueOf(liferay6Structure.get("structureid")));

		String srcStructureKey = GetterUtil.getString(
			String.valueOf(liferay6Structure.get("structurekey")));

		Map<Locale, String> structureName =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Structure.get("name")), "Name");

		Map<Locale, String> structureDescription =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Structure.get("description")),
				"Description");

		Map<Locale, String> newStructureDescription = new HashMap<>();

		for (Map.Entry<Locale, String> entry :
				structureDescription.entrySet()) {

			newStructureDescription.put(
				entry.getKey(), entry.getValue() + " Auto Generated");
		}

		if (newStructureDescription.isEmpty()) {
			newStructureDescription.put(
				LocaleUtil.getDefault(), "Auto Generated");
		}

		String xsd = String.valueOf(liferay6Structure.get("xsd"));

		DDMForm ddmForm = XSDToDDMFormConverter.convertXSDToDDMForm(xsd);

		DDMFormLayout ddmFormLayout = new DDMFormLayout();

		ddmFormLayout.setDefaultLocale(LocaleUtil.getSiteDefault());

		long structureClassId = ClassNameLocalServiceUtil.getClassNameId(
			JournalArticle.class);

		DDMStructure ddmStructure;

		try {
			ddmStructure = DDMStructureLocalServiceUtil.addStructure(
				serviceContext.getUserId(), organizationMap.getDesGroupId(),
				DDMStructureConstants.DEFAULT_PARENT_STRUCTURE_ID,
				structureClassId, srcStructureKey, structureName,
				newStructureDescription, ddmForm, ddmFormLayout, "json",
				DDMStructureConstants.TYPE_DEFAULT, serviceContext);

			_structureMapLocalService.addStructureMap(
				String.valueOf(srcStructureId), organizationMap.getSrcGroupId(),
				ddmStructure.getStructureId(), organizationMap.getDesGroupId(),
				structureName.get(LocaleUtil.getDefault()), serviceContext);

			_log.info(
				_getSuccessMessage(
					"DDMStructure", ddmStructure.getStructureId(),
					structureName, serviceContext.getLocale()));

			_processTemplates(
				srcStructureId, ddmStructure, structureClassId, serviceContext,
				organizationMap, liferay6Finder);
		}
		catch (Exception exception) {
			_log.error(
				exception.getMessage() + " - Liferay6StructureId: " +
					srcStructureId);
			exception.printStackTrace();
		}
	}

	private void _processTemplate(
		HashMap<String, Object> liferay6Template, DDMStructure ddmStructure,
		long structureClassId, ServiceContext serviceContext,
		OrganizationMap organizationMap) {

		long templateClassId = ClassNameLocalServiceUtil.getClassNameId(
			DDMStructure.class);

		long srcTemplateId = GetterUtil.getLong(
			String.valueOf(liferay6Template.get("templateid")));

		String templatekey = GetterUtil.getString(
			String.valueOf(liferay6Template.get("templatekey")));

		Map<Locale, String> templateName =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Template.get("name")), "Name");

		Map<Locale, String> templateDescription =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Template.get("description")),
				"Description");

		Map<Locale, String> newTemplateDescription = new HashMap<>();



        for (Map.Entry<Locale, String> entry : templateDescription.entrySet()) {
			newTemplateDescription.put(
				entry.getKey(), entry.getValue() + " Auto Generated");
		}

		if (newTemplateDescription.isEmpty()) {
			newTemplateDescription.put(
				LocaleUtil.getDefault(), "Auto Generated");
		}

		String xsl = String.valueOf(
			liferay6Template.get(
				(liferay6Configuration.sourceLiferayVersion() == 6.2) ?
					"script" : "xsl"));

		Map<String, String> fieldsName =
			XSDToDDMFormConverter.getAllFieldsName();

		for (Map.Entry<String, String> entry : fieldsName.entrySet()) {
			_log.info(
				"Replace field name: " + entry.getKey() + " with new name: " +
					entry.getValue());
			xsl = xsl.replace(entry.getKey(), entry.getValue());
		}

		try {
			DDMTemplate ddmTemplate = DDMTemplateLocalServiceUtil.addTemplate(
				serviceContext.getUserId(), organizationMap.getDesGroupId(),
				templateClassId, ddmStructure.getStructureId(),
				structureClassId,
				(liferay6Configuration.sourceLiferayVersion() == 6.2) ?
					templatekey : String.valueOf(srcTemplateId),
				templateName, newTemplateDescription,
				DDMTemplateConstants.TEMPLATE_TYPE_DISPLAY, null, "vm", xsl,
				true, false, null, null, serviceContext);

			String successMessage = _getSuccessMessage(
				"DDMTemplate", ddmTemplate.getTemplateId(), templateName,
				serviceContext.getLocale());

			_log.info(successMessage);
		}
		catch (Exception exception) {
			_log.error(
				exception.getMessage() + " - Liferay6TemplateId: " +
					srcTemplateId);
		}
	}

	private void _processTemplates(
			long srcStructureId, DDMStructure ddmStructure,
			long structureClassId, ServiceContext serviceContext,
			OrganizationMap organizationMap, Liferay6Finder liferay6Finder)
		throws Exception {

		List<HashMap<String, Object>> liferay6Templates =
			liferay6Finder.findJournalTemplateByGroupIdAndStructureId(
				organizationMap.getSrcGroupId(), srcStructureId);

		for (HashMap<String, Object> liferay6Template : liferay6Templates) {
			_processTemplate(
				liferay6Template, ddmStructure, structureClassId,
				serviceContext, organizationMap);
		}
	}

	private String _transformXml(
            long groupId, long userId, String inputXml,
            FileEntry defaultFileEntry, String defaultGroupLanguageId)
		throws Exception {

		Document document = SAXReaderUtil.createDocument();

		try {

			// Parse input XML and get available locales

			String[] availableLocals = XMLLUtil.getAvailableLocals(inputXml);
			Element rootElement = XMLLUtil.readRootElement(inputXml);

			Element newRootElement = JournalUtil.getRootElement(
				document, availableLocals);

			// Transform all dynamic elements recursively

			_processElement(
				groupId, userId, rootElement, newRootElement, defaultFileEntry,
				"", defaultGroupLanguageId);
		}
		catch (Exception exception) {
			_log.error("Error transforming XML: " + exception.getMessage());
		}

		return document.asXML();
	}

	private static final String _TEMP_FOLDER_NAME =
		AutoJournalConvert.class.getName();

	//	private static final long _DES_GLOBAL_GROUP_ID = 45008;

	private static final Log _log = LogFactoryUtil.getLog(
		AutoJournalConvert.class);

	@Reference
	private JournalMapLocalService _journalMapLocalService;

	@Reference
	private Liferay6FinderUtils _liferay6FinderUtils;

	@Reference
	private StructureMapLocalService _structureMapLocalService;

	@Reference
	private UniqueFileNameProvider _uniqueFileNameProvider;

}
