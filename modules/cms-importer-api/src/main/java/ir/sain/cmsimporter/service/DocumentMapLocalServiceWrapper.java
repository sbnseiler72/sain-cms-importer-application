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

package ir.sain.cmsimporter.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link DocumentMapLocalService}.
 *
 * @author Nader Jafari
 * @see DocumentMapLocalService
 * @generated
 */
public class DocumentMapLocalServiceWrapper
	implements DocumentMapLocalService,
			   ServiceWrapper<DocumentMapLocalService> {

	public DocumentMapLocalServiceWrapper(
		DocumentMapLocalService documentMapLocalService) {

		_documentMapLocalService = documentMapLocalService;
	}

	/**
	 * Adds the document map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect DocumentMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param documentMap the document map
	 * @return the document map that was added
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap addDocumentMap(
		ir.sain.cmsimporter.model.DocumentMap documentMap) {

		return _documentMapLocalService.addDocumentMap(documentMap);
	}

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.DocumentMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.DocumentMapLocalServiceUtil</code>.
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap addFileDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFileId, String srcName,
			String description, String srcUrl, byte[] byteArray,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.addFileDocumentMap(
			desGroupId, parentFolderId, srcGroupId, srcParentFolderId,
			srcFileId, srcName, description, srcUrl, byteArray, serviceContext);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap addFileDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFileId, String srcName,
			String title, String mimeType, String extension, String description,
			String srcUrl, byte[] byteArray, long fileEntryId,
			com.liferay.portal.kernel.service.ServiceContext serviceContext,
			com.liferay.portal.kernel.service.ServiceContext
				dlFileEntryServiceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.addFileDocumentMap(
			desGroupId, parentFolderId, srcGroupId, srcParentFolderId,
			srcFileId, srcName, title, mimeType, extension, description, srcUrl,
			byteArray, fileEntryId, serviceContext, dlFileEntryServiceContext);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap addFolderDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFolderId, String srcName,
			String description, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext,
			com.liferay.portal.kernel.service.ServiceContext
				folderServiceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.addFolderDocumentMap(
			desGroupId, parentFolderId, srcGroupId, srcParentFolderId,
			srcFolderId, srcName, description, title, serviceContext,
			folderServiceContext);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap addOrFetchFolderDocumentMap(
			long desGroupId, long parentFolderId, String srcGroupId,
			String srcParentFolderId, String srcFolderId, String srcName,
			String description, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext,
			com.liferay.portal.kernel.service.ServiceContext
				dlFolderEntryServiceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.addOrFetchFolderDocumentMap(
			desGroupId, parentFolderId, srcGroupId, srcParentFolderId,
			srcFolderId, srcName, description, title, serviceContext,
			dlFolderEntryServiceContext);
	}

	@Override
	public com.liferay.portal.kernel.repository.model.Folder
			addOrFetchRootFolder(
				long groupId, String name, String description,
				com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.addOrFetchRootFolder(
			groupId, name, description, serviceContext);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.DocumentMap>
		contentTypeDocumentMaps(String srcGroupId, int contentType) {

		return _documentMapLocalService.contentTypeDocumentMaps(
			srcGroupId, contentType);
	}

	/**
	 * Creates a new document map with the primary key. Does not add the document map to the database.
	 *
	 * @param documentMapId the primary key for the new document map
	 * @return the new document map
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap createDocumentMap(
		long documentMapId) {

		return _documentMapLocalService.createDocumentMap(documentMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the document map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect DocumentMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param documentMap the document map
	 * @return the document map that was removed
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap deleteDocumentMap(
		ir.sain.cmsimporter.model.DocumentMap documentMap) {

		return _documentMapLocalService.deleteDocumentMap(documentMap);
	}

	/**
	 * Deletes the document map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect DocumentMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map that was removed
	 * @throws PortalException if a document map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap deleteDocumentMap(
			long documentMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.deleteDocumentMap(documentMapId);
	}

	@Override
	public void deleteDocumentMaps(long organizationId) {
		_documentMapLocalService.deleteDocumentMaps(organizationId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _documentMapLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _documentMapLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _documentMapLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _documentMapLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _documentMapLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _documentMapLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap fetchDocumentMap(
		long documentMapId) {

		return _documentMapLocalService.fetchDocumentMap(documentMapId);
	}

	/**
	 * Returns the document map with the matching UUID and company.
	 *
	 * @param uuid the document map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap
		fetchDocumentMapByUuidAndCompanyId(String uuid, long companyId) {

		return _documentMapLocalService.fetchDocumentMapByUuidAndCompanyId(
			uuid, companyId);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap fetchFileDocumentMaps(
		String srcGroupId, String srcFileId) {

		return _documentMapLocalService.fetchFileDocumentMaps(
			srcGroupId, srcFileId);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap fetchFolderDocumentMaps(
		String srcGroupId, String srcFolderId) {

		return _documentMapLocalService.fetchFolderDocumentMaps(
			srcGroupId, srcFolderId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _documentMapLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the document map with the primary key.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map
	 * @throws PortalException if a document map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap getDocumentMap(
			long documentMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getDocumentMap(documentMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap
		getDocumentMapBySrcGroupIdSrcUrl(String srcGroupId, String srcUrl) {

		return _documentMapLocalService.getDocumentMapBySrcGroupIdSrcUrl(
			srcGroupId, srcUrl);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap getDocumentMapBySrcUrl(
		String srcUrl) {

		return _documentMapLocalService.getDocumentMapBySrcUrl(srcUrl);
	}

	/**
	 * Returns the document map with the matching UUID and company.
	 *
	 * @param uuid the document map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching document map
	 * @throws PortalException if a matching document map could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap
			getDocumentMapByUuidAndCompanyId(String uuid, long companyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getDocumentMapByUuidAndCompanyId(
			uuid, companyId);
	}

	/**
	 * Returns a range of all the document maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of document maps
	 */
	@Override
	public java.util.List<ir.sain.cmsimporter.model.DocumentMap>
		getDocumentMaps(int start, int end) {

		return _documentMapLocalService.getDocumentMaps(start, end);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.DocumentMap>
			getDocumentMaps(
				String srcGroupId, long desParentFolderId, int type, int start,
				int end)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getDocumentMaps(
			srcGroupId, desParentFolderId, type, start, end);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.DocumentMap>
		getDocumentMapsBySG_T_S(String srcGroupId, int type, int status) {

		return _documentMapLocalService.getDocumentMapsBySG_T_S(
			srcGroupId, type, status);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.DocumentMap>
		getDocumentMapsBySrcGroupId(String srcGroupId) {

		return _documentMapLocalService.getDocumentMapsBySrcGroupId(srcGroupId);
	}

	/**
	 * Returns the number of document maps.
	 *
	 * @return the number of document maps
	 */
	@Override
	public int getDocumentMapsCount() {
		return _documentMapLocalService.getDocumentMapsCount();
	}

	@Override
	public int getDocumentMapsCount(
			String srcGroupId, long desParentFolderId, int type)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getDocumentMapsCount(
			srcGroupId, desParentFolderId, type);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return _documentMapLocalService.getExportActionableDynamicQuery(
			portletDataContext);
	}

	@Override
	public com.liferay.portal.kernel.repository.model.FileEntry getFileEntry(
			long fileEntryId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getFileEntry(fileEntryId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _documentMapLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _documentMapLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getPersistedModel(primaryKeyObj);
	}

	@Override
	public long getWebRootFolderIdByName(long groupId, String name)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _documentMapLocalService.getWebRootFolderIdByName(groupId, name);
	}

	@Override
	public ir.sain.cmsimporter.model.DocumentMap setContentTypeDocumentMap(
		long documentMapId, int contentType) {

		return _documentMapLocalService.setContentTypeDocumentMap(
			documentMapId, contentType);
	}

	/**
	 * Updates the document map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect DocumentMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param documentMap the document map
	 * @return the document map that was updated
	 */
	@Override
	public ir.sain.cmsimporter.model.DocumentMap updateDocumentMap(
		ir.sain.cmsimporter.model.DocumentMap documentMap) {

		return _documentMapLocalService.updateDocumentMap(documentMap);
	}

	@Override
	public DocumentMapLocalService getWrappedService() {
		return _documentMapLocalService;
	}

	@Override
	public void setWrappedService(
		DocumentMapLocalService documentMapLocalService) {

		_documentMapLocalService = documentMapLocalService;
	}

	private DocumentMapLocalService _documentMapLocalService;

}