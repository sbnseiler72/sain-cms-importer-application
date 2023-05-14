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
 * Provides a wrapper for {@link OrganizationMapLocalService}.
 *
 * @author Nader Jafari
 * @see OrganizationMapLocalService
 * @generated
 */
public class OrganizationMapLocalServiceWrapper
	implements OrganizationMapLocalService,
			   ServiceWrapper<OrganizationMapLocalService> {

	public OrganizationMapLocalServiceWrapper(
		OrganizationMapLocalService organizationMapLocalService) {

		_organizationMapLocalService = organizationMapLocalService;
	}

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.OrganizationMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.OrganizationMapLocalServiceUtil</code>.
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap addOrganizationMap(
			long companyId, String srcOrganizationId, String srcGroupId,
			String srcDomain, String srcURL, String srcLanguageId,
			long desOrganizationId, long desGroupId, String desLanguageId,
			String desDomain, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.addOrganizationMap(
			companyId, srcOrganizationId, srcGroupId, srcDomain, srcURL,
			srcLanguageId, desOrganizationId, desGroupId, desLanguageId,
			desDomain, title, serviceContext);
	}

	/**
	 * Adds the organization map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OrganizationMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param organizationMap the organization map
	 * @return the organization map that was added
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap addOrganizationMap(
		ir.sain.cmsimporter.model.OrganizationMap organizationMap) {

		return _organizationMapLocalService.addOrganizationMap(organizationMap);
	}

	/**
	 * Creates a new organization map with the primary key. Does not add the organization map to the database.
	 *
	 * @param organizationMapId the primary key for the new organization map
	 * @return the new organization map
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap createOrganizationMap(
		long organizationMapId) {

		return _organizationMapLocalService.createOrganizationMap(
			organizationMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the organization map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OrganizationMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map that was removed
	 * @throws PortalException if a organization map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap deleteOrganizationMap(
			long organizationMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.deleteOrganizationMap(
			organizationMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.OrganizationMap deleteOrganizationMap(
			long organizationMapId,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return _organizationMapLocalService.deleteOrganizationMap(
			organizationMapId, serviceContext);
	}

	/**
	 * Deletes the organization map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OrganizationMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param organizationMap the organization map
	 * @return the organization map that was removed
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap deleteOrganizationMap(
		ir.sain.cmsimporter.model.OrganizationMap organizationMap) {

		return _organizationMapLocalService.deleteOrganizationMap(
			organizationMap);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.deletePersistedModel(
			persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _organizationMapLocalService.dynamicQuery();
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

		return _organizationMapLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.OrganizationMapModelImpl</code>.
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

		return _organizationMapLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.OrganizationMapModelImpl</code>.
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

		return _organizationMapLocalService.dynamicQuery(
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

		return _organizationMapLocalService.dynamicQueryCount(dynamicQuery);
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

		return _organizationMapLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.OrganizationMap fetchOrganizationMap(
		long organizationMapId) {

		return _organizationMapLocalService.fetchOrganizationMap(
			organizationMapId);
	}

	/**
	 * Returns the organization map with the matching UUID and company.
	 *
	 * @param uuid the organization map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap
		fetchOrganizationMapByUuidAndCompanyId(String uuid, long companyId) {

		return _organizationMapLocalService.
			fetchOrganizationMapByUuidAndCompanyId(uuid, companyId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _organizationMapLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return _organizationMapLocalService.getExportActionableDynamicQuery(
			portletDataContext);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _organizationMapLocalService.
			getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the organization map with the primary key.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map
	 * @throws PortalException if a organization map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap getOrganizationMap(
			long organizationMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.getOrganizationMap(
			organizationMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.OrganizationMap getOrganizationMap(
			long companyId, String srcOrganizationId)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return _organizationMapLocalService.getOrganizationMap(
			companyId, srcOrganizationId);
	}

	@Override
	public ir.sain.cmsimporter.model.OrganizationMap
		getOrganizationMapBySrcGroupId(long companyId, String srcGroupId) {

		return _organizationMapLocalService.getOrganizationMapBySrcGroupId(
			companyId, srcGroupId);
	}

	/**
	 * Returns the organization map with the matching UUID and company.
	 *
	 * @param uuid the organization map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching organization map
	 * @throws PortalException if a matching organization map could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap
			getOrganizationMapByUuidAndCompanyId(String uuid, long companyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.
			getOrganizationMapByUuidAndCompanyId(uuid, companyId);
	}

	/**
	 * Returns a range of all the organization maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of organization maps
	 */
	@Override
	public java.util.List<ir.sain.cmsimporter.model.OrganizationMap>
		getOrganizationMaps(int start, int end) {

		return _organizationMapLocalService.getOrganizationMaps(start, end);
	}

	/**
	 * Returns the number of organization maps.
	 *
	 * @return the number of organization maps
	 */
	@Override
	public int getOrganizationMapsCount() {
		return _organizationMapLocalService.getOrganizationMapsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _organizationMapLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _organizationMapLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the organization map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect OrganizationMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param organizationMap the organization map
	 * @return the organization map that was updated
	 */
	@Override
	public ir.sain.cmsimporter.model.OrganizationMap updateOrganizationMap(
		ir.sain.cmsimporter.model.OrganizationMap organizationMap) {

		return _organizationMapLocalService.updateOrganizationMap(
			organizationMap);
	}

	@Override
	public OrganizationMapLocalService getWrappedService() {
		return _organizationMapLocalService;
	}

	@Override
	public void setWrappedService(
		OrganizationMapLocalService organizationMapLocalService) {

		_organizationMapLocalService = organizationMapLocalService;
	}

	private OrganizationMapLocalService _organizationMapLocalService;

}
