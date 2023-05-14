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

package ir.sain.cmsimporter.service.persistence;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import ir.sain.cmsimporter.model.LayoutMap;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the layout map service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.LayoutMapPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see LayoutMapPersistence
 * @generated
 */
public class LayoutMapUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(LayoutMap layoutMap) {
		getPersistence().clearCache(layoutMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, LayoutMap> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<LayoutMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<LayoutMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<LayoutMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<LayoutMap> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static LayoutMap update(LayoutMap layoutMap) {
		return getPersistence().update(layoutMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static LayoutMap update(
		LayoutMap layoutMap, ServiceContext serviceContext) {

		return getPersistence().update(layoutMap, serviceContext);
	}

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public static LayoutMap findBySG_SL(String srcGroupId, long srcLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().findBySG_SL(srcGroupId, srcLayoutId);
	}

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public static LayoutMap fetchBySG_SL(String srcGroupId, long srcLayoutId) {
		return getPersistence().fetchBySG_SL(srcGroupId, srcLayoutId);
	}

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public static LayoutMap fetchBySG_SL(
		String srcGroupId, long srcLayoutId, boolean useFinderCache) {

		return getPersistence().fetchBySG_SL(
			srcGroupId, srcLayoutId, useFinderCache);
	}

	/**
	 * Removes the layout map where srcGroupId = &#63; and srcLayoutId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the layout map that was removed
	 */
	public static LayoutMap removeBySG_SL(String srcGroupId, long srcLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().removeBySG_SL(srcGroupId, srcLayoutId);
	}

	/**
	 * Returns the number of layout maps where srcGroupId = &#63; and srcLayoutId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the number of matching layout maps
	 */
	public static int countBySG_SL(String srcGroupId, long srcLayoutId) {
		return getPersistence().countBySG_SL(srcGroupId, srcLayoutId);
	}

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public static LayoutMap findByDG_DL(long desGroupId, long desLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().findByDG_DL(desGroupId, desLayoutId);
	}

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public static LayoutMap fetchByDG_DL(long desGroupId, long desLayoutId) {
		return getPersistence().fetchByDG_DL(desGroupId, desLayoutId);
	}

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public static LayoutMap fetchByDG_DL(
		long desGroupId, long desLayoutId, boolean useFinderCache) {

		return getPersistence().fetchByDG_DL(
			desGroupId, desLayoutId, useFinderCache);
	}

	/**
	 * Removes the layout map where desGroupId = &#63; and desLayoutId = &#63; from the database.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the layout map that was removed
	 */
	public static LayoutMap removeByDG_DL(long desGroupId, long desLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().removeByDG_DL(desGroupId, desLayoutId);
	}

	/**
	 * Returns the number of layout maps where desGroupId = &#63; and desLayoutId = &#63;.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the number of matching layout maps
	 */
	public static int countByDG_DL(long desGroupId, long desLayoutId) {
		return getPersistence().countByDG_DL(desGroupId, desLayoutId);
	}

	/**
	 * Returns all the layout maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching layout maps
	 */
	public static List<LayoutMap> findBySRCGroupId(String srcGroupId) {
		return getPersistence().findBySRCGroupId(srcGroupId);
	}

	/**
	 * Returns a range of all the layout maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @return the range of matching layout maps
	 */
	public static List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end) {

		return getPersistence().findBySRCGroupId(srcGroupId, start, end);
	}

	/**
	 * Returns an ordered range of all the layout maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching layout maps
	 */
	public static List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<LayoutMap> orderByComparator) {

		return getPersistence().findBySRCGroupId(
			srcGroupId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the layout maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching layout maps
	 */
	public static List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<LayoutMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySRCGroupId(
			srcGroupId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public static LayoutMap findBySRCGroupId_First(
			String srcGroupId, OrderByComparator<LayoutMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().findBySRCGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the first layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public static LayoutMap fetchBySRCGroupId_First(
		String srcGroupId, OrderByComparator<LayoutMap> orderByComparator) {

		return getPersistence().fetchBySRCGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public static LayoutMap findBySRCGroupId_Last(
			String srcGroupId, OrderByComparator<LayoutMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().findBySRCGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public static LayoutMap fetchBySRCGroupId_Last(
		String srcGroupId, OrderByComparator<LayoutMap> orderByComparator) {

		return getPersistence().fetchBySRCGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the layout maps before and after the current layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param layoutMapId the primary key of the current layout map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	public static LayoutMap[] findBySRCGroupId_PrevAndNext(
			long layoutMapId, String srcGroupId,
			OrderByComparator<LayoutMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().findBySRCGroupId_PrevAndNext(
			layoutMapId, srcGroupId, orderByComparator);
	}

	/**
	 * Removes all the layout maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public static void removeBySRCGroupId(String srcGroupId) {
		getPersistence().removeBySRCGroupId(srcGroupId);
	}

	/**
	 * Returns the number of layout maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching layout maps
	 */
	public static int countBySRCGroupId(String srcGroupId) {
		return getPersistence().countBySRCGroupId(srcGroupId);
	}

	/**
	 * Caches the layout map in the entity cache if it is enabled.
	 *
	 * @param layoutMap the layout map
	 */
	public static void cacheResult(LayoutMap layoutMap) {
		getPersistence().cacheResult(layoutMap);
	}

	/**
	 * Caches the layout maps in the entity cache if it is enabled.
	 *
	 * @param layoutMaps the layout maps
	 */
	public static void cacheResult(List<LayoutMap> layoutMaps) {
		getPersistence().cacheResult(layoutMaps);
	}

	/**
	 * Creates a new layout map with the primary key. Does not add the layout map to the database.
	 *
	 * @param layoutMapId the primary key for the new layout map
	 * @return the new layout map
	 */
	public static LayoutMap create(long layoutMapId) {
		return getPersistence().create(layoutMapId);
	}

	/**
	 * Removes the layout map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map that was removed
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	public static LayoutMap remove(long layoutMapId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().remove(layoutMapId);
	}

	public static LayoutMap updateImpl(LayoutMap layoutMap) {
		return getPersistence().updateImpl(layoutMap);
	}

	/**
	 * Returns the layout map with the primary key or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	public static LayoutMap findByPrimaryKey(long layoutMapId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return getPersistence().findByPrimaryKey(layoutMapId);
	}

	/**
	 * Returns the layout map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map, or <code>null</code> if a layout map with the primary key could not be found
	 */
	public static LayoutMap fetchByPrimaryKey(long layoutMapId) {
		return getPersistence().fetchByPrimaryKey(layoutMapId);
	}

	/**
	 * Returns all the layout maps.
	 *
	 * @return the layout maps
	 */
	public static List<LayoutMap> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the layout maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @return the range of layout maps
	 */
	public static List<LayoutMap> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the layout maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of layout maps
	 */
	public static List<LayoutMap> findAll(
		int start, int end, OrderByComparator<LayoutMap> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the layout maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of layout maps
	 */
	public static List<LayoutMap> findAll(
		int start, int end, OrderByComparator<LayoutMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the layout maps from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of layout maps.
	 *
	 * @return the number of layout maps
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static LayoutMapPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker<LayoutMapPersistence, LayoutMapPersistence>
		_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(LayoutMapPersistence.class);

		ServiceTracker<LayoutMapPersistence, LayoutMapPersistence>
			serviceTracker =
				new ServiceTracker<LayoutMapPersistence, LayoutMapPersistence>(
					bundle.getBundleContext(), LayoutMapPersistence.class,
					null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}
