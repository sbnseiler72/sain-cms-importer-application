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

import com.liferay.document.library.kernel.exception.NoSuchFolderException;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.document.library.kernel.util.DLUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.constants.DocumentMapConstants;
import ir.sain.cmsimporter.exception.DuplicateSrcFileException;
import ir.sain.cmsimporter.exception.DuplicateSrcFolderException;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.base.DocumentMapLocalServiceBaseImpl;

import org.osgi.service.component.annotations.Component;

import java.util.List;

/**
 * The implementation of the document map local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>ir.sain.cmsimporter.service.DocumentMapLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Nader Jafari
 * @see DocumentMapLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=ir.sain.cmsimporter.model.DocumentMap",
	service = AopService.class
)
public class DocumentMapLocalServiceImpl
	extends DocumentMapLocalServiceBaseImpl {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.DocumentMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.DocumentMapLocalServiceUtil</code>.
	 */

	public DocumentMap addFileDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId, String srcParentFolderId, String srcFileId,
			String srcName, String description, String srcUrl, byte[] byteArray, ServiceContext serviceContext
	)
			throws PortalException, SystemException {

		if (Validator.isNotNull(fetchFileDocumentMaps(srcGroupId, srcFileId))) {
			System.err.println("This file before converted. srcFileId = " + srcFileId);
			return null;
		}

		validateFileDocumentMap(srcGroupId,srcFileId);

		User user = userLocalService.getUser(serviceContext.getUserId());

		long documentMapId = counterLocalService.increment();
		DocumentMap documentMap = documentMapPersistence.create(documentMapId);
		documentMap.setCompanyId(serviceContext.getCompanyId());
		documentMap.setUserId(serviceContext.getUserId());
		documentMap.setUserName(user.getFullName());
		documentMap.setSrcFileId(srcFileId);
		documentMap.setSrcGroupId(srcGroupId);
		documentMap.setSrcParentFolderId(srcParentFolderId);
		documentMap.setSrcName(srcName);
		documentMap.setType(DocumentMapConstants.TYPE_FILE);
		documentMap.setSrcUrl(srcUrl);

		FileEntry fileEntry = null;
		String previewURL = StringPool.BLANK;
		try {
			fileEntry = addFileEntry(desGroupId, parentFolderId, srcName, description, byteArray, serviceContext);
			previewURL = DLUtil.getDownloadURL(
					fileEntry, fileEntry.getLatestFileVersion(), null,
					StringPool.BLANK, false, false);
			System.err.println("convert one file");
		} catch (Exception e) {

		}

		if (Validator.isNotNull(fileEntry)) {
			documentMap.setDesFileEntryId(fileEntry.getFileEntryId());
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesUrl(StringPool.BLANK);
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		} else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		documentMapPersistence.update(documentMap);

		return documentMap;
	}

	public DocumentMap addFileDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId, String srcParentFolderId, String srcFileId,
			String srcName, String title, String mimeType, String extension, String description, String srcUrl,
			byte[] byteArray,long fileEntryId, ServiceContext serviceContext,
			ServiceContext dlFileEntryServiceContext
	)
			throws PortalException, SystemException {

		DocumentMap documentMap = fetchFileDocumentMaps(srcGroupId, srcFileId);

		if (Validator.isNotNull(fetchFileDocumentMaps(srcGroupId, srcFileId))) {
			_log.info("This file before converted With src File Id = " + srcFileId);
			return documentMap;
		}

		validateFileDocumentMap(srcGroupId, srcFileId);

		User user = userLocalService.getUser(serviceContext.getUserId());

		long documentMapId = counterLocalService.increment();
		documentMap = documentMapPersistence.create(documentMapId);
		documentMap.setCompanyId(serviceContext.getCompanyId());
		documentMap.setUserId(serviceContext.getUserId());
		documentMap.setUserName(user.getFullName());
		documentMap.setSrcFileId(srcFileId);
		documentMap.setSrcGroupId(srcGroupId);
		documentMap.setSrcParentFolderId(srcParentFolderId);
		documentMap.setSrcName(srcName);
		documentMap.setType(DocumentMapConstants.TYPE_FILE);
		documentMap.setSrcUrl(srcUrl);

		FileEntry fileEntry = null;
		String previewURL = StringPool.BLANK;
		try {

			if (fileEntryId == 0) {
				fileEntry = addFileEntry(desGroupId, parentFolderId, title, mimeType, extension, srcName,
						description, byteArray, dlFileEntryServiceContext);
			} else {
				fileEntry = getFileEntry(fileEntryId);
			}


			previewURL = DLURLHelperUtil.getDownloadURL(
					fileEntry, fileEntry.getLatestFileVersion(), null,
					StringPool.BLANK, false, false);
		} catch (Exception e) {
			_log.error(e);
		}

		if (Validator.isNotNull(fileEntry)) {
			documentMap.setDesFileEntryId(fileEntry.getFileEntryId());
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesUrl(previewURL);
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		} else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		documentMapPersistence.update(documentMap);

		return documentMap;
	}

	public DocumentMap addOrFetchFolderDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId, String srcParentFolderId, String srcFolderId,
			String srcName, String description, String title, ServiceContext serviceContext, ServiceContext dlFolderEntryServiceContext
	)
			throws PortalException, SystemException {

		DocumentMap temp = fetchFolderDocumentMaps(srcGroupId, srcFolderId);
		if (Validator.isNotNull(temp)) {
			System.err.println("this folder before converted. desFolderId = " + temp.getDesFolderId());
			return temp;
		}

		validateFolderDocumentMap(srcGroupId,srcFolderId);

		User user = userLocalService.getUser(serviceContext.getUserId());

		long documentMapId = counterLocalService.increment();
		DocumentMap documentMap = documentMapPersistence.create(documentMapId);
		documentMap.setCompanyId(serviceContext.getCompanyId());
		documentMap.setUserId(serviceContext.getUserId());
		documentMap.setUserName(user.getFullName());
		documentMap.setSrcFolderId(srcFolderId);
		documentMap.setSrcGroupId(srcGroupId);
		documentMap.setSrcParentFolderId(srcParentFolderId);
		documentMap.setSrcName(srcName);
		documentMap.setType(DocumentMapConstants.TYPE_FOLDER);
		documentMap.setTitle(title);

		Folder folder = null;

		try {
			folder = addFolder(desGroupId, parentFolderId, srcName, description, dlFolderEntryServiceContext);
		} catch (Exception e) {
			_log.error(e);
		}

		if (Validator.isNotNull(folder)) {
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesFolderId(folder.getFolderId());
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		} else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		documentMapPersistence.update(documentMap);

		return documentMap;

	}

	public DocumentMap addFolderDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId, String srcParentFolderId, String srcFolderId,
			String srcName, String description, String title, ServiceContext serviceContext,ServiceContext folderServiceContext
	)
			throws PortalException, SystemException {

		if (Validator.isNotNull(fetchFolderDocumentMaps(srcGroupId, srcFolderId))) {
			System.err.println("this folder before converted. srcFolderId = " + srcFolderId);
			return null;
		}

		validateFolderDocumentMap(srcGroupId,srcFolderId);

		User user = userLocalService.getUser(serviceContext.getUserId());

		long documentMapId = counterLocalService.increment();
		DocumentMap documentMap = documentMapPersistence.create(documentMapId);
		documentMap.setCompanyId(serviceContext.getCompanyId());
		documentMap.setUserId(serviceContext.getUserId());
		documentMap.setUserName(user.getFullName());
		documentMap.setSrcFolderId(srcFolderId);
		documentMap.setSrcGroupId(srcGroupId);
		documentMap.setSrcParentFolderId(srcParentFolderId);
		documentMap.setSrcName(srcName);
		documentMap.setType(DocumentMapConstants.TYPE_FOLDER);
		documentMap.setTitle(title);

		Folder folder = null;

		try {
			folder = addFolder(desGroupId, parentFolderId, srcName, description, folderServiceContext);
		} catch (Exception e) {
			_log.error(e);
		}

		if (Validator.isNotNull(folder)) {
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesFolderId(folder.getFolderId());
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		} else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		documentMapPersistence.update(documentMap);

		return documentMap;

	}

	public DocumentMap setContentTypeDocumentMap(long documentMapId, int contentType){
		DocumentMap documentMap = documentMapPersistence.fetchByPrimaryKey(documentMapId);
		if (Validator.isNotNull(documentMapId)){
			documentMap.setContentType(contentType);
			documentMapPersistence.update(documentMap);
		}
		return documentMap;
	}

	public List<DocumentMap> contentTypeDocumentMaps(String srcGroupId, int contentType){
		return documentMapPersistence.findBySG_CT(srcGroupId, contentType);
	}


	public DocumentMap fetchFolderDocumentMaps(String srcGroupId, String srcFolderId) {
		return documentMapPersistence.fetchBySG_SFD(srcGroupId, srcFolderId);
	}

	public DocumentMap fetchFileDocumentMaps(String srcGroupId, String srcFileId) {
		return documentMapPersistence.fetchBySG_SF(srcGroupId, srcFileId);
	}

	/*public DocumentMap getFirstDocumentMapBySF(String srcFileId){
		return documentMapPersistence.fetchBySF_First(srcFileId, null);
	}*/

	public List<DocumentMap> getDocumentMaps(String srcGroupId, long desParentFolderId, int type, int start, int end) throws PortalException {
		return documentMapPersistence.findBySG_DPF_T(srcGroupId, desParentFolderId, type, start, end);
	}

	public int getDocumentMapsCount(String srcGroupId, long desParentFolderId, int type) throws PortalException {
		return documentMapPersistence.countBySG_DPF_T(srcGroupId, desParentFolderId, type);
	}

//	Todo: This function must returtn jus One document map not a list!!!
	public DocumentMap getDocumentMapBySrcUrl(String srcUrl){
		List<DocumentMap> documentMaps = documentMapPersistence.findBySU(srcUrl);

		if (documentMaps.size() > 0){
			return documentMaps.get(0);
		}

		return null;
	}

	public DocumentMap getDocumentMapBySrcGroupIdSrcUrl(String srcGroupId, String srcUrl){
		List<DocumentMap> documentMaps = documentMapPersistence.findBySG_SU(srcGroupId, srcUrl);
		if (documentMaps.size() > 0){
			return documentMaps.get(0);
		}
		return null;
	}

	private void validateFileDocumentMap(String srcGroupId, String srcFileId) throws DuplicateSrcFileException {
		if (Validator.isNotNull(fetchFileDocumentMaps(srcGroupId, srcFileId))) {
			throw new DuplicateSrcFileException();
		}
	}

	private void validateFolderDocumentMap(String srcGroupId, String srcFolderId) throws DuplicateSrcFolderException {
		if (Validator.isNotNull(fetchFolderDocumentMaps(srcGroupId, srcFolderId))) {
			throw new DuplicateSrcFolderException();
		}
	}

	private Folder addFolder(
			long groupId, long parentFolderId,
			String name, String description, ServiceContext serviceContext)
			throws PortalException {

		return dlAppLocalService.addFolder(
				serviceContext.getUserId(), groupId, parentFolderId
				, name, description, serviceContext);
	}

	public Folder addOrFetchRootFolder(long groupId, String name, String description, ServiceContext serviceContext) throws PortalException {
		Folder folder;
		try {
			folder = dlAppLocalService.getFolder(groupId, 0, name);
			if (Validator.isNotNull(folder)){
				return folder;
			}
		}catch (NoSuchFolderException exc){
			System.err.println(exc.getMessage());
		}

		folder = dlAppLocalService.addFolder(serviceContext.getUserId(), groupId, 0, name, description, serviceContext);
		return folder;
	}

	public long getWebRootFolderIdByName(long groupId, String name) throws PortalException {

		System.out.println("groupId = " + groupId);
		System.out.println("name = " + name);

		Folder folder = dlAppLocalService.getFolder(groupId, 0, name);

		System.out.println("folder.getName() = " + folder.getName());
		if (Validator.isNull(folder)){
			return 0;
		}
		return folder.getFolderId();
	}

	public void deleteDocumentMaps(long organizationId){
		OrganizationMap organizationMap = organizationMapPersistence.fetchByPrimaryKey(organizationId);
		if (organizationMap != null){
			documentMapPersistence.removeBysrcGroupId(organizationMap.getSrcGroupId());
		}
	}

	private FileEntry addFileEntry(
			long groupId, long parentFolderId,
			String fileName, String description, byte[] byteArray, ServiceContext serviceContext)
			throws PortalException {

		String mimeType = MimeTypesUtil.getContentType(fileName);

		return dlAppLocalService.addFileEntry(
				serviceContext.getUserId(), groupId, parentFolderId
				, fileName, mimeType,
				fileName, description, StringPool.BLANK, byteArray,
				serviceContext);
	}

	private FileEntry addFileEntry(
			long groupId, long parentFolderId,
			String title, String mimeType, String extension,
			String fileName, String description, byte[] byteArray, ServiceContext serviceContext)
			throws PortalException {

		return dlAppLocalService.addFileEntry(
				serviceContext.getUserId(), groupId, parentFolderId
				, fileName + extension, mimeType,
				title, description, StringPool.BLANK, byteArray,
				serviceContext);
	}


	public FileEntry getFileEntry(long fileEntryId) throws PortalException {
		return dlAppLocalService.getFileEntry(fileEntryId);
	}


	private long _DEFAULT_PARENT_FOLDER_ID = DLFolderConstants.DEFAULT_PARENT_FOLDER_ID;

	private static final Log _log = LogFactoryUtil.getLog(
			DocumentMapLocalServiceImpl.class);
}