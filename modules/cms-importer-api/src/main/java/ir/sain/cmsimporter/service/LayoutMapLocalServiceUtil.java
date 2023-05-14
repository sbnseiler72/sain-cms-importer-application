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

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import ir.sain.cmsimporter.model.LayoutMap;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for LayoutMap. This utility wraps
 * <code>ir.sain.cmsimporter.service.impl.LayoutMapLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Nader Jafari
 * @see LayoutMapLocalService
 * @generated
 */
public class LayoutMapLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>ir.sain.cmsimporter.service.impl.LayoutMapLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the layout map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMap the layout map
	 * @return the layout map that was added
	 */
	public static LayoutMap addLayoutMap(LayoutMap layoutMap) {
		return getService().addLayoutMap(layoutMap);
	}

	public static LayoutMap addLayoutMap(
			String srcGroupId, long desGroupId, long srcLayoutId,
			long desLayoutId,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws PortalException {

		return getService().addLayoutMap(
			srcGroupId, desGroupId, srcLayoutId, desLayoutId, serviceContext);
	}

	/**
	 * Creates a new layout map with the primary key. Does not add the layout map to the database.
	 *
	 * @param layoutMapId the primary key for the new layout map
	 * @return the new layout map
	 */
	public static LayoutMap createLayoutMap(long layoutMapId) {
		return getService().createLayoutMap(layoutMapId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel createPersistedModel(
			Serializable primaryKeyObj)
		throws PortalException {

		return getService().createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the layout map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMap the layout map
	 * @return the layout map that was removed
	 */
	public static LayoutMap deleteLayoutMap(LayoutMap layoutMap) {
		return getService().deleteLayoutMap(layoutMap);
	}

	/**
	 * Deletes the layout map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map that was removed
	 * @throws PortalException if a layout map with the primary key could not be found
	 */
	public static LayoutMap deleteLayoutMap(long layoutMapId)
		throws PortalException {

		return getService().deleteLayoutMap(layoutMapId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel deletePersistedModel(
			PersistedModel persistedModel)
		throws PortalException {

		return getService().deletePersistedModel(persistedModel);
	}

	public static DynamicQuery dynamicQuery() {
		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery) {
		return getService().dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(DynamicQuery dynamicQuery) {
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
		DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static LayoutMap fetchLayoutMap(long layoutMapId) {
		return getService().fetchLayoutMap(layoutMapId);
	}

	public static LayoutMap fetchLayoutMap(
		String srcGroupId, long srcLayoutId) {

		return getService().fetchLayoutMap(srcGroupId, srcLayoutId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the layout map with the primary key.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map
	 * @throws PortalException if a layout map with the primary key could not be found
	 */
	public static LayoutMap getLayoutMap(long layoutMapId)
		throws PortalException {

		return getService().getLayoutMap(layoutMapId);
	}

	public static LayoutMap getLayoutMap(long desGroupId, long desLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getService().getLayoutMap(desGroupId, desLayoutId);
	}

	public static LayoutMap getLayoutMap(String srcGroupId, long srcLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getService().getLayoutMap(srcGroupId, srcLayoutId);
	}

	/**
	 * Returns a range of all the layout maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @return the range of layout maps
	 */
	public static List<LayoutMap> getLayoutMaps(int start, int end) {
		return getService().getLayoutMaps(start, end);
	}

	public static List<LayoutMap> getLayoutMaps(String srcGroupId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getService().getLayoutMaps(srcGroupId);
	}

	/**
	 * Returns the number of layout maps.
	 *
	 * @return the number of layout maps
	 */
	public static int getLayoutMapsCount() {
		return getService().getLayoutMapsCount();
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
	public static PersistedModel getPersistedModel(Serializable primaryKeyObj)
		throws PortalException {

		return getService().getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the layout map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMap the layout map
	 * @return the layout map that was updated
	 */
	public static LayoutMap updateLayoutMap(LayoutMap layoutMap) {
		return getService().updateLayoutMap(layoutMap);
	}

	public static LayoutMapLocalService getService() {
		return _service;
	}

	private static volatile LayoutMapLocalService _service;

}
