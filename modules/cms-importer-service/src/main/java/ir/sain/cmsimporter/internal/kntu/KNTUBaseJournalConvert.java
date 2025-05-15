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

package ir.sain.cmsimporter.internal.kntu;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.asset.kernel.model.AssetCategory;
import com.liferay.asset.kernel.model.AssetVocabulary;
import com.liferay.asset.kernel.service.AssetVocabularyLocalService;
import com.liferay.document.library.kernel.exception.DuplicateFileEntryException;
import com.liferay.document.library.kernel.exception.NoSuchFolderException;
import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.exception.NoSuchCategoryMapException;
import ir.sain.cmsimporter.finders.KNTUFinder;
import ir.sain.cmsimporter.finders.KNTUFinderUtils;
import ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.jalaliCalendar.DateConverter;

import java.io.File;
import java.io.IOException;

import java.net.URLDecoder;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import net.htmlparser.jericho.Attribute;
import net.htmlparser.jericho.Attributes;
import net.htmlparser.jericho.Element;
import net.htmlparser.jericho.HTMLElementName;
import net.htmlparser.jericho.OutputDocument;
import net.htmlparser.jericho.Source;
import net.htmlparser.jericho.StartTag;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.ConfigurationPolicy;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = {
		"ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	configurationPolicy = ConfigurationPolicy.OPTIONAL, immediate = true,
	property = {
		"cms.importer.source.organization.key=" + KNTUSourceOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + KNTUBaseJournalConvert.KEY
	},
	service = ConvertProcess.class
)
public class KNTUBaseJournalConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "kntu-journal";

	public AssetVocabulary addOrFetchVocabulary(
			long groupId, String name, ServiceContext serviceContext)
		throws PortalException {

		name = StringUtil.toLowerCase(name);

		AssetVocabulary assetVocabulary =
			_assetVocabularyLocalService.fetchGroupVocabulary(groupId, name);

		if (assetVocabulary == null) {
			assetVocabulary = _assetVocabularyLocalService.addVocabulary(
				serviceContext.getUserId(), groupId, name, serviceContext);
		}

		return assetVocabulary;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		Class<? extends KNTUBaseJournalConvert> aClass = getClass();

		_log.warn(aClass.getName() + " has  been Activated successfully");

		_dorsaJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				DorsaJournalArticleConvertConfiguration.class, properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		Class<? extends KNTUBaseJournalConvert> aClass = getClass();

		_log.info("Run " + aClass.getName());

		ServiceContext assetCategoryServiceContext = _getServiceContext(
			AssetCategory.class.getName(), organizationMap.getDesGroupId(),
			httpServletRequest);

		ServiceContext assetVocabularyServiceContext = _getServiceContext(
			AssetVocabulary.class.getName(), organizationMap.getDesGroupId(),
			httpServletRequest);

		KNTUFinder finder = kntuFinderUtils.getFinder();

		_dlFolderServiceContext = _getServiceContext(
			Folder.class.getName(), organizationMap.getDesGroupId(),
			httpServletRequest);

		_dlFileServiceContext = _getServiceContext(
			DLFileEntry.class.getName(), organizationMap.getDesGroupId(),
			httpServletRequest);

		_organizationMap = organizationMap;

		_rootFilePaths = ArrayUtil.append(
			_rootFilePaths,
			_dorsaJournalArticleConvertConfiguration.dorsaDataPath());
		_rootFilePaths = ArrayUtil.append(
			_rootFilePaths,
			_dorsaJournalArticleConvertConfiguration.dorsaUserProfilePath());

		AssetVocabulary assetVocabulary = addOrFetchVocabulary(
			organizationMap.getDesGroupId(), "Dorsa " + _getDorsaLangID(),
			assetVocabularyServiceContext);

		_log.warn("Asset Vocabulary Name: " + assetVocabulary.getName());

		if (_dorsaJournalArticleConvertConfiguration.enableDorsaNewsConvert()) {
			_convertDorsaEToolsGroup(
				finder, assetVocabulary.getVocabularyId(), 0, 0,
				_getDorsaLangID(), assetCategoryServiceContext,
				organizationMap);

			_convertDorsaNews(finder, organizationMap, httpServletRequest);
		}
		else {
			_log.warn("Dorsa news convert disabled!");
		}

		_convertNews(finder, organizationMap, httpServletRequest);

		_convertDorsaHtmlPages(finder, organizationMap, httpServletRequest);

		if (_dorsaJournalArticleConvertConfiguration.
				enableDorsaLinksConvert()) {

			_convertLinks(finder, organizationMap, httpServletRequest);
			_convertNewLinks(finder, organizationMap, httpServletRequest);

		}
		else {
			_log.warn("Dorsa link convert disabled!");
		}

		if (_dorsaJournalArticleConvertConfiguration.
				enableDorsaGalleryConvert()) {

			DatabaseConnector databaseConnector = finder.getDatabaseConnector();

			_galleryMigrationService.migrateGalleryData(
				organizationMap.getDesGroupId(),
				_dlFileServiceContext.getUserId(),
				organizationMap.getSrcGroupId(),
				databaseConnector.getConnection(),
				_dorsaJournalArticleConvertConfiguration.dorsaDataPath());
		}
		else {
			_log.warn("Dorsa Gallery convert disabled!");
		}
	}

	@Override
	protected String getJournalKey() {
		return KNTUSourceOrganizationService.JOURNAL_KEY;
	}

	@Reference
	protected DLAppLocalService dlAppLocalService;

	@Reference
	protected KNTUFinderUtils kntuFinderUtils;

	private FileEntry _addFileEntry(
			long groupId, long parentFolderId, String mimeType, String fileName,
			byte[] byteArray, ServiceContext serviceContext)
		throws PortalException {

		FileEntry fileEntry = null;

		try {
			fileEntry = dlAppLocalService.addFileEntry(
				serviceContext.getUserId(), groupId, parentFolderId, fileName,
				mimeType, byteArray, serviceContext);

			_log.info("File Entry has been added successfully! " + fileName);
		}
		catch (DuplicateFileEntryException duplicateFileEntryException) {
			_log.info("File Entry already added " + fileName);

			try {
				fileEntry = DLAppLocalServiceUtil.getFileEntry(
					groupId, parentFolderId, fileName);
			}
			catch (PortalException portalException) {
				throw new RuntimeException(portalException);
			}
		}

		return fileEntry;
	}

	private Folder _addOrGetFolder(
			long groupId, long parentFolderId, String name, String description,
			ServiceContext serviceContext)
		throws PortalException {

		Folder folder = null;

		try {
			folder = dlAppLocalService.getFolder(groupId, parentFolderId, name);
		}
		catch (NoSuchFolderException noSuchFolderException) {
			folder = dlAppLocalService.addFolder(
				serviceContext.getUserId(), groupId, parentFolderId, name,
				description, serviceContext);
		}

		return folder;
	}

	private void _convertDorsaEToolsGroup(
			KNTUFinder finder, long desAssetVocabularyId,
			long desParentCategoryId, long srcParentCategoryId, int langID,
			ServiceContext assetCategoryServiceContext,
			OrganizationMap organizationMap)
		throws Exception {

		List<HashMap<String, Object>> eToolsGroups =
			finder.findDorsaEToolsBy_S_L_P(
				organizationMap.getSrcOrganizationId(), langID,
				srcParentCategoryId);

		for (HashMap<String, Object> eToolsGroup : eToolsGroups) {
			int categoryId = (Integer)eToolsGroup.get("id");

			CategoryMap categoryMap = null;

			try {
				categoryMap = _categoryMapLocalService.getCategoryMap(
					categoryId);
			}
			catch (NoSuchCategoryMapException noSuchCategoryMapException) {
			}

			if (categoryMap == null) {
				String name = (String)eToolsGroup.get("name");

				categoryMap = _categoryMapLocalService.addCategoryMap(
					organizationMap.getSrcGroupId(),
					organizationMap.getDesGroupId(), desParentCategoryId,
					categoryId, name, desAssetVocabularyId,
					assetCategoryServiceContext);

				_log.warn("Asset Category created Name: " + name);
			}

			_convertDorsaEToolsGroup(
				finder, desAssetVocabularyId, categoryMap.getDesCategoryId(),
				categoryId, langID, assetCategoryServiceContext,
				organizationMap);
		}
	}

	private void _convertDorsaHtmlPages(
			KNTUFinder finder, OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.info("Start HTML pages Convert");

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_dorsaJournalArticleConvertConfiguration.dorsaHTMLStructureId());
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_dorsaJournalArticleConvertConfiguration.dorsaHTMLTemplateId());

		ServiceContext layoutPageTemplateEntryServiceContext =
			getServiceContext(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
			AssetDisplayPageEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
			JournalFolder.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
			addOrFetchLayoutPageTemplateEntry(
				ddmStructure.getStructureId(),
				ddmStructure.getName(getDefaultLocale()),
				organizationMap.getDesGroupId(),
				layoutPageTemplateEntryServiceContext);

		List<HashMap<String, Object>> news = finder.findHTMLCodeBySubid(
			organizationMap.getSrcOrganizationId(), _getDorsaLangID());

		for (HashMap<String, Object> hashMap : news) {
			try {
				Document document = SAXReaderUtil.createDocument();

				Set<Locale> availableLocales =
					LanguageUtil.getAvailableLocales();

				com.liferay.portal.kernel.xml.Element newRootElement =
					JournalUtil.getRootElement(
						document,
						XMLLUtil.getAvailableLocals(
							availableLocales.toArray(new Locale[0])));

				String name = (String)hashMap.get("name");

				int code = (Integer)hashMap.get("code");

				String htmlcode = (String)hashMap.get("htmlcode");

				if (Validator.isNotNull(htmlcode)) {
					htmlcode = _replaceOldLinks(htmlcode);

					addDynamicElement(
						newRootElement, "content",
						JournalUtil.ELEMENT_TYPE_TEXT_AREA,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						htmlcode);
				}

				//				_log.info("Final Content: " + document.asXML());

				if (_dorsaJournalArticleConvertConfiguration.enableDebug())

					continue;

				String tooltip = (String)hashMap.get("tooltip");

				ServiceContext journalServiceContext =
					_getJournalArticleServiceContext(null, httpServletRequest);

				String createDateJalali = (String)hashMap.get("date");

				Date createDate = _parseJalaliDate(
					createDateJalali, new Date());

				if (DateUtil.compareTo(createDate, new Date()) > 0) {
					createDate = new Date();
				}

				journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					_getUniqueSourceArticleID(code, _HTML_CODE_TABLE), getKey(),
					organizationMap.getDesGroupId(), StringPool.BLANK,
					ddmStructure.getName(getDefaultLocale()),
					getFieldMap(getFieldValues(_getLiferayLanguageId(), name)),
					getFieldMap(
						getFieldValues(_getLiferayLanguageId(), tooltip)),
					document.asXML(), ddmStructure.getStructureKey(),
					ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
					createDate, createDate, createDate, layoutPageTemplateEntry,
					true, false, "", null, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn(
					"Finished converting of Dorsa HTAML Page with Id: " + code);
			}
			catch (Exception exception) {
				_log.error(exception);
			}

			_log.warn(
				"Completed - Finished Converting Journal Articles with size: " +
					news.size());
		}

		_log.info("Start HTML pages Convert");
	}

	private void _convertDorsaNews(
			KNTUFinder finder, OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.info("Strating Dorsa news Convert");

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_dorsaJournalArticleConvertConfiguration.dorsaNewsStructureId());
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_dorsaJournalArticleConvertConfiguration.dorsaNewsTemplateId());

		ServiceContext layoutPageTemplateEntryServiceContext =
			getServiceContext(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
			AssetDisplayPageEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
			JournalFolder.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
			addOrFetchLayoutPageTemplateEntry(
				ddmStructure.getStructureId(),
				ddmStructure.getName(getDefaultLocale()),
				organizationMap.getDesGroupId(),
				layoutPageTemplateEntryServiceContext);

		List<HashMap<String, Object>> news = finder.findDorsaNewsBySubid(
			organizationMap.getSrcOrganizationId(), _getDorsaLangID());

		for (HashMap<String, Object> hashMap : news) {
			try {
				Document document = SAXReaderUtil.createDocument();

				Set<Locale> availableLocales =
					LanguageUtil.getAvailableLocales();

				com.liferay.portal.kernel.xml.Element newRootElement =
					JournalUtil.getRootElement(
						document,
						XMLLUtil.getAvailableLocals(
							availableLocales.toArray(new Locale[0])));

				String eToolsTitle = (String)hashMap.get("etoolstitle");

				String secondtitr = (String)hashMap.get("secondtitr");

				int code = (Integer)hashMap.get("code");

				String comment = (String)hashMap.get("comment");

				String summery = (String)hashMap.get("summery");

				String eToolsTile = (String)hashMap.get("etoolsfile");

				String eToolsFile1 = (String)hashMap.get("etoolsfile1");

				String eToolsFile2 = (String)hashMap.get("etoolsfile2");

				String eToolsFile200 = (String)hashMap.get("etoolsfile200");

				String eToolsFile201 = (String)hashMap.get("etoolsfile201");

				List<HashMap<String, Object>> eToolsGroupItems =
					finder.findEToolsGroup_Item_By_I(code);

				List<HashMap<String, Object>> eToolsRelatedFiles =
					finder.findEToolsRelatedFiles_BY_I(code);

				long[] categoryIds = {};

				for (HashMap<String, Object> eToolsGroupItem :
						eToolsGroupItems) {

					int eToolsGroupId = (Integer)eToolsGroupItem.get(
						"etools_group_id");

					CategoryMap categoryMap =
						_categoryMapLocalService.getCategoryMap(eToolsGroupId);

					if (categoryMap != null) {
						categoryIds = ArrayUtil.append(
							categoryIds, categoryMap.getDesCategoryId());
					}
				}

				ServiceContext journalServiceContext =
					_getJournalArticleServiceContext(
						categoryIds, httpServletRequest);

				for (HashMap<String, Object> map : eToolsRelatedFiles) {
					String filename = (String)map.get("filename");
					int eToolsPropertyId = (Integer)map.get(
						"etools_property_id");

					String filePath = _generateEToolsRelatedFilePath(
						eToolsPropertyId, code, filename,
						organizationMap.getSrcGroupId());

					_log.info("ETools Related File: " + filePath);

					addDynamicDocumentElement(
						newRootElement, "other_images",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						_getFileEntry(filePath));
				}

				_log.info("Category Ids = " + Arrays.toString(categoryIds));

				File smallImageFile = null;

				if (Validator.isNotNull(eToolsTile)) {
					File etoolsFile = _getFile(eToolsTile);

					if (etoolsFile.exists()) {
						smallImageFile = etoolsFile;
					}
				}

				if (Validator.isNotNull(eToolsFile1)) {
					_log.info("ETools File 1" + eToolsFile1);
					addDynamicDocumentElement(
						newRootElement, "audio",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						_getFileEntry(eToolsFile1));
				}

				if (Validator.isNotNull(eToolsFile2)) {
					_log.info("ETools File 2: " + eToolsFile2);
					addDynamicDocumentElement(
						newRootElement, "video1",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						_getFileEntry(eToolsFile2));
				}

				if (Validator.isNotNull(eToolsFile200)) {
					_log.info("ETools File 200: " + eToolsFile200);
					addDynamicDocumentElement(
						newRootElement, "video2",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						_getFileEntry(eToolsFile200));
				}

				if (Validator.isNotNull(eToolsFile201)) {
					_log.info("ETools File 201: " + eToolsFile201);
					addDynamicDocumentElement(
						newRootElement, "video3",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						_getFileEntry(eToolsFile201));
				}

				if (Validator.isNotNull(comment)) {
					comment = _replaceOldLinks(comment);

					addDynamicElement(
						newRootElement, "content",
						JournalUtil.ELEMENT_TYPE_TEXT_AREA,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						comment);
				}

				if (Validator.isNotNull(secondtitr)) {
					addDynamicElement(
						newRootElement, "lead", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						secondtitr);
				}

				//				_log.info("Final Content: " + document.asXML());

				if (_dorsaJournalArticleConvertConfiguration.enableDebug())

					continue;

				String createDateJalali = (String)hashMap.get("dateentry");

				String modifiedDateJalali = (String)hashMap.get(
					"lastmodifieddate");

				Date createDate = _parseJalaliDate(
					createDateJalali, new Date());

				if (DateUtil.compareTo(createDate, new Date()) > 0) {
					createDate = new Date();
				}

				Date modifiedDate = _parseJalaliDate(
					modifiedDateJalali, createDate);

				if (DateUtil.compareTo(modifiedDate, new Date()) > 0) {
					modifiedDate = createDate;
				}

				journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					_getUniqueSourceArticleID(code, _E_NEWS_TABLE), getKey(),
					organizationMap.getDesGroupId(), StringPool.BLANK,
					ddmStructure.getName(getDefaultLocale()),
					getFieldMap(
						getFieldValues(_getLiferayLanguageId(), eToolsTitle)),
					getFieldMap(
						getFieldValues(_getLiferayLanguageId(), summery)),
					document.asXML(), ddmStructure.getStructureKey(),
					ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
					createDate, modifiedDate, createDate,
					layoutPageTemplateEntry, true,
					(smallImageFile != null) && smallImageFile.exists(), "",
					smallImageFile, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn("Finished converting of ENews with Id: " + code);
			}
			catch (Exception exception) {
				_log.error(exception);
			}


		}

		_log.warn(
				"Completed - Finished  Dorsa ENews Journal with size: " +
						news.size());

		_log.info("Finish Dorsa news Convert");
	}


	private void _convertNewLinks(
			KNTUFinder finder, OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
			throws Exception {

		_log.info("Strating Dorsa New Links Convert");

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
				_dorsaJournalArticleConvertConfiguration.linksStructureId());
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
				_dorsaJournalArticleConvertConfiguration.linksTemplateId());

		ServiceContext layoutPageTemplateEntryServiceContext =
				getServiceContext(
						LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
				AssetDisplayPageEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
				JournalFolder.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
				addOrFetchLayoutPageTemplateEntry(
						ddmStructure.getStructureId(),
						ddmStructure.getName(getDefaultLocale()),
						organizationMap.getDesGroupId(),
						layoutPageTemplateEntryServiceContext);

		List<HashMap<String, Object>> links = finder.findNewLinksBySubid(
				organizationMap.getSrcOrganizationId());

		for (HashMap<String, Object> hashMap : links) {
			try {
				Document document = SAXReaderUtil.createDocument();

				int code = (Integer)hashMap.get("code");

				String comment = (String)hashMap.get("comment");

				String eToolsTile = (String)hashMap.get("etoolsfile");

//				String address = (String)hashMap.get("address");

				List<HashMap<String, Object>> eToolsGroupItems =
						finder.findEToolsGroup_Item_By_I(code);

				long[] categoryIds = {};

				for (HashMap<String, Object> eToolsGroupItem :
						eToolsGroupItems) {

					int eToolsGroupId = (Integer)eToolsGroupItem.get(
							"etools_group_id");

					CategoryMap categoryMap =
							_categoryMapLocalService.getCategoryMap(eToolsGroupId);

					if (categoryMap != null) {
						categoryIds = ArrayUtil.append(
								categoryIds, categoryMap.getDesCategoryId());
					}
				}


				File smallImageFile = null;

				if (Validator.isNotNull(eToolsTile)) {
					File etoolsFile = _getFile(eToolsTile);

					if (etoolsFile.exists()) {
						smallImageFile = etoolsFile;
					}
				}


				String titr = (String)hashMap.get("titr");

				String summery = (String)hashMap.get("summery");

				Set<Locale> availableLocales =
						LanguageUtil.getAvailableLocales();

				com.liferay.portal.kernel.xml.Element newRootElement =
						JournalUtil.getRootElement(
								document,
								XMLLUtil.getAvailableLocals(
										availableLocales.toArray(new Locale[0])));

				ServiceContext journalServiceContext =
						_getJournalArticleServiceContext(categoryIds, httpServletRequest);

				if (Validator.isNotNull(comment)) {
					comment = _replaceOldLinks(comment);

					addDynamicElement(
							newRootElement, "content",
							JournalUtil.ELEMENT_TYPE_TEXT_AREA,
							JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
							comment);
				}

				_log.info("Final Content: " + document.asXML());

				if (_dorsaJournalArticleConvertConfiguration.enableDebug())

					continue;

				String dateEntry = (String)hashMap.get("dateentry");

				Date createDate = _parseJalaliDate(dateEntry, new Date());

				if (DateUtil.compareTo(createDate, new Date()) > 0) {
					createDate = new Date();
				}

				journalMapLocalService.addJournalMap(
						organizationMap.getSrcGroupId(),
						_getUniqueSourceArticleID(code, _LINK_NEW_TABLE), getKey(),
						organizationMap.getDesGroupId(), StringPool.BLANK,
						ddmStructure.getName(getDefaultLocale()),
						getFieldMap(getFieldValues(_getLiferayLanguageId(), titr)),
						getFieldMap(
								getFieldValues(_getLiferayLanguageId(), summery)),
						document.asXML(), ddmStructure.getStructureKey(),
						ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
						createDate, createDate, createDate, layoutPageTemplateEntry,
						true, (smallImageFile != null) && smallImageFile.exists(), "", smallImageFile, journalFolderServiceContext,
						journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn(
						"Finished converting of Dorsa New links with Id: " + code);
			}
			catch (Exception exception) {
				_log.error(exception);
			}
		}

		_log.info("Finish Dorsa New Link Convert");
	}

	private void _convertLinks(
			KNTUFinder finder, OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.info("Strating Dorsa Links Convert");

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_dorsaJournalArticleConvertConfiguration.linksStructureId());
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_dorsaJournalArticleConvertConfiguration.linksTemplateId());

		ServiceContext layoutPageTemplateEntryServiceContext =
			getServiceContext(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
			AssetDisplayPageEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
			JournalFolder.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
			addOrFetchLayoutPageTemplateEntry(
				ddmStructure.getStructureId(),
				ddmStructure.getName(getDefaultLocale()),
				organizationMap.getDesGroupId(),
				layoutPageTemplateEntryServiceContext);

		List<HashMap<String, Object>> links = finder.findLinksBySubid(
			organizationMap.getSrcOrganizationId());

		for (HashMap<String, Object> hashMap : links) {
			try {
				Document document = SAXReaderUtil.createDocument();

				int code = (Integer)hashMap.get("code");

				String comment = (String)hashMap.get("comment");

				String address = (String)hashMap.get("address");

				if (!_isValidLinkToConvert(comment, address)) {
					_log.warn("Skip Unsupported links " + code);

					continue;
				}

				String titr = (String)hashMap.get("titr");

				Short type = (Short)hashMap.get("type");
				String summery = (String)hashMap.get("summery");

				Set<Locale> availableLocales =
					LanguageUtil.getAvailableLocales();

				com.liferay.portal.kernel.xml.Element newRootElement =
					JournalUtil.getRootElement(
						document,
						XMLLUtil.getAvailableLocals(
							availableLocales.toArray(new Locale[0])));

				String linkGroupName = (String)hashMap.get("name");

				ServiceContext journalServiceContext =
					_getJournalArticleServiceContext(null, httpServletRequest);

				if ((type != null) && (type != 0)) {
					addDynamicElement(
						newRootElement, "type", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						String.valueOf(type));
				}

				if (Validator.isNotNull(address) && _isDorsaLinkFile(address)) {
					_log.info("Address" + address);
					addDynamicDocumentElement(
						newRootElement, "address",
						JournalUtil.DOCUMENT_TYPE_DOCUMENT,
						JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						_getFileEntry(address));
				}

				if (Validator.isNotNull(comment)) {
					comment = _replaceOldLinks(comment);

					addDynamicElement(
						newRootElement, "content",
						JournalUtil.ELEMENT_TYPE_TEXT_AREA,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						comment);
				}

				if (Validator.isNotNull(linkGroupName)) {
					linkGroupName = replaceInvalidCharacters(linkGroupName);

					journalServiceContext.setAssetTagNames(
						new String[] {linkGroupName});
				}

				_log.info("Final Content: " + document.asXML());

				if (_dorsaJournalArticleConvertConfiguration.enableDebug())

					continue;

				String date1 = (String)hashMap.get("date1");

				Date createDate = _parseJalaliDate(date1, new Date());

				if (DateUtil.compareTo(createDate, new Date()) > 0) {
					createDate = new Date();
				}

				journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					_getUniqueSourceArticleID(code, _LINK_TABLE), getKey(),
					organizationMap.getDesGroupId(), StringPool.BLANK,
					ddmStructure.getName(getDefaultLocale()),
					getFieldMap(getFieldValues(_getLiferayLanguageId(), titr)),
					getFieldMap(
						getFieldValues(_getLiferayLanguageId(), summery)),
					document.asXML(), ddmStructure.getStructureKey(),
					ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
					createDate, createDate, createDate, layoutPageTemplateEntry,
					true, false, "", null, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn(
					"Finished converting of Dorsa links with Id: " + code);
			}
			catch (Exception exception) {
				_log.error(exception);
			}
		}

		_log.info("Finish Dorsa Link Convert");
	}

	private void _convertNews(
			KNTUFinder finder, OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.info("Start Basic News Convert");

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_dorsaJournalArticleConvertConfiguration.newsStructureId());
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_dorsaJournalArticleConvertConfiguration.newsTemplateId());

		ServiceContext layoutPageTemplateEntryServiceContext =
			getServiceContext(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
			AssetDisplayPageEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
			JournalFolder.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
			addOrFetchLayoutPageTemplateEntry(
				ddmStructure.getStructureId(),
				ddmStructure.getName(getDefaultLocale()),
				organizationMap.getDesGroupId(),
				layoutPageTemplateEntryServiceContext);

		List<HashMap<String, Object>> news = finder.findNewsBySubid(
			organizationMap.getSrcOrganizationId());

		for (HashMap<String, Object> hashMap : news) {
			try {
				Document document = SAXReaderUtil.createDocument();

				Set<Locale> availableLocales =
					LanguageUtil.getAvailableLocales();

				com.liferay.portal.kernel.xml.Element newRootElement =
					JournalUtil.getRootElement(
						document,
						XMLLUtil.getAvailableLocals(
							availableLocales.toArray(new Locale[0])));

				String titr = (String)hashMap.get("titr");
				int code = (Integer)hashMap.get("code");

				/*if (code != 25244) {
					continue;
				}*/

				String comment = (String)hashMap.get("comment");
				String summery = (String)hashMap.get("summery");
				String file1 = (String)hashMap.get("file1");
				String secondTitr = (String)hashMap.get("secondtitr");
				String newsGroupName = (String)hashMap.get("name");

				ServiceContext journalServiceContext =
					_getJournalArticleServiceContext(null, httpServletRequest);

				File smallImageFile = null;

				if (Validator.isNotNull(file1)) {
					smallImageFile = _getFile(file1);
				}

				if (Validator.isNotNull(comment)) {
					comment = _replaceOldLinks(comment);

					addDynamicElement(
						newRootElement, "content",
						JournalUtil.ELEMENT_TYPE_TEXT_AREA,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						comment);
				}

				if (Validator.isNotNull(secondTitr)) {
					addDynamicElement(
						newRootElement, "lead", JournalUtil.ELEMENT_TYPE_TEXT,
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						secondTitr);
				}

				if (Validator.isNotNull(newsGroupName)) {
					newsGroupName = replaceInvalidCharacters(newsGroupName);

					journalServiceContext.setAssetTagNames(
						new String[] {newsGroupName});
				}

				//			_log.info("Final Content: " + document.asXML());

				if (_dorsaJournalArticleConvertConfiguration.enableDebug())

					continue;

				String date1 = (String)hashMap.get("date1");

				Date createDate = _parseJalaliDate(date1, new Date());

				if (DateUtil.compareTo(createDate, new Date()) > 0) {
					createDate = new Date();
				}

				journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					_getUniqueSourceArticleID(code, _NEWS_TABLE), getKey(),
					organizationMap.getDesGroupId(), StringPool.BLANK,
					ddmStructure.getName(getDefaultLocale()),
					getFieldMap(getFieldValues(_getLiferayLanguageId(), titr)),
					getFieldMap(
						getFieldValues(_getLiferayLanguageId(), summery)),
					document.asXML(), ddmStructure.getStructureKey(),
					ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
					createDate, createDate, createDate, layoutPageTemplateEntry,
					true, (smallImageFile != null) && smallImageFile.exists(),
					"", smallImageFile, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn("Finished converting of News with Id: " + code);
			}
			catch (Exception exception) {
				_log.error(exception);
			}
		}

		_log.info("Finish Basic News Convert");
	}

	private String _generateEToolsRelatedFilePath(
		int eToolsPropertyId, int itemId, String fileName, String sub) {

		return "/Data/Sub_" + sub + "/File/ETools/" + eToolsPropertyId + "/" +
			itemId + "/" + fileName;
	}

	private int _getDorsaLangID() {
		String srcLanguageId = _organizationMap.getSrcLanguageId();

		if (Validator.isNull(srcLanguageId)) {
			return 1;
		}

		return GetterUtil.getInteger(srcLanguageId.trim());
	}

	private File _getFile(String fileName) {
		if (Validator.isNull(fileName)) {
			return null;
		}

		fileName = StringUtil.replaceFirst(fileName, _DORSA_FILE_PREFIXE1, "");
		fileName = StringUtil.replaceFirst(fileName, _DORSA_FILE_PREFIXE2, "");

		if (!fileName.startsWith(StringPool.SLASH)) {
			fileName = StringPool.SLASH + fileName;
		}

		File file = null;

		for (String rootFilePath : _rootFilePaths) {
			String pathName = rootFilePath + fileName;

			file = new File(pathName);

			if (file.exists()) {
				return file;
			}
		}

		// Test file finding

		for (String rootFilePath : _rootFilePaths) {
			String pathName = rootFilePath + fileName;

			File found = CaseInsensitivePathFinder.findFile(pathName);

			if ((found != null) && found.exists()) {
				_log.info(
					"Found file with CaseInsensitivePathFinder : " +
						found.getAbsolutePath());

				return found;
			}
		}

		_log.error("File with name " + fileName + " does not exist");

		return file;
	}

	private FileEntry _getFileEntry(String fileName)
		throws IOException, PortalException {

		fileName = _removeProtocolAndDomain(fileName);

		Folder folder = _storeAndGetFolder(0, fileName, _organizationMap);

		String title = FileUtil.getShortFileName(fileName);
		String mimeType = MimeTypesUtil.getContentType(fileName);

		File file = _getFile(fileName);

		FileEntry fileEntry = null;

		if ((file != null) && file.exists()) {
			_log.info("Actual File exist with path " + file.getAbsolutePath());

			if (_dorsaJournalArticleConvertConfiguration.enableDebug())

				return null;

			fileEntry = _addFileEntry(
				_organizationMap.getDesGroupId(), folder.getFolderId(),
				mimeType, title, FileUtil.getBytes(file),
				_dlFileServiceContext);
		}

		_log.warn("Actual File does not exist: " + fileName);

		return fileEntry;
	}

	private ServiceContext _getJournalArticleServiceContext(
			long[] categoryIds, HttpServletRequest httpServletRequest)
		throws PortalException {

		ServiceContext journalServiceContext = getServiceContext(
			JournalArticle.class.getName(), httpServletRequest);

		if (categoryIds != null) {
			journalServiceContext.setAssetCategoryIds(categoryIds);
		}

		return journalServiceContext;
	}

	private String _getLiferayLanguageId() {
		return _organizationMap.getDesLanguageId();
	}

	private ServiceContext _getServiceContext(
			String className, long groupId,
			HttpServletRequest httpServletRequest)
		throws Exception {

		ServiceContext serviceContext = ServiceContextFactory.getInstance(
			className, httpServletRequest);

		serviceContext.setAddGroupPermissions(true);
		serviceContext.setAddGuestPermissions(true);
		serviceContext.setScopeGroupId(groupId);

		return serviceContext;
	}

	private String _getUniqueSourceArticleID(int code, String prefix) {
		String codeString = String.valueOf(code);

		return prefix + StringPool.UNDERLINE + codeString;
	}

	private boolean _isDorsaLinkFile(String address) {
		if (Validator.isNotNull(address)) {
			String addressLowerCase = address.toLowerCase();

			if (addressLowerCase.startsWith("/dorsapax") ||
				addressLowerCase.startsWith("/data")) {

				return true;
			}
		}

		return false;
	}

	private boolean _isValidLinkToConvert(String comment, String address) {
		if (Validator.isNotNull(comment)) {
			return true;
		}

		return _isDorsaLinkFile(address);
	}

	private Date _parseJalaliDate(String date, Date defaultDate) {
		if (Validator.isNull(date)) {
			return defaultDate;
		}

		date = date.trim();

		try {
			DateConverter dateConverter = new DateConverter();

			String[] dateParts = date.split(StringPool.SLASH);

			int year = Integer.parseInt(dateParts[0]);

			int month = Integer.parseInt(dateParts[1]);

			int day = Integer.parseInt(dateParts[2]);

			LocalDate localDate = dateConverter.jalaliToGregorian(
				year, month, day);

			ZonedDateTime zonedDateTime = localDate.atStartOfDay(
				ZoneId.systemDefault());

			return Date.from(zonedDateTime.toInstant());
		}
		catch (Exception exception) {
			_log.error("Error in parse date string: " + exception.getMessage());

			return defaultDate;
		}
	}

	private String _removeProtocolAndDomain(String url) {
		String trim = url.trim();

		if ((url == null) || trim.isEmpty()) {
			return "";
		}

		// First remove the protocol if it exists

		String withoutProtocol = url;

		if (url.contains("://")) {
			withoutProtocol = url.substring(url.indexOf("://") + 3);
		}

		// Then remove the domain

		int pathStart = withoutProtocol.indexOf("/");

		if (pathStart == -1) {
			return ""; // No path component found
		}

		return withoutProtocol.substring(pathStart);
	}

	private String _replaceOldLinks(String xml) {
		if (xml == null) {
			return null;
		}

		Source source = new Source(xml);

		OutputDocument outputDocument = new OutputDocument(source);
		List<Element> elements = source.getAllElements();

		try {
			for (Element element : elements) {
				String name1 = element.getName();

				if (name1.equals(HTMLElementName.IMG)) {
					StartTag startTag = element.getStartTag();

					Attributes attributes = startTag.getAttributes();

					Attribute srcAttribute = attributes.get("src");

					String src = srcAttribute.getValue();

					_log.warn("HTML img Tage found: " + src);

					src = getCleanResourceURL(src);

					src = URLDecoder.decode(src);

					String desUrl = _storeFileAndGetURL(src);

					if (src.equals(desUrl)) {
						continue;
					}

					StringBuilder builder = new StringBuilder();

					builder.append(
						"<img"
					).append(
						" "
					).append(
						"src=\""
					).append(
						desUrl
					).append(
						"\""
					);

					for (Attribute attribute : attributes) {
						String name = attribute.getName();

						if (name.equals("src")) {
							continue;
						}

						builder.append(" ");
						builder.append(attribute);
					}

					builder.append("/>");

					outputDocument.replace(startTag, builder);
				}
				else {
					String elementName = element.getName();

					if (elementName.equals(HTMLElementName.A)) {
						StartTag startTag = element.getStartTag();

						Attributes attributes = startTag.getAttributes();

						Attribute srcAttribute = attributes.get("href");

						if ((srcAttribute != null) &&
							(srcAttribute.getValue() != null)) {

							String src = srcAttribute.getValue();

							_log.warn("HTML a Tage found: " + src);

							src = getCleanResourceURL(src);

							src = URLDecoder.decode(src);

							String desUrl = _storeFileAndGetURL(src);

							if (src.equals(desUrl)) {
								continue;
							}

							StringBuilder builder = new StringBuilder();

							builder.append(
								"<a"
							).append(
								" "
							).append(
								"href=\""
							).append(
								desUrl
							).append(
								"\""
							);

							for (Attribute attribute : attributes) {
								String name = attribute.getName();

								if (name.equals("href")) {
									continue;
								}

								builder.append(" ");
								builder.append(attribute);
							}

							builder.append(">");

							outputDocument.replace(startTag, builder);
						}
						else {
							_log.error("Invalid A tag ");
						}
					}
				}
			}
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		return outputDocument.toString();
	}

	private Folder _storeAndGetFolder(
			long desParentFolderId, String filePath,
			OrganizationMap organizationMap)
		throws PortalException {

		Folder folder = null;

		filePath = StringUtil.replaceFirst(
			filePath, _rootFilePaths, new String[] {"", ""});

		_log.info("Add folders for " + filePath);

		if (filePath.startsWith(StringPool.DOUBLE_PERIOD)) {
			filePath = StringUtil.replaceFirst(
				filePath, StringPool.DOUBLE_PERIOD, StringPool.BLANK);
		}

		if (filePath.startsWith(StringPool.PERIOD)) {
			filePath = StringUtil.replaceFirst(
				filePath, StringPool.PERIOD, StringPool.BLANK);
		}

		if (filePath.startsWith(StringPool.SLASH)) {
			filePath = StringUtil.replaceFirst(
				filePath, StringPool.SLASH, StringPool.BLANK);
		}

		String[] filePathParts = filePath.split(StringPool.SLASH);

		for (int i = 0; i < (filePathParts.length - 1); i++) {
			String filePathPart = filePathParts[i];

			folder = _addOrGetFolder(
				organizationMap.getDesGroupId(), desParentFolderId,
				filePathPart, filePathPart, _dlFolderServiceContext);

			desParentFolderId = folder.getFolderId();
		}

		return folder;
	}

	private String _storeFileAndGetURL(String fileName)
		throws IOException, PortalException {

		if (Validator.isNull(fileName)) {
			return null;
		}

		String previewURL = fileName;

		String[] prefixes = {_DORSA_FILE_PREFIXE1, _DORSA_FILE_PREFIXE2};

		if (StringUtil.indexOfAny(fileName, prefixes) >= 0) {
			_log.info("Is dorsa file present");

			FileEntry fileEntry = _getFileEntry(fileName);

			if (fileEntry != null) {
				previewURL = DLURLHelperUtil.getDownloadURL(
					fileEntry, fileEntry.getLatestFileVersion(), null,
					StringPool.BLANK, false, false);

				_log.info("Liferay previewURL = " + previewURL);
			}
			else {
				if (!_dorsaJournalArticleConvertConfiguration.enableDebug()) {
					_log.warn("File Entry does not found: " + fileName);
				}
			}
		}

		return previewURL;
	}

	private static final String _DORSA_FILE_PREFIXE1 = "/DorsaPax/";

	private static final String _DORSA_FILE_PREFIXE2 = "/Dorsapax/";

	private static final String _E_NEWS_TABLE = "enews";

	private static final String _HTML_CODE_TABLE = "htmlcode";

	private static final String _LINK_TABLE = "link";

	private static final String _LINK_NEW_TABLE = "linknew";

	private static final String _NEWS_TABLE = "news";

	private static final Log _log = LogFactoryUtil.getLog(
		KNTUBaseJournalConvert.class);

	@Reference
	private AssetVocabularyLocalService _assetVocabularyLocalService;

	@Reference
	private CategoryMapLocalService _categoryMapLocalService;

	@Reference
	private CustomSQL _customSQL;

	private ServiceContext _dlFileServiceContext;
	private ServiceContext _dlFolderServiceContext;
	private volatile DorsaJournalArticleConvertConfiguration
		_dorsaJournalArticleConvertConfiguration;

	@Reference
	private GalleryMigrationService _galleryMigrationService;

	private OrganizationMap _organizationMap;
	private String[] _rootFilePaths = {};

}
