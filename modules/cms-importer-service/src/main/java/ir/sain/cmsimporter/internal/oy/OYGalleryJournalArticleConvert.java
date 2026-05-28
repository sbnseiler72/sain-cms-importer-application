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

package ir.sain.cmsimporter.internal.oy;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PwdGenerator;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import com.liferay.portlet.asset.util.AssetUtil;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseOrganizationService;
import ir.sain.cmsimporter.internal.oy.configuration.OYGalleryConvertConfiguration;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;

import java.sql.SQLException;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.oy.configuration.OYGalleryConvertConfiguration",
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + OYGalleryJournalArticleConvert.KEY
	},
	service = ConvertProcess.class
)
public class OYGalleryJournalArticleConvert extends BaseConvertProcess {

	public static final String KEY = "oy-gallery";

	@Override
	public String getConfigurationMVCRenderCommand() {
		return null;
	}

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
		_configuration = ConfigurableUtil.createConfigurable(
			OYGalleryConvertConfiguration.class, properties);

		_excludedSrcGroupIds = _configuration.excludedSrcGroupIds();

		if (_excludedSrcGroupIds == null) {
			_excludedSrcGroupIds = new String[0];
		}
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		String srcGroupId = organizationMap.getSrcGroupId();

		long srcGroupIdLong = 0;

		try {
			srcGroupIdLong = Long.parseLong(srcGroupId);
		}
		catch (NumberFormatException e) {
			_log.error("Invalid srcGroupId: " + srcGroupId);

			return;
		}

		if (ArrayUtil.contains(_excludedSrcGroupIds, srcGroupId)) {
			_log.warn(
				"Skipping gallery conversion for excluded srcGroupId: " +
					srcGroupId);

			return;
		}

		long desGroupId = organizationMap.getDesGroupId();

		Liferay6Finder liferay6Finder = _liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> galleries = liferay6Finder.findGalleries(
			srcGroupIdLong);

		if ((galleries == null) || galleries.isEmpty()) {
			_log.warn("No galleries found for srcGroupId: " + srcGroupId);

			return;
		}

		ServiceContext serviceContext = ServiceContextFactory.getInstance(
			JournalMap.class.getName(), httpServletRequest);

		ServiceContext pageTemplateServiceContext =
			ServiceContextFactory.getInstance(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayServiceContext =
			ServiceContextFactory.getInstance(
				AssetDisplayPageEntry.class.getName(), httpServletRequest);

		String structureKey = _getStructureKey();
		String templateKey = _getTemplateKey();
		long structureId = _getStructureId();

		for (HashMap<String, Object> gallery : galleries) {
			_convertGallery(
				gallery, srcGroupIdLong, desGroupId, structureKey, templateKey,
				structureId, liferay6Finder, serviceContext,
				pageTemplateServiceContext, assetDisplayServiceContext);
		}
	}

	@Override
	protected void revertConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Revert not implemented for OYGalleryJournalArticleConvert");
	}

	private void _convertGallery(
			HashMap<String, Object> gallery, long srcGroupId, long desGroupId,
			String structureKey, String templateKey, long structureId,
			Liferay6Finder liferay6Finder, ServiceContext serviceContext,
			ServiceContext pageTemplateServiceContext,
			ServiceContext assetDisplayServiceContext)
		throws ClassNotFoundException, PortalException, SQLException {

		long galleryId = _getLong(gallery, "galleryid");
		String galleryName = _getString(gallery, "name");
		Date createDate = _getDate(gallery, "createdate");
		Date displayDate = _getDate(gallery, "date_");

		if ((galleryName == null) || galleryName.isEmpty()) {
			galleryName = "gallery-" + galleryId;
		}

		String srcJournalId = "gallery-" + srcGroupId + "-" + galleryId;

		if (_journalMapLocalService.alreadyConverted(srcJournalId)) {
			_log.warn(
				"Gallery already converted, skipping: galleryId=" + galleryId);

			return;
		}

		long[] srcCategoryIds = _getSrcCategoryIds(galleryId, liferay6Finder);
		long[] desCategoryIds = _getDesCategoryIds(srcCategoryIds);
		String[] tagNames = _getTagNames(galleryId, liferay6Finder);

		List<HashMap<String, Object>> galleryFiles =
			liferay6Finder.findGalleryFilesByGalleryId(galleryId);

		Document document = SAXReaderUtil.createDocument();

		Element rootElement = JournalUtil.getRootElement(
			document, new String[] {"fa_IR"});

		int imageCount = 0;

		for (HashMap<String, Object> galleryFile : galleryFiles) {
			long fileId = _getLong(galleryFile, "fileid");

			if (fileId <= 0) {
				continue;
			}

			DocumentMap documentMap =
				_documentMapLocalService.fetchFileDocumentMaps(
					String.valueOf(srcGroupId), String.valueOf(fileId));

			if (documentMap == null) {
				_log.warn(
					"DocumentMap not found for fileId=" + fileId +
						", srcGroupId=" + srcGroupId + ". Skipping file.");

				continue;
			}

			FileEntry fileEntry = null;

			try {
				fileEntry = _dlAppLocalService.getFileEntry(
					documentMap.getDesFileEntryId());
			}
			catch (Exception e) {
				_log.warn(
					"FileEntry not found for desFileEntryId=" +
						documentMap.getDesFileEntryId() + ". Skipping file.");

				continue;
			}

			String imageJson = JournalUtil.generateDocumentJSONOString(
				fileEntry, JournalUtil.DOCUMENT_TYPE_DOCUMENT);

			HashMap<String, String> fieldValues = new HashMap<>();

			fieldValues.put("fa_IR", imageJson);

			String instanceId = PwdGenerator.getPassword(
				PwdGenerator.KEY3, 8, false);

			JournalUtil.addDynamicElementElement(
				rootElement, _getFieldName(), _getFieldDataType(),
				_getFieldIndexType(), instanceId, fieldValues);

			imageCount++;
		}

		if (imageCount == 0) {
			_log.warn(
				"No convertible images found for galleryId=" + galleryId +
					". Creating empty gallery article.");
		}

		Map<Locale, String> titleMap = new HashMap<>();

		Locale defaultLocale = LocaleUtil.getDefault();

		titleMap.put(defaultLocale, galleryName);

		Map<Locale, String> descriptionMap = new HashMap<>();

		descriptionMap.put(defaultLocale, galleryName);

		serviceContext.setAssetCategoryIds(desCategoryIds);
		serviceContext.setAssetTagNames(tagNames);

		Date modifiedDate = (createDate != null) ? createDate : new Date();
		Date articleDisplayDate = (displayDate != null) ? displayDate : modifiedDate;

		try {
			JournalMap journalMap = _journalMapLocalService.addJournalMap(
				String.valueOf(srcGroupId), srcJournalId, "image-gallery",
				desGroupId, String.valueOf(srcGroupId), galleryName, titleMap,
				descriptionMap, document.asXML(), structureKey, templateKey,
				structureId, createDate, modifiedDate, articleDisplayDate,
				"Gallery", serviceContext, pageTemplateServiceContext,
				assetDisplayServiceContext);

			if (journalMap != null) {
				_log.warn(
					"Gallery converted successfully: galleryId=" + galleryId +
						", journalMapId=" + journalMap.getJournalMapId());
			}
		}
		catch (Exception e) {
			_log.error(
				"Failed to convert gallery: galleryId=" + galleryId + ": " +
					e.getMessage(),
				e);
		}
	}

	private long[] _getDesCategoryIds(long[] srcCategoryIds)
		throws PortalException {

		long[] categoryIds = new long[0];

		for (long srcCategoryId : srcCategoryIds) {
			CategoryMap categoryMap =
				_categoryMapLocalService.getCategoryMap(srcCategoryId);

			if (categoryMap != null) {
				categoryIds = ArrayUtil.append(
					categoryIds, categoryMap.getDesCategoryId());
			}
		}

		return categoryIds;
	}

	private String _getFieldDataType() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.IMAGE_GALLERY_SETTING,
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE,
			"document-library");
	}

	private String _getFieldIndexType() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.IMAGE_GALLERY_SETTING,
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE, "keyword");
	}

	private String _getFieldName() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.IMAGE_GALLERY_SETTING,
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME, "other_images");
	}

	private long _getLong(HashMap<String, Object> map, String key) {
		Object value = map.get(key);

		if (value instanceof Long) {
			return (Long)value;
		}

		if (value instanceof Number) {
			return ((Number)value).longValue();
		}

		return 0L;
	}

	private Date _getDate(HashMap<String, Object> map, String key) {
		Object value = map.get(key);

		if (value instanceof Date) {
			return (Date)value;
		}

		return new Date();
	}

	private String _getString(HashMap<String, Object> map, String key) {
		Object value = map.get(key);

		if (value != null) {
			return value.toString();
		}

		return null;
	}

	private long _getStructureId() {
		long configStructureId = _configuration.structureId();

		if (configStructureId > 0) {
			return configStructureId;
		}

		String structureId = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.IMAGE_GALLERY_SETTING,
			ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID, "0");

		try {
			return Long.parseLong(structureId);
		}
		catch (NumberFormatException e) {
			return 0;
		}
	}

	private String _getStructureKey() {
		long structureId = _getStructureId();

		if (structureId <= 0) {
			return "BASIC-WEB-CONTENT";
		}

		DDMStructure ddmStructure =
			_ddmStructureLocalService.fetchDDMStructure(structureId);

		if (Validator.isNull(ddmStructure)) {
			return null;
		}

		return ddmStructure.getStructureKey();
	}

	private long[] _getSrcCategoryIds(
			long galleryId, Liferay6Finder liferay6Finder)
		throws ClassNotFoundException, SQLException {

		List<HashMap<String, Object>> assetCategories =
			liferay6Finder.findAssetEntriesAssetCategories(galleryId);

		long[] categoryIds = new long[0];

		for (HashMap<String, Object> assetCategory : assetCategories) {
			long categoryId = _getLong(assetCategory, "categoryid");

			if (categoryId > 0) {
				categoryIds = ArrayUtil.append(categoryIds, categoryId);
			}
		}

		return categoryIds;
	}

	private String[] _getTagNames(
			long galleryId, Liferay6Finder liferay6Finder)
		throws ClassNotFoundException, SQLException {

		List<HashMap<String, Object>> assetTags =
			liferay6Finder.findAssetEntriesAssetTagsByC(galleryId);

		String[] tagNames = new String[0];

		for (HashMap<String, Object> assetTag : assetTags) {
			String name = _getString(assetTag, "name");

			if (Validator.isNotNull(name) && AssetUtil.isValidWord(name)) {
				tagNames = ArrayUtil.append(tagNames, name);
			}
		}

		return tagNames;
	}

	private long _getTemplateId() {
		long configTemplateId = _configuration.templateId();

		if (configTemplateId > 0) {
			return configTemplateId;
		}

		String templateId = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.IMAGE_GALLERY_SETTING,
			ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID, "0");

		try {
			return Long.parseLong(templateId);
		}
		catch (NumberFormatException e) {
			return 0;
		}
	}

	private String _getTemplateKey() {
		long templateId = _getTemplateId();

		if (templateId <= 0) {
			return "BASIC-WEB-CONTENT";
		}

		DDMTemplate ddmTemplate =
			_ddmTemplateLocalService.fetchDDMTemplate(templateId);

		if (Validator.isNull(ddmTemplate)) {
			return null;
		}

		return ddmTemplate.getTemplateKey();
	}

	private static final Log _log = LogFactoryUtil.getLog(
		OYGalleryJournalArticleConvert.class);

	@Reference
	private CategoryMapLocalService _categoryMapLocalService;

	private volatile OYGalleryConvertConfiguration _configuration;

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private DDMStructureLocalService _ddmStructureLocalService;

	@Reference
	private DDMTemplateLocalService _ddmTemplateLocalService;

	@Reference
	private DLAppLocalService _dlAppLocalService;

	@Reference
	private DocumentMapLocalService _documentMapLocalService;

	private String[] _excludedSrcGroupIds = new String[0];

	@Reference
	private JournalMapLocalService _journalMapLocalService;

	@Reference
	private Liferay6FinderUtils _liferay6FinderUtils;

}
