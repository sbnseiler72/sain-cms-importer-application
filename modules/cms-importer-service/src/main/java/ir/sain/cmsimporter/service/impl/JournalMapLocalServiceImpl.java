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

import com.liferay.asset.display.page.service.AssetDisplayPageEntryService;
import com.liferay.asset.kernel.model.AssetEntry;
import com.liferay.asset.kernel.model.AssetLinkConstants;
import com.liferay.asset.kernel.service.AssetEntryLocalServiceUtil;
import com.liferay.dynamic.data.mapping.service.DDMStructureService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalFolder;
import com.liferay.journal.service.JournalArticleLocalServiceUtil;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.layout.page.template.service.LayoutPageTemplateEntryService;
import com.liferay.portal.aop.AopService;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.ContentTypes;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.constants.JournalMapConstants;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.base.JournalMapLocalServiceBaseImpl;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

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

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.JournalMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.JournalMapLocalServiceUtil</code>.
	 */

	public JournalMap addJournalMap(String srcGroupId, String srcJournalId, String type, long desGroupId, String srcNameDocumentMap, String titleDocumentMap, Map<Locale, String> titleMap, Map<Locale, String> descriptionMap, String journalContent, String structureKey, String templateKey, long structureId, Date createDate, Date modifiedDate, Date displayDate, String rootFolderName, ServiceContext serviceContext, ServiceContext pageTemplateServiceContext, ServiceContext assetDisplayServiceContext) {

		List<JournalMap> journalMaps = getJournalMapBYSJ_S(srcJournalId, JournalMapConstants.STATUS_CONVERTED);
		if (Validator.isNotNull(journalMaps) && journalMaps.size() > 0){
			JournalMap current = journalMaps.get(0);
			long currentId = current.getDesJournalId();
			System.err.println("this journal before converted. journalArticleId = " + currentId);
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

			switch (type){
				case "image-gallery" :
					journalFolder = addOrFetchJournalFolder(desGroupId, srcNameDocumentMap, titleDocumentMap, rootFolderName, serviceContext);
					journalArticle = addJournalArticle(desGroupId, journalFolder.getFolderId(), titleMap, descriptionMap, journalContent, structureKey, templateKey, structureId, createDate, modifiedDate, displayDate, type, serviceContext, pageTemplateServiceContext, assetDisplayServiceContext);
					break;
				case "web-part" :
					JournalFolder rootFolder = addOrFetchRootFolder(desGroupId, rootFolderName, "Root Folder", serviceContext);
					journalArticle = addJournalArticle(desGroupId, rootFolder.getFolderId(), titleMap, descriptionMap, journalContent, structureKey, templateKey, structureId, createDate, modifiedDate, displayDate, type, serviceContext, pageTemplateServiceContext, assetDisplayServiceContext);
					break;
				case "news" :
					journalFolder = addOrFetchJournalFolder(desGroupId, type, "News Journal Folder", rootFolderName, serviceContext);
					journalArticle = addJournalArticle(desGroupId, journalFolder.getFolderId(), titleMap, descriptionMap, journalContent, structureKey, templateKey, structureId, createDate, modifiedDate, displayDate, type, serviceContext, pageTemplateServiceContext, assetDisplayServiceContext);
					break;
			}
		}catch (Exception e){
			e.printStackTrace();
			System.err.println("ERROR " + e.getMessage());
		}

		if (Validator.isNotNull(journalArticle)){
			journalMap.setStatus(JournalMapConstants.STATUS_CONVERTED);
			journalMap.setDesJournalId(journalArticle.getResourcePrimKey());
		}else {
			System.out.println("here null journal article");
			journalMap.setStatus(JournalMapConstants.STATUS_FAILED_TO_CONVERT);
		}

		journalMapPersistence.update(journalMap);
		return journalMap;

	}

	public List<JournalMap> getJournalMapBYSJ_S(String srcJournalId, int status) {
		return  journalMapPersistence.findBySJ_S(srcJournalId, status);
	}

	public JournalMap deleteJournalMapBYSJ_S(String srcJournalId, int status) throws PortalException {
		List<JournalMap> journalMaps = getJournalMapBYSJ_S(srcJournalId, status);
		if (journalMaps.size() > 0){
			JournalMap journalMap = journalMaps.get(0);
			journalMapPersistence.removeBySJ_S(srcJournalId, status);
			if (status == JournalMapConstants.STATUS_CONVERTED) {
				long journalArticleId = journalMap.getDesJournalId();
				journalArticleLocalService.deleteJournalArticle(journalArticleId);
				AssetEntry assetEntry = assetEntryLocalService.fetchEntry(JournalArticle.class.getName(), journalArticleId);
				if (Validator.isNotNull(assetEntry)) {
					assetEntryLocalService.deleteEntry(assetEntry);
				}
			}
			return journalMap;
		}
		return null;
	}

	public void deleteJournalMaps(long organizationId, String type){
		OrganizationMap organizationMap = organizationMapPersistence.fetchByPrimaryKey(organizationId);
		if (organizationMap != null){
			if (type.equals("all")){
				journalMapPersistence.removeBysrcGroupId(organizationMap.getSrcGroupId());
			}else {
				journalMapPersistence.removeBySG_T(organizationMap.getSrcGroupId(), type);
			}
		}
	}

	private JournalFolder addOrFetchJournalFolder(long groupId, String name, String description, String rootFolderName, ServiceContext serviceContext) throws PortalException {
		JournalFolder rootFolder = addOrFetchRootFolder(groupId, rootFolderName, description, serviceContext);
		JournalFolder journalFolder = journalFolderLocalService.fetchFolder(groupId, name);

		if (journalFolder == null) {
			journalFolder = journalFolderLocalService.addFolder(serviceContext.getUserId(), groupId, rootFolder.getFolderId(), name, description, serviceContext);
		}
		return journalFolder;
	}

	private JournalFolder addOrFetchRootFolder(long groupId, String name, String description, ServiceContext serviceContext) throws PortalException {
		JournalFolder journalFolder = journalFolderLocalService.fetchFolder(groupId, name);
		if (journalFolder == null) {
			journalFolder = journalFolderLocalService.addFolder(serviceContext.getUserId(), groupId, 0, name, description, serviceContext);
		}
		return journalFolder;
	}

	private JournalArticle addJournalArticle(long groupId, long folderId, Map<Locale, String> titleMap, Map<Locale, String> descriptionMap, String content, String structureKey, String templateKey, long structureId, Date createDate, Date modifiedDate, Date displayDate, String type, ServiceContext serviceContext, ServiceContext pageTemplateServiceContext, ServiceContext assetDisplayServiceContext) {

		JournalArticle journalArticle;
		try {
			journalArticle  = journalArticleLocalService.addArticle(serviceContext.getUserId(), groupId, folderId, titleMap, descriptionMap, content, structureKey, templateKey, serviceContext);
		}catch (Exception e){
			e.printStackTrace();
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

		if ((Validator.isNotNull(assetTags) && assetTags.length > 0) || (Validator.isNotNull(assetCategories) && assetCategories.length > 0)){
			AssetEntry assetEntry = null;
			try {
				/*assetEntry = assetEntryLocalService.updateEntry(serviceContext.getUserId(),
						groupId, journalArticle.getCreateDate(), journalArticle.getModifiedDate(),
						JournalArticle.class.getName(), journalArticle.getClassPK(), journalArticle.getUuid(), 0,
						serviceContext.getAssetCategoryIds(),
						serviceContext.getAssetTagNames(), true, true, createDate, null, displayDate, null,
						ContentTypes.TEXT_HTML, journalArticle.getTitle(), null, null, null,
						null, 0, 0, null);*/

				assetEntry = assetEntryLocalService.updateEntry(serviceContext.getUserId(), groupId, JournalArticle.class.getName(), journalArticle.getResourcePrimKey(), serviceContext.getAssetCategoryIds(), serviceContext.getAssetTagNames());

			} catch (PortalException e) {
				e.printStackTrace();
				System.out.println("error for update asset entry. ( categories and tags )");
				journalArticleLocalService.deleteJournalArticle(journalArticle);
				return null;
			}

			try {
				assetLinkLocalService.updateLinks(serviceContext.getUserId(), assetEntry.getEntryId(),
						serviceContext.getAssetLinkEntryIds(),
						AssetLinkConstants.TYPE_RELATED);
			} catch (PortalException e) {
				e.printStackTrace();
				System.out.println("error for update links. ( categories and tags )");
				journalArticleLocalService.deleteJournalArticle(journalArticle);
				return null;
			}
		}

		long classNameId = _classNameLocalService.getClassNameId(JournalArticle.class.getName());

		AssetEntry assetEntry = null;
		try {
			assetEntry = assetEntryLocalService.getEntry(JournalArticle.class.getName(), journalArticle.getResourcePrimKey());
		} catch (PortalException e) {
			e.printStackTrace();
			System.out.println("error for get entry");
			journalArticleLocalService.deleteJournalArticle(journalArticle);
			return null;
		}

		if (assetEntry != null) {

			assetEntry.setCreateDate(createDate);
			assetEntry.setModifiedDate(modifiedDate);
			assetEntry.setPublishDate(displayDate);
			assetEntry.setClassName(JournalArticle.class.getName());
			assetEntry.setClassNameId(classNameId);
			assetEntry.setClassPK(journalArticle.getResourcePrimKey());
//		AssetEntryLocalServiceUtil.updateAssetEntry(assetEntry);

			assetEntryLocalService.updateAssetEntry(assetEntry);

		}else {
			System.err.println("can not create asset entry for journal article by resource primary key : " + journalArticle.getResourcePrimKey());
			journalArticleLocalService.deleteJournalArticle(journalArticle);
			return null;
		}


		if (type.equals("news") || type.equals("web-part")) {

			LayoutPageTemplateEntry layoutPageTemplateEntry = null;
			try {
				layoutPageTemplateEntry = addOrFetchLayoutPageTemplateEntry(structureId, "CI_Content", groupId, pageTemplateServiceContext);
			} catch (PortalException e) {
				e.printStackTrace();
				System.out.println("error for add or fetch layout page template");
			}

			try {
				_assetDisplayPageEntryService.addAssetDisplayPageEntry(serviceContext.getUserId(), groupId, classNameId, journalArticle.getResourcePrimKey(), layoutPageTemplateEntry.getLayoutPageTemplateEntryId(), assetDisplayServiceContext);
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("error for add asset display page");
			}

		}

		return journalArticle;
	}

	private LayoutPageTemplateEntry addOrFetchLayoutPageTemplateEntry(long structureId, String name, long desGroupId, ServiceContext serviceContext) throws PortalException {

		long classNameId = _classNameLocalService.getClassNameId(JournalArticle.class.getName());


		LayoutPageTemplateEntry layout = _layoutPageTemplateEntryService.fetchDefaultLayoutPageTemplateEntry(desGroupId, classNameId, structureId);

		if (layout == null){

			layout = _layoutPageTemplateEntryService.addLayoutPageTemplateEntry(desGroupId, 0, classNameId, structureId, name, 0, serviceContext);

			layout = _layoutPageTemplateEntryService.updateLayoutPageTemplateEntry(layout.getLayoutPageTemplateEntryId(), true);
		}

		return layout;
	}

	@Reference
	private ClassNameLocalService _classNameLocalService;

	@Reference
	private LayoutPageTemplateEntryService _layoutPageTemplateEntryService;

	@Reference
	private DDMStructureService _ddmStructureService;

	@Reference
	private AssetDisplayPageEntryService _assetDisplayPageEntryService;
}