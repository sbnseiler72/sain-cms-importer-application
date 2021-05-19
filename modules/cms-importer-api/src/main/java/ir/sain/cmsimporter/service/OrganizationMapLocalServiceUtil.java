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

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * Provides the local service utility for OrganizationMap. This utility wraps
 * <code>ir.sain.cmsimporter.service.impl.OrganizationMapLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Nader Jafari
 * @see OrganizationMapLocalService
 * @generated
 */
public class OrganizationMapLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>ir.sain.cmsimporter.service.impl.OrganizationMapLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static ir.sain.cmsimporter.model.OrganizationMap addOrganizationMap(
			long companyId, String srcOrganizationId, String srcGroupId,
			String srcDomain, String srcURL, String srcLanguageId,
			long desOrganizationId, long desGroupId, String desLanguageId,
			String desDomain, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException,
			   com.liferay.portal.kernel.exception.SystemException {

		return getService().addOrganizationMap(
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
	public static ir.sain.cmsimporter.model.OrganizationMap addOrganizationMap(
		ir.sain.cmsimporter.model.OrganizationMap organizationMap) {

		return getService().addOrganizationMap(organizationMap);
	}

	/**
	 * Creates a new organization map with the primary key. Does not add the organization map to the database.
	 *
	 * @param organizationMapId the primary key for the new organization map
	 * @return the new organization map
	 */
	public static ir.sain.cmsimporter.model.OrganizationMap
		createOrganizationMap(long organizationMapId) {

		return getService().createOrganizationMap(organizationMapId);
	}

	/**
	 * @throws PortalException
	 */
	public static com.liferay.portal.kernel.model.PersistedModel
			createPersistedModel(java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().createPersistedModel(primaryKeyObj);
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
	public static ir.sain.cmsimporter.model.OrganizationMap
			deleteOrganizationMap(long organizationMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().deleteOrganizationMap(organizationMapId);
	}

	public static ir.sain.cmsimporter.model.OrganizationMap
			deleteOrganizationMap(
				long organizationMapId,
				com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getService().deleteOrganizationMap(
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
	public static ir.sain.cmsimporter.model.OrganizationMap
		deleteOrganizationMap(
			ir.sain.cmsimporter.model.OrganizationMap organizationMap) {

		return getService().deleteOrganizationMap(organizationMap);
	}

	/**
	 * @throws PortalException
	 */
	public static com.liferay.portal.kernel.model.PersistedModel
			deletePersistedModel(
				com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().deletePersistedModel(persistedModel);
	}

	public static com.liferay.portal.kernel.dao.orm.DynamicQuery
		dynamicQuery() {

		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return getService().dynamicQuery(dynamicQuery);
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
	public static <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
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
	public static <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return getService().dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static ir.sain.cmsimporter.model.OrganizationMap
		fetchOrganizationMap(long organizationMapId) {

		return getService().fetchOrganizationMap(organizationMapId);
	}

	/**
	 * Returns the organization map with the matching UUID and company.
	 *
	 * @param uuid the organization map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static ir.sain.cmsimporter.model.OrganizationMap
		fetchOrganizationMapByUuidAndCompanyId(String uuid, long companyId) {

		return getService().fetchOrganizationMapByUuidAndCompanyId(
			uuid, companyId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	public static com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return getService().getExportActionableDynamicQuery(portletDataContext);
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the organization map with the primary key.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map
	 * @throws PortalException if a organization map with the primary key could not be found
	 */
	public static ir.sain.cmsimporter.model.OrganizationMap getOrganizationMap(
			long organizationMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().getOrganizationMap(organizationMapId);
	}

	public static ir.sain.cmsimporter.model.OrganizationMap getOrganizationMap(
			long companyId, String srcOrganizationId)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getService().getOrganizationMap(companyId, srcOrganizationId);
	}

	/**
	 * Returns the organization map with the matching UUID and company.
	 *
	 * @param uuid the organization map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching organization map
	 * @throws PortalException if a matching organization map could not be found
	 */
	public static ir.sain.cmsimporter.model.OrganizationMap
			getOrganizationMapByUuidAndCompanyId(String uuid, long companyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().getOrganizationMapByUuidAndCompanyId(
			uuid, companyId);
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
	public static java.util.List<ir.sain.cmsimporter.model.OrganizationMap>
		getOrganizationMaps(int start, int end) {

		return getService().getOrganizationMaps(start, end);
	}

	/**
	 * Returns the number of organization maps.
	 *
	 * @return the number of organization maps
	 */
	public static int getOrganizationMapsCount() {
		return getService().getOrganizationMapsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	public static com.liferay.portal.kernel.model.PersistedModel
			getPersistedModel(java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().getPersistedModel(primaryKeyObj);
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
	public static ir.sain.cmsimporter.model.OrganizationMap
		updateOrganizationMap(
			ir.sain.cmsimporter.model.OrganizationMap organizationMap) {

		return getService().updateOrganizationMap(organizationMap);
	}

	public static OrganizationMapLocalService getService() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<OrganizationMapLocalService, OrganizationMapLocalService>
			_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(
			OrganizationMapLocalService.class);

		ServiceTracker<OrganizationMapLocalService, OrganizationMapLocalService>
			serviceTracker =
				new ServiceTracker
					<OrganizationMapLocalService, OrganizationMapLocalService>(
						bundle.getBundleContext(),
						OrganizationMapLocalService.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}