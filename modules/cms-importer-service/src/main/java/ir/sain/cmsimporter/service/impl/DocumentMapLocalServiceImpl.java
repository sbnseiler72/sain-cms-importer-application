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
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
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

import java.util.List;

import org.osgi.service.component.annotations.Component;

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

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.DocumentMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.DocumentMapLocalServiceUtil</code>.
	 */
	public DocumentMap addFileDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFileId, String srcName,
			String description, String srcUrl, byte[] byteArray,
			ServiceContext serviceContext)
		throws PortalException {

		if (Validator.isNotNull(fetchFileDocumentMaps(srcGroupId, srcFileId))) {
			System.err.println(
				"This file before converted. srcFileId = " + srcFileId);

			return null;
		}

		_validateFileDocumentMap(srcGroupId, srcFileId);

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

		try {
			fileEntry = _addFileEntry(
				desGroupId, parentFolderId, srcName, description, byteArray,
				serviceContext);

			_log.warn("Convert one file");
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		if (fileEntry != null) {
			documentMap.setDesFileEntryId(fileEntry.getFileEntryId());
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesUrl(StringPool.BLANK);
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		}
		else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		return documentMapPersistence.update(documentMap);
	}

	public DocumentMap addFileDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFileId, String srcName,
			String title, String mimeType, String extension, String description,
			String srcUrl, byte[] byteArray, long fileEntryId,
			ServiceContext serviceContext,
			ServiceContext dlFileEntryServiceContext)
		throws PortalException {

		DocumentMap documentMap = fetchFileDocumentMaps(srcGroupId, srcFileId);

		if (Validator.isNotNull(fetchFileDocumentMaps(srcGroupId, srcFileId))) {
			_log.info(
				"This file before converted With src File Id = " + srcFileId);

			return documentMap;
		}

		_validateFileDocumentMap(srcGroupId, srcFileId);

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
				fileEntry = _addFileEntry(
					desGroupId, parentFolderId, title, mimeType, extension,
					srcName, description, byteArray, dlFileEntryServiceContext);
			}
			else {
				fileEntry = getFileEntry(fileEntryId);
			}

			previewURL = DLURLHelperUtil.getDownloadURL(
				fileEntry, fileEntry.getLatestFileVersion(), null,
				StringPool.BLANK, false, false);
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		if (fileEntry != null) {
			documentMap.setDesFileEntryId(fileEntry.getFileEntryId());
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesUrl(previewURL);
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		}
		else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		return documentMapPersistence.update(documentMap);
	}

	public DocumentMap addFolderDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFolderId, String srcName,
			String description, String title, ServiceContext serviceContext,
			ServiceContext folderServiceContext)
		throws PortalException {

		_validateFolderDocumentMap(srcGroupId, srcFolderId);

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
			folder = _addOrGetFolder(
				desGroupId, parentFolderId, srcName, description,
				folderServiceContext);
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		if (folder != null) {
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesFolderId(folder.getFolderId());
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		}
		else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		return documentMapPersistence.update(documentMap);
	}

	public DocumentMap addOrFetchFolderDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFolderId, String srcName,
			String description, String title, ServiceContext serviceContext,
			ServiceContext dlFolderEntryServiceContext)
		throws PortalException {

		DocumentMap temp = fetchFolderDocumentMaps(srcGroupId, srcFolderId);

		if (temp != null) {
			System.err.println(
				"this folder before converted. desFolderId = " +
					temp.getDesFolderId());

			return temp;
		}

		_validateFolderDocumentMap(srcGroupId, srcFolderId);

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
			folder = _addOrGetFolder(
				desGroupId, parentFolderId, srcName, description,
				dlFolderEntryServiceContext);
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		if (folder != null) {
			documentMap.setDesParentFolderId(parentFolderId);
			documentMap.setDesFolderId(folder.getFolderId());
			documentMap.setStatus(DocumentMapConstants.STATUS_CONVERTED);
		}
		else {
			documentMap.setStatus(DocumentMapConstants.STATUS_FAILD_TO_CONVERT);
		}

		return documentMapPersistence.update(documentMap);
	}

	public Folder addOrFetchRootFolder(
			long groupId, String name, String description,
			ServiceContext serviceContext)
		throws PortalException {

		Folder folder;

		try {
			folder = dlAppLocalService.getFolder(groupId, 0, name);

			if (folder != null) {
				return folder;
			}
		}
		catch (NoSuchFolderException noSuchFolderException) {
			System.err.println(noSuchFolderException.getMessage());
		}

		return dlAppLocalService.addFolder(
			serviceContext.getUserId(), groupId, 0, name, description,
			serviceContext);
	}

	public List<DocumentMap> contentTypeDocumentMaps(
		String srcGroupId, int contentType) {

		return documentMapPersistence.findBySG_CT(srcGroupId, contentType);
	}

	public void deleteDocumentMaps(long organizationId) {
		OrganizationMap organizationMap =
			organizationMapPersistence.fetchByPrimaryKey(organizationId);

		if (organizationMap != null) {
			documentMapPersistence.removeBysrcGroupId(
				organizationMap.getSrcGroupId());
		}
	}

	public DocumentMap fetchFileDocumentMaps(
		String srcGroupId, String srcFileId) {

		return documentMapPersistence.fetchBySG_SF(srcGroupId, srcFileId);
	}

	/*public DocumentMap getFirstDocumentMapBySF(String srcFileId){
		return documentMapPersistence.fetchBySF_First(srcFileId, null);
	}*/

	public DocumentMap fetchFolderDocumentMaps(
		String srcGroupId, String srcFolderId) {

		return documentMapPersistence.fetchBySG_SFD(srcGroupId, srcFolderId);
	}

	public DocumentMap getDocumentMapBySrcGroupIdSrcUrl(
		String srcGroupId, String srcUrl) {

		List<DocumentMap> documentMaps = documentMapPersistence.findBySG_SU(
			srcGroupId, srcUrl);

		if (!documentMaps.isEmpty()) {
			return documentMaps.get(0);
		}

		return null;
	}

	//	Todo: This function must returtn jus One document map not a list!!!
	public DocumentMap getDocumentMapBySrcUrl(String srcUrl) {
		List<DocumentMap> documentMaps = documentMapPersistence.findBySU(
			srcUrl);

		if (!documentMaps.isEmpty()) {
			return documentMaps.get(0);
		}

		return null;
	}

	public List<DocumentMap> getDocumentMaps(
			String srcGroupId, long desParentFolderId, int type, int start,
			int end)
		throws PortalException {

		return documentMapPersistence.findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, start, end);
	}

	public List<DocumentMap> getDocumentMapsBySG_T_S(
		String srcGroupId, int type, int status) {

		return documentMapPersistence.findBySG_T_S(srcGroupId, type, status);
	}

	public List<DocumentMap> getDocumentMapsBySrcGroupId(String srcGroupId) {
		return documentMapPersistence.findBysrcGroupId(srcGroupId);
	}

	public int getDocumentMapsCount(
			String srcGroupId, long desParentFolderId, int type)
		throws PortalException {

		return documentMapPersistence.countBySG_DPF_T(
			srcGroupId, desParentFolderId, type);
	}

	public FileEntry getFileEntry(long fileEntryId) throws PortalException {
		return dlAppLocalService.getFileEntry(fileEntryId);
	}

	public long getWebRootFolderIdByName(long groupId, String name)
		throws PortalException {

		System.out.println("groupId = " + groupId);
		System.out.println("name = " + name);

		Folder folder = dlAppLocalService.getFolder(groupId, 0, name);

		System.out.println("folder.getName() = " + folder.getName());

		if (folder == null) {
			return 0;
		}

		return folder.getFolderId();
	}

	public DocumentMap setContentTypeDocumentMap(
		long documentMapId, int contentType) {

		DocumentMap documentMap = documentMapPersistence.fetchByPrimaryKey(
			documentMapId);

		if (documentMapId != 0) {
			documentMap.setContentType(contentType);

			documentMap = documentMapPersistence.update(documentMap);
		}

		return documentMap;
	}

	private FileEntry _addFileEntry(
			long groupId, long parentFolderId, String fileName,
			String description, byte[] byteArray, ServiceContext serviceContext)
		throws PortalException {

		String mimeType = MimeTypesUtil.getContentType(fileName);

		return dlAppLocalService.addFileEntry(
			serviceContext.getUserId(), groupId, parentFolderId, fileName,
			mimeType, fileName, description, StringPool.BLANK, byteArray,
			serviceContext);
	}

	private FileEntry _addFileEntry(
			long groupId, long parentFolderId, String title, String mimeType,
			String extension, String fileName, String description,
			byte[] byteArray, ServiceContext serviceContext)
		throws PortalException {

		if (!title.endsWith(extension)) {
			title += "." + extension;
		}

		_log.info(
			"Add file entry with title = " + title + " mimeType = " + mimeType +
				" extension = " + extension + " fileName = " + fileName);

		return dlAppLocalService.addFileEntry(
			serviceContext.getUserId(), groupId, parentFolderId,
			fileName + extension, mimeType, title, description,
			StringPool.BLANK, byteArray, serviceContext);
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

	private void _validateFileDocumentMap(String srcGroupId, String srcFileId)
		throws DuplicateSrcFileException {

		if (Validator.isNotNull(fetchFileDocumentMaps(srcGroupId, srcFileId))) {
			throw new DuplicateSrcFileException();
		}
	}

	private void _validateFolderDocumentMap(
			String srcGroupId, String srcFolderId)
		throws DuplicateSrcFolderException {

		if (Validator.isNotNull(
				fetchFolderDocumentMaps(srcGroupId, srcFolderId))) {

			throw new DuplicateSrcFolderException();
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(
		DocumentMapLocalServiceImpl.class);

}