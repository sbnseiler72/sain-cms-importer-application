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

package ir.sain.cmsimporter.service.impl;

import com.liferay.asset.display.page.constants.AssetDisplayPageConstants;
import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.asset.display.page.service.AssetDisplayPageEntryLocalService;
import com.liferay.asset.kernel.model.AssetEntry;
import com.liferay.asset.kernel.model.AssetLinkConstants;
import com.liferay.dynamic.data.mapping.service.DDMStructureService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.layout.page.template.service.LayoutPageTemplateEntryService;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.image.ImageToolUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.CalendarFactoryUtil;

import ir.sain.cmsimporter.constants.JournalMapConstants;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.base.JournalMapLocalServiceBaseImpl;

import java.io.File;
import java.io.IOException;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * The implementation of the journal map local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>ir.sain.cmsimporter.service.JournalMapLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Nader Jafari
 * @see JournalMapLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=ir.sain.cmsimporter.model.JournalMap",
	service = AopService.class
)
public class JournalMapLocalServiceImpl extends JournalMapLocalServiceBaseImpl {

	public JournalMap addJournalMap(
		String srcGroupId, String srcJournalId, String type, long desGroupId,
		String rootFolderName, String folderName, Map<Locale, String> titleMap,
		Map<Locale, String> descriptionMap, String journalContent,
		String structureKey, long structureId, String templateKey,
		Date createDate, Date modifiedDate, Date displayDate,
		LayoutPageTemplateEntry layoutPageTemplateEntry, boolean indexable,
		boolean smallImage, String smallImageURL, File smallImageFile,
		ServiceContext journalFolderServiceContext,
		ServiceContext journalArticleServiceContext,
		ServiceContext assetDisplayServiceContext) {

        JournalMap journalMap = null;

		if (alreadyConverted(srcJournalId)) {
			List<JournalMap> journalMapList = getJournalMapBYSJ_S(
				srcJournalId, JournalMapConstants.STATUS_CONVERTED);

            journalMap = journalMapList.get(0);
		}else{
            journalMap = getFailedJournalMap(srcJournalId);

            if (journalMap == null) {
                long journalMapId = counterLocalService.increment();

                journalMap = journalMapPersistence.create(journalMapId);
            }

            journalMap.setSrcGroupId(srcGroupId);
            journalMap.setSrcJournalId(srcJournalId);
            journalMap.setType(type);
        }



		JournalArticle journalArticle = null;
		JournalFolder journalFolder = null;

		try {
			journalFolder = _addOrFetchJournalFolder(
				desGroupId, folderName, rootFolderName,
				journalFolderServiceContext);

			journalArticle = _addOrUpdateJournalArticle(
				desGroupId, journalFolder.getFolderId(), titleMap,
				descriptionMap, journalContent, structureKey, templateKey,
				createDate, modifiedDate, displayDate, layoutPageTemplateEntry,
				indexable, smallImage, smallImageURL, smallImageFile,
				journalArticleServiceContext, assetDisplayServiceContext, journalMap.getDesJournalId());
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		if (journalArticle != null) {
			journalMap.setStatus(JournalMapConstants.STATUS_CONVERTED);
			journalMap.setDesJournalId(journalArticle.getResourcePrimKey());

			_log.warn(
				"The Journal Article has been converted. Journal Article Id: " +
					journalArticle.getArticleId() + " With group id: " +
						desGroupId + " journal Map Id: " +
							journalMap.getJournalMapId());
		}
		else {
			_log.error(
				"Failed to convert Journal Article with src journal ID: " +
					srcJournalId + " in des group id: " + desGroupId);

			journalMap.setStatus(JournalMapConstants.STATUS_FAILED_TO_CONVERT);
		}

		return journalMapPersistence.update(journalMap);
	}

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.JournalMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.JournalMapLocalServiceUtil</code>.
	 */
	public JournalMap addJournalMap(
		String srcGroupId, String srcJournalId, String type, long desGroupId,
		String srcNameDocumentMap, String titleDocumentMap,
		Map<Locale, String> titleMap, Map<Locale, String> descriptionMap,
		String journalContent, String structureKey, String templateKey,
		long structureId, Date createDate, Date modifiedDate, Date displayDate,
		String rootFolderName, ServiceContext serviceContext,
		ServiceContext pageTemplateServiceContext,
		ServiceContext assetDisplayServiceContext) {

		List<JournalMap> journalMaps = getJournalMapBYSJ_S(
			srcJournalId, JournalMapConstants.STATUS_CONVERTED);

		if ((journalMaps != null) && !journalMaps.isEmpty()) {
			JournalMap current = journalMaps.get(0);

			long currentId = current.getDesJournalId();

			System.err.println(
				"This journal before converted. journalArticleId = " +
					currentId);

			return null;
		}

		long journalMapId = counterLocalService.increment();

		JournalMap journalMap = journalMapPersistence.create(journalMapId);

		journalMap.setSrcGroupId(srcGroupId);
		journalMap.setSrcJournalId(srcJournalId);
		journalMap.setType(type);

		JournalArticle journalArticle = null;
		JournalFolder journalFolder;

		try {
			switch (type) {
				case "image-gallery":
					journalFolder = _addOrFetchJournalFolder(
						desGroupId, srcNameDocumentMap, titleDocumentMap,
						rootFolderName, serviceContext);

					journalArticle = _addOrUpdateJournalArticle(
						desGroupId, journalFolder.getFolderId(), titleMap,
						descriptionMap, journalContent, structureKey,
						templateKey, structureId, createDate, modifiedDate,
						displayDate, type, serviceContext,
						pageTemplateServiceContext, assetDisplayServiceContext);

					break;
				case "web-part":
					JournalFolder rootFolder = _addOrFetchRootFolder(
						desGroupId, rootFolderName, "Root Folder",
						serviceContext);

					journalArticle = _addOrUpdateJournalArticle(
						desGroupId, rootFolder.getFolderId(), titleMap,
						descriptionMap, journalContent, structureKey,
						templateKey, structureId, createDate, modifiedDate,
						displayDate, type, serviceContext,
						pageTemplateServiceContext, assetDisplayServiceContext);

					break;
				case "news":
					journalFolder = _addOrFetchJournalFolder(
						desGroupId, type, "News Journal Folder", rootFolderName,
						serviceContext);

					journalArticle = _addOrUpdateJournalArticle(
						desGroupId, journalFolder.getFolderId(), titleMap,
						descriptionMap, journalContent, structureKey,
						templateKey, structureId, createDate, modifiedDate,
						displayDate, type, serviceContext,
						pageTemplateServiceContext, assetDisplayServiceContext);

					break;
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();

			System.err.println("ERROR " + exception.getMessage());
		}

		if (journalArticle != null) {
			journalMap.setStatus(JournalMapConstants.STATUS_CONVERTED);
			journalMap.setDesJournalId(journalArticle.getResourcePrimKey());
		}
		else {
			_log.warn("Null Journal Article");
			journalMap.setStatus(JournalMapConstants.STATUS_FAILED_TO_CONVERT);
		}

		return journalMapPersistence.update(journalMap);
	}

	public boolean alreadyConverted(String srcJournalId) {
		List<JournalMap> journalMaps = getJournalMapBYSJ_S(
			srcJournalId, JournalMapConstants.STATUS_CONVERTED);

		if ((journalMaps != null) && !journalMaps.isEmpty()) {
			JournalMap journalMap = journalMaps.get(0);

			long articleId = journalMap.getDesJournalId();

			_log.warn(
				"This journal article already converted. Journal Article Id: " +
					articleId + " journal Map Id: " +
						journalMap.getJournalMapId());

			return true;
		}

		return false;
	}

	public JournalMap deleteJournalMapBYSJ_S(String srcJournalId, int status)
		throws PortalException {

		List<JournalMap> journalMaps = getJournalMapBYSJ_S(
			srcJournalId, status);

		if (journalMaps.isEmpty()) {
			JournalMap journalMap = journalMaps.get(0);

			journalMapPersistence.removeBySJ_S(srcJournalId, status);

			if (status == JournalMapConstants.STATUS_CONVERTED) {
				long journalArticleId = journalMap.getDesJournalId();

				journalArticleLocalService.deleteJournalArticle(
					journalArticleId);

				AssetEntry assetEntry = assetEntryLocalService.fetchEntry(
					JournalArticle.class.getName(), journalArticleId);

				if (assetEntry != null) {
					assetEntryLocalService.deleteEntry(assetEntry);
				}
			}

			return journalMap;
		}

		return null;
	}

	public void deleteJournalMaps(long organizationId, String type) {
		OrganizationMap organizationMap =
			organizationMapPersistence.fetchByPrimaryKey(organizationId);

		if (organizationMap != null) {
			if (type.equals("all")) {
				journalMapPersistence.removeBysrcGroupId(
					organizationMap.getSrcGroupId());
			}
			else {
				journalMapPersistence.removeBySG_T(
					organizationMap.getSrcGroupId(), type);
			}
		}
	}

	public JournalMap getFailedJournalMap(String srcJournalId) {
		List<JournalMap> journalMaps = getJournalMapBYSJ_S(
			srcJournalId, JournalMapConstants.STATUS_FAILED_TO_CONVERT);

		if ((journalMaps != null) && !journalMaps.isEmpty()) {
			return journalMaps.get(0);
		}

		return null;
	}

	public List<JournalMap> getJournalMapBYSJ_S(
		String srcJournalId, int status) {

		return journalMapPersistence.findBySJ_S(srcJournalId, status);
	}

	public List<JournalMap> getJournalMapBySrcGroupId(String srcGroupId) {
		return journalMapPersistence.findBysrcGroupId(srcGroupId);
	}

	protected void validate(File smalImageFile) throws PortalException {
		try {
			if (smalImageFile != null) {
				ImageToolUtil.getImage(smalImageFile);
			}
		}
		catch (IOException ioException) {
			throw new PortalException(ioException);
		}
	}

	private JournalArticle _addOrUpdateJournalArticle(
            long groupId, long folderId, Map<Locale, String> titleMap,
            Map<Locale, String> descriptionMap, String content,
            String structureKey, String templateKey, Date createDate,
            Date modifiedDate, Date displayDate,
            LayoutPageTemplateEntry layoutPageTemplateEntry, boolean indexable,
            boolean smallImage, String smallImageURL, File smallImageFile,
            ServiceContext journalServiceContext,
            ServiceContext assetDisplayServiceContext, long resourcePrimKey)
		throws PortalException {

		long classNameId = _classNameLocalService.getClassNameId(
			JournalArticle.class.getName());

		validate(smallImageFile);

		Calendar displayCalendar = CalendarFactoryUtil.getCalendar(
			displayDate.getTime());

		int displayDateMonth = displayCalendar.get(Calendar.MONTH);
		int displayDateDay = displayCalendar.get(Calendar.DATE);
		int displayDateYear = displayCalendar.get(Calendar.YEAR);
		int displayDateHour = displayCalendar.get(Calendar.HOUR);
		int displayDateMinute = displayCalendar.get(Calendar.MINUTE);

        JournalArticle latestJournalArticle= journalArticleLocalService.fetchLatestArticle(resourcePrimKey);

        JournalArticle journalArticle = null;

        if (resourcePrimKey > 0) {

            if (latestJournalArticle == null) {
                _log.warn("Latest journal article is null for " + resourcePrimKey);
            } else if (latestJournalArticle.getVersion() != 1.0) {
                _log.warn("Skip to update journal article because" +
                        " the latest journal article updated manually! article Id: " + latestJournalArticle.getArticleId());
                return latestJournalArticle;
            }

            _log.info("Try to update journalArticle with resourcePrimKey: " + resourcePrimKey + "and article Id: "+
                    latestJournalArticle.getArticleId());


            journalArticle = journalArticleLocalService.updateArticle(
                    journalServiceContext.getUserId(), groupId, folderId, latestJournalArticle.getArticleId(),
                    latestJournalArticle.getVersion(),
                    titleMap, descriptionMap, content, structureKey,
                    templateKey, null, displayDateMonth, displayDateDay,
                    displayDateYear, displayDateHour, displayDateMinute, 0, 0, 0, 0, 0,
                    true, 0, 0, 0, 0, 0, true, indexable, smallImage, smallImageURL,
                    smallImageFile, null, null, journalServiceContext);
        }else{

            journalArticle = journalArticleLocalService.addArticle(
                    journalServiceContext.getUserId(), groupId, folderId, 0, 0, null,
                    true, 1.0, titleMap, descriptionMap, content, structureKey,
                    templateKey, null, displayDateMonth, displayDateDay,
                    displayDateYear, displayDateHour, displayDateMinute, 0, 0, 0, 0, 0,
                    true, 0, 0, 0, 0, 0, true, indexable, smallImage, smallImageURL,
                    smallImageFile, null, null, journalServiceContext);

        }

		journalArticle.setCreateDate(createDate);
		journalArticle.setModifiedDate(modifiedDate);

		journalArticleLocalService.updateJournalArticle(journalArticle);

		AssetEntry assetEntry = assetEntryLocalService.getEntry(
			JournalArticle.class.getName(),
			journalArticle.getResourcePrimKey());

		assetEntry.setCreateDate(createDate);
		assetEntry.setModifiedDate(modifiedDate);
		assetEntry.setPublishDate(displayDate);

		assetEntryLocalService.updateAssetEntry(assetEntry);

		assetEntry.setCreateDate(createDate);
		assetEntry.setModifiedDate(modifiedDate);
		assetEntry.setPublishDate(displayDate);
		assetEntry.setClassName(JournalArticle.class.getName());
		assetEntry.setClassNameId(classNameId);
		assetEntry.setClassPK(journalArticle.getResourcePrimKey());

		AssetDisplayPageEntry assetDisplayPageEntry =
			_assetDisplayPageEntryLocalService.fetchAssetDisplayPageEntry(
				groupId, classNameId, journalArticle.getResourcePrimKey());

		try {
			if (assetDisplayPageEntry == null) {
				assetDisplayPageEntry =
					_assetDisplayPageEntryLocalService.addAssetDisplayPageEntry(
						journalServiceContext.getUserId(), groupId, classNameId,
						journalArticle.getResourcePrimKey(),
						layoutPageTemplateEntry.getLayoutPageTemplateEntryId(),
						AssetDisplayPageConstants.TYPE_DEFAULT,
						assetDisplayServiceContext);

				_log.warn(
					"AssetDisplayPageEntry added with id: " +
						assetDisplayPageEntry.getAssetDisplayPageEntryId());
			}
			else {
				_log.warn(
					"AssetDisplayPageEntry exist with id: " +
						assetDisplayPageEntry.getAssetDisplayPageEntryId());

				_assetDisplayPageEntryLocalService.updateAssetDisplayPageEntry(
					assetDisplayPageEntry.getAssetDisplayPageEntryId(),
					layoutPageTemplateEntry.getLayoutPageTemplateEntryId(),
					AssetDisplayPageConstants.TYPE_DEFAULT);
			}
		}
		catch (Exception exception) {
			throw new PortalException(exception);
		}

		return journalArticle;
	}


	private JournalArticle _addOrUpdateJournalArticle(
		long groupId, long folderId, Map<Locale, String> titleMap,
		Map<Locale, String> descriptionMap, String content, String structureKey,
		String templateKey, long structureId, Date createDate,
		Date modifiedDate, Date displayDate, String type,
		ServiceContext serviceContext,
		ServiceContext pageTemplateServiceContext,
		ServiceContext assetDisplayServiceContext) {

		JournalArticle journalArticle;

		try {
			journalArticle = journalArticleLocalService.addArticle(
				serviceContext.getUserId(), groupId, folderId, titleMap,
				descriptionMap, content, structureKey, templateKey,
				serviceContext);
		}
		catch (Exception exception) {
			exception.printStackTrace();
			System.err.println("empty journal article");

			return null;
		}

		/*		journalArticle.setSmallImage(true);
				journalArticle.setSmallImageURL(smallImageURL);*/

		journalArticleLocalService.updateJournalArticle(journalArticle);

		serviceContext.setCreateDate(createDate);
		serviceContext.setModifiedDate(modifiedDate);

		long[] assetCategories = serviceContext.getAssetCategoryIds();
		String[] assetTags = serviceContext.getAssetTagNames();

		if (((assetTags != null) && (assetTags.length > 0)) ||
			((assetCategories != null) && (assetCategories.length > 0))) {

			AssetEntry assetEntry = null;

			try {
				/*assetEntry = assetEntryLocalService.updateEntry(serviceContext.getUserId(),
						groupId, journalArticle.getCreateDate(), journalArticle.getModifiedDate(),
						JournalArticle.class.getName(), journalArticle.getClassPK(), journalArticle.getUuid(), 0,
						serviceContext.getAssetCategoryIds(),
						serviceContext.getAssetTagNames(), true, true, createDate, null, displayDate, null,
						ContentTypes.TEXT_HTML, journalArticle.getTitle(), null, null, null,
						null, 0, 0, null);*/

				assetEntry = assetEntryLocalService.updateEntry(
					serviceContext.getUserId(), groupId,
					JournalArticle.class.getName(),
					journalArticle.getResourcePrimKey(),
					serviceContext.getAssetCategoryIds(),
					serviceContext.getAssetTagNames());
			}
			catch (PortalException portalException) {
				portalException.printStackTrace();
				System.out.println(
					"error for update asset entry. ( categories and tags )");
				journalArticleLocalService.deleteJournalArticle(journalArticle);

				return null;
			}

			try {
				assetLinkLocalService.updateLinks(
					serviceContext.getUserId(), assetEntry.getEntryId(),
					serviceContext.getAssetLinkEntryIds(),
					AssetLinkConstants.TYPE_RELATED);
			}
			catch (PortalException portalException) {
				portalException.printStackTrace();
				System.out.println(
					"error for update links. ( categories and tags )");
				journalArticleLocalService.deleteJournalArticle(journalArticle);

				return null;
			}
		}

		AssetEntry assetEntry = null;

		try {
			assetEntry = assetEntryLocalService.getEntry(
				JournalArticle.class.getName(),
				journalArticle.getResourcePrimKey());
		}
		catch (PortalException portalException) {
			portalException.printStackTrace();
			System.out.println("error for get entry");
			journalArticleLocalService.deleteJournalArticle(journalArticle);

			return null;
		}

		long classNameId = _classNameLocalService.getClassNameId(
			JournalArticle.class.getName());

		if (assetEntry != null) {
			assetEntry.setCreateDate(createDate);
			assetEntry.setModifiedDate(modifiedDate);
			assetEntry.setPublishDate(displayDate);
			assetEntry.setClassName(JournalArticle.class.getName());
			assetEntry.setClassNameId(classNameId);
			assetEntry.setClassPK(journalArticle.getResourcePrimKey());
			//		AssetEntryLocalServiceUtil.updateAssetEntry(assetEntry);

			assetEntryLocalService.updateAssetEntry(assetEntry);
		}
		else {
			System.err.println(
				"can not create asset entry for journal article by resource" +
					"primary key : " + journalArticle.getResourcePrimKey());
			journalArticleLocalService.deleteJournalArticle(journalArticle);

			return null;
		}

		if (type.equals("news") || type.equals("web-part")) {
			LayoutPageTemplateEntry layoutPageTemplateEntry = null;

			try {
				layoutPageTemplateEntry = _addOrFetchLayoutPageTemplateEntry(
					structureId, "CI_Content", groupId,
					pageTemplateServiceContext);
			}
			catch (PortalException portalException) {
				portalException.printStackTrace();
				System.out.println(
					"error for add or fetch layout page template");
			}

			try {
				_assetDisplayPageEntryLocalService.addAssetDisplayPageEntry(
					serviceContext.getUserId(), groupId, classNameId,
					journalArticle.getResourcePrimKey(),
					layoutPageTemplateEntry.getLayoutPageTemplateEntryId(),
					assetDisplayServiceContext);
			}
			catch (Exception exception) {
				exception.printStackTrace();
				System.out.println("error for add asset display page");
			}
		}

		return journalArticle;
	}

	private JournalFolder _addOrFetchJournalFolder(
			long groupId, String folderName, String description,
			ServiceContext serviceContext)
		throws PortalException {

		JournalFolder journalFolder = journalFolderLocalService.fetchFolder(
			groupId, folderName);

		if (journalFolder == null) {
			journalFolder = journalFolderLocalService.addFolder(
				serviceContext.getUserId(), groupId, 0, folderName, description,
				serviceContext);
		}

		return journalFolder;
	}

	private JournalFolder _addOrFetchJournalFolder(
			long groupId, String name, String description,
			String rootFolderName, ServiceContext serviceContext)
		throws PortalException {

		JournalFolder rootFolder = _addOrFetchRootFolder(
			groupId, rootFolderName, description, serviceContext);
		JournalFolder journalFolder = journalFolderLocalService.fetchFolder(
			groupId, name);

		if (journalFolder == null) {
			journalFolder = journalFolderLocalService.addFolder(
				serviceContext.getUserId(), groupId, rootFolder.getFolderId(),
				name, description, serviceContext);
		}

		return journalFolder;
	}

	private LayoutPageTemplateEntry _addOrFetchLayoutPageTemplateEntry(
			long structureId, String name, long desGroupId,
			ServiceContext serviceContext)
		throws PortalException {

		long classNameId = _classNameLocalService.getClassNameId(
			JournalArticle.class.getName());

		LayoutPageTemplateEntry layout =
			_layoutPageTemplateEntryService.fetchDefaultLayoutPageTemplateEntry(
				desGroupId, classNameId, structureId);

		if (layout == null) {
			layout = _layoutPageTemplateEntryService.addLayoutPageTemplateEntry(
				desGroupId, 0, classNameId, structureId, name, 0,
				serviceContext);

			layout =
				_layoutPageTemplateEntryService.updateLayoutPageTemplateEntry(
					layout.getLayoutPageTemplateEntryId(), true);
		}

		return layout;
	}

	private JournalFolder _addOrFetchRootFolder(
			long groupId, String name, String description,
			ServiceContext serviceContext)
		throws PortalException {

		JournalFolder journalFolder = journalFolderLocalService.fetchFolder(
			groupId, name);

		if (journalFolder == null) {
			journalFolder = journalFolderLocalService.addFolder(
				serviceContext.getUserId(), groupId, 0, name, description,
				serviceContext);
		}

		return journalFolder;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		JournalMapLocalServiceImpl.class);

	@Reference
	private AssetDisplayPageEntryLocalService
		_assetDisplayPageEntryLocalService;

	@Reference
	private ClassNameLocalService _classNameLocalService;

	@Reference
	private DDMStructureService _ddmStructureService;

	@Reference
	private LayoutPageTemplateEntryService _layoutPageTemplateEntryService;

}
