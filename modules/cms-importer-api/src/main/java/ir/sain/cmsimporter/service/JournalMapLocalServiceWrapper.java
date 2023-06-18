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
 * Provides a wrapper for {@link JournalMapLocalService}.
 *
 * @author Nader Jafari
 * @see JournalMapLocalService
 * @generated
 */
public class JournalMapLocalServiceWrapper
	implements JournalMapLocalService, ServiceWrapper<JournalMapLocalService> {

	public JournalMapLocalServiceWrapper(
		JournalMapLocalService journalMapLocalService) {

		_journalMapLocalService = journalMapLocalService;
	}

	/**
	 * Adds the journal map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect JournalMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param journalMap the journal map
	 * @return the journal map that was added
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap addJournalMap(
		ir.sain.cmsimporter.model.JournalMap journalMap) {

		return _journalMapLocalService.addJournalMap(journalMap);
	}

	@Override
	public ir.sain.cmsimporter.model.JournalMap addJournalMap(
		String srcGroupId, String srcJournalId, String type, long desGroupId,
		String rootFolderName, String folderName,
		java.util.Map<java.util.Locale, String> titleMap,
		java.util.Map<java.util.Locale, String> descriptionMap,
		String journalContent, String structureKey, long structureId,
		String templateKey, java.util.Date createDate,
		java.util.Date modifiedDate, java.util.Date displayDate,
		com.liferay.layout.page.template.model.LayoutPageTemplateEntry
			layoutPageTemplateEntry,
		boolean indexable, boolean smallImage, String smallImageURL,
		java.io.File smallImageFile,
		com.liferay.portal.kernel.service.ServiceContext
			journalFolderServiceContext,
		com.liferay.portal.kernel.service.ServiceContext
			journalArticleServiceContext,
		com.liferay.portal.kernel.service.ServiceContext
			assetDisplayServiceContext) {

		return _journalMapLocalService.addJournalMap(
			srcGroupId, srcJournalId, type, desGroupId, rootFolderName,
			folderName, titleMap, descriptionMap, journalContent, structureKey,
			structureId, templateKey, createDate, modifiedDate, displayDate,
			layoutPageTemplateEntry, indexable, smallImage, smallImageURL,
			smallImageFile, journalFolderServiceContext,
			journalArticleServiceContext, assetDisplayServiceContext);
	}

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.JournalMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.JournalMapLocalServiceUtil</code>.
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap addJournalMap(
		String srcGroupId, String srcJournalId, String type, long desGroupId,
		String srcNameDocumentMap, String titleDocumentMap,
		java.util.Map<java.util.Locale, String> titleMap,
		java.util.Map<java.util.Locale, String> descriptionMap,
		String journalContent, String structureKey, String templateKey,
		long structureId, java.util.Date createDate,
		java.util.Date modifiedDate, java.util.Date displayDate,
		String rootFolderName,
		com.liferay.portal.kernel.service.ServiceContext serviceContext,
		com.liferay.portal.kernel.service.ServiceContext
			pageTemplateServiceContext,
		com.liferay.portal.kernel.service.ServiceContext
			assetDisplayServiceContext) {

		return _journalMapLocalService.addJournalMap(
			srcGroupId, srcJournalId, type, desGroupId, srcNameDocumentMap,
			titleDocumentMap, titleMap, descriptionMap, journalContent,
			structureKey, templateKey, structureId, createDate, modifiedDate,
			displayDate, rootFolderName, serviceContext,
			pageTemplateServiceContext, assetDisplayServiceContext);
	}

	@Override
	public boolean alreadyConverted(String srcJournalId) {
		return _journalMapLocalService.alreadyConverted(srcJournalId);
	}

	/**
	 * Creates a new journal map with the primary key. Does not add the journal map to the database.
	 *
	 * @param journalMapId the primary key for the new journal map
	 * @return the new journal map
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap createJournalMap(
		long journalMapId) {

		return _journalMapLocalService.createJournalMap(journalMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _journalMapLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the journal map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect JournalMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param journalMap the journal map
	 * @return the journal map that was removed
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap deleteJournalMap(
		ir.sain.cmsimporter.model.JournalMap journalMap) {

		return _journalMapLocalService.deleteJournalMap(journalMap);
	}

	/**
	 * Deletes the journal map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect JournalMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map that was removed
	 * @throws PortalException if a journal map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap deleteJournalMap(
			long journalMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _journalMapLocalService.deleteJournalMap(journalMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.JournalMap deleteJournalMapBYSJ_S(
			String srcJournalId, int status)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _journalMapLocalService.deleteJournalMapBYSJ_S(
			srcJournalId, status);
	}

	@Override
	public void deleteJournalMaps(long organizationId, String type) {
		_journalMapLocalService.deleteJournalMaps(organizationId, type);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _journalMapLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _journalMapLocalService.dynamicQuery();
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

		return _journalMapLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.JournalMapModelImpl</code>.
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

		return _journalMapLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.JournalMapModelImpl</code>.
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

		return _journalMapLocalService.dynamicQuery(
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

		return _journalMapLocalService.dynamicQueryCount(dynamicQuery);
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

		return _journalMapLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.JournalMap fetchJournalMap(
		long journalMapId) {

		return _journalMapLocalService.fetchJournalMap(journalMapId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _journalMapLocalService.getActionableDynamicQuery();
	}

	@Override
	public ir.sain.cmsimporter.model.JournalMap getFailedJournalMap(
		String srcJournalId) {

		return _journalMapLocalService.getFailedJournalMap(srcJournalId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _journalMapLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the journal map with the primary key.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map
	 * @throws PortalException if a journal map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap getJournalMap(long journalMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _journalMapLocalService.getJournalMap(journalMapId);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.JournalMap>
		getJournalMapBYSJ_S(String srcJournalId, int status) {

		return _journalMapLocalService.getJournalMapBYSJ_S(
			srcJournalId, status);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.JournalMap>
		getJournalMapBySrcGroupId(String srcGroupId) {

		return _journalMapLocalService.getJournalMapBySrcGroupId(srcGroupId);
	}

	/**
	 * Returns a range of all the journal maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of journal maps
	 */
	@Override
	public java.util.List<ir.sain.cmsimporter.model.JournalMap> getJournalMaps(
		int start, int end) {

		return _journalMapLocalService.getJournalMaps(start, end);
	}

	/**
	 * Returns the number of journal maps.
	 *
	 * @return the number of journal maps
	 */
	@Override
	public int getJournalMapsCount() {
		return _journalMapLocalService.getJournalMapsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _journalMapLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _journalMapLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the journal map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect JournalMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param journalMap the journal map
	 * @return the journal map that was updated
	 */
	@Override
	public ir.sain.cmsimporter.model.JournalMap updateJournalMap(
		ir.sain.cmsimporter.model.JournalMap journalMap) {

		return _journalMapLocalService.updateJournalMap(journalMap);
	}

	@Override
	public JournalMapLocalService getWrappedService() {
		return _journalMapLocalService;
	}

	@Override
	public void setWrappedService(
		JournalMapLocalService journalMapLocalService) {

		_journalMapLocalService = journalMapLocalService;
	}

	private JournalMapLocalService _journalMapLocalService;

}