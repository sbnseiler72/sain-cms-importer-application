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

import ir.sain.cmsimporter.model.StructureMap;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the structure map service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.StructureMapPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see StructureMapPersistence
 * @generated
 */
public class StructureMapUtil {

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
	public static void clearCache(StructureMap structureMap) {
		getPersistence().clearCache(structureMap);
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
	public static Map<Serializable, StructureMap> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<StructureMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<StructureMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<StructureMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static StructureMap update(StructureMap structureMap) {
		return getPersistence().update(structureMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static StructureMap update(
		StructureMap structureMap, ServiceContext serviceContext) {

		return getPersistence().update(structureMap, serviceContext);
	}

	/**
	 * Returns all the structure maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching structure maps
	 */
	public static List<StructureMap> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the structure maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @return the range of matching structure maps
	 */
	public static List<StructureMap> findByUuid(
		String uuid, int start, int end) {

		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the structure maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching structure maps
	 */
	public static List<StructureMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the structure maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching structure maps
	 */
	public static List<StructureMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<StructureMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public static StructureMap findByUuid_First(
			String uuid, OrderByComparator<StructureMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchByUuid_First(
		String uuid, OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public static StructureMap findByUuid_Last(
			String uuid, OrderByComparator<StructureMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchByUuid_Last(
		String uuid, OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().fetchByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the structure maps before and after the current structure map in the ordered set where uuid = &#63;.
	 *
	 * @param structureMapId the primary key of the current structure map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public static StructureMap[] findByUuid_PrevAndNext(
			long structureMapId, String uuid,
			OrderByComparator<StructureMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByUuid_PrevAndNext(
			structureMapId, uuid, orderByComparator);
	}

	/**
	 * Removes all the structure maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of structure maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching structure maps
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching structure maps
	 */
	public static List<StructureMap> findByUuid_C(String uuid, long companyId) {
		return getPersistence().findByUuid_C(uuid, companyId);
	}

	/**
	 * Returns a range of all the structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @return the range of matching structure maps
	 */
	public static List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return getPersistence().findByUuid_C(uuid, companyId, start, end);
	}

	/**
	 * Returns an ordered range of all the structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching structure maps
	 */
	public static List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching structure maps
	 */
	public static List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<StructureMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public static StructureMap findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<StructureMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().fetchByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public static StructureMap findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<StructureMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the structure maps before and after the current structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param structureMapId the primary key of the current structure map
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public static StructureMap[] findByUuid_C_PrevAndNext(
			long structureMapId, String uuid, long companyId,
			OrderByComparator<StructureMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByUuid_C_PrevAndNext(
			structureMapId, uuid, companyId, orderByComparator);
	}

	/**
	 * Removes all the structure maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public static void removeByUuid_C(String uuid, long companyId) {
		getPersistence().removeByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the number of structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching structure maps
	 */
	public static int countByUuid_C(String uuid, long companyId) {
		return getPersistence().countByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the structure map where srcStructureId = &#63; and srcGroupId = &#63; or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public static StructureMap findBySG_SS(
			String srcStructureId, String srcGroupId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findBySG_SS(srcStructureId, srcGroupId);
	}

	/**
	 * Returns the structure map where srcStructureId = &#63; and srcGroupId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchBySG_SS(
		String srcStructureId, String srcGroupId) {

		return getPersistence().fetchBySG_SS(srcStructureId, srcGroupId);
	}

	/**
	 * Returns the structure map where srcStructureId = &#63; and srcGroupId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchBySG_SS(
		String srcStructureId, String srcGroupId, boolean useFinderCache) {

		return getPersistence().fetchBySG_SS(
			srcStructureId, srcGroupId, useFinderCache);
	}

	/**
	 * Removes the structure map where srcStructureId = &#63; and srcGroupId = &#63; from the database.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the structure map that was removed
	 */
	public static StructureMap removeBySG_SS(
			String srcStructureId, String srcGroupId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().removeBySG_SS(srcStructureId, srcGroupId);
	}

	/**
	 * Returns the number of structure maps where srcStructureId = &#63; and srcGroupId = &#63;.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the number of matching structure maps
	 */
	public static int countBySG_SS(String srcStructureId, String srcGroupId) {
		return getPersistence().countBySG_SS(srcStructureId, srcGroupId);
	}

	/**
	 * Returns the structure map where desStructureId = &#63; and desGroupId = &#63; or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public static StructureMap findByDG_DS(long desStructureId, long desGroupId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByDG_DS(desStructureId, desGroupId);
	}

	/**
	 * Returns the structure map where desStructureId = &#63; and desGroupId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchByDG_DS(
		long desStructureId, long desGroupId) {

		return getPersistence().fetchByDG_DS(desStructureId, desGroupId);
	}

	/**
	 * Returns the structure map where desStructureId = &#63; and desGroupId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchByDG_DS(
		long desStructureId, long desGroupId, boolean useFinderCache) {

		return getPersistence().fetchByDG_DS(
			desStructureId, desGroupId, useFinderCache);
	}

	/**
	 * Removes the structure map where desStructureId = &#63; and desGroupId = &#63; from the database.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the structure map that was removed
	 */
	public static StructureMap removeByDG_DS(
			long desStructureId, long desGroupId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().removeByDG_DS(desStructureId, desGroupId);
	}

	/**
	 * Returns the number of structure maps where desStructureId = &#63; and desGroupId = &#63;.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the number of matching structure maps
	 */
	public static int countByDG_DS(long desStructureId, long desGroupId) {
		return getPersistence().countByDG_DS(desStructureId, desGroupId);
	}

	/**
	 * Caches the structure map in the entity cache if it is enabled.
	 *
	 * @param structureMap the structure map
	 */
	public static void cacheResult(StructureMap structureMap) {
		getPersistence().cacheResult(structureMap);
	}

	/**
	 * Caches the structure maps in the entity cache if it is enabled.
	 *
	 * @param structureMaps the structure maps
	 */
	public static void cacheResult(List<StructureMap> structureMaps) {
		getPersistence().cacheResult(structureMaps);
	}

	/**
	 * Creates a new structure map with the primary key. Does not add the structure map to the database.
	 *
	 * @param structureMapId the primary key for the new structure map
	 * @return the new structure map
	 */
	public static StructureMap create(long structureMapId) {
		return getPersistence().create(structureMapId);
	}

	/**
	 * Removes the structure map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map that was removed
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public static StructureMap remove(long structureMapId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().remove(structureMapId);
	}

	public static StructureMap updateImpl(StructureMap structureMap) {
		return getPersistence().updateImpl(structureMap);
	}

	/**
	 * Returns the structure map with the primary key or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public static StructureMap findByPrimaryKey(long structureMapId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getPersistence().findByPrimaryKey(structureMapId);
	}

	/**
	 * Returns the structure map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map, or <code>null</code> if a structure map with the primary key could not be found
	 */
	public static StructureMap fetchByPrimaryKey(long structureMapId) {
		return getPersistence().fetchByPrimaryKey(structureMapId);
	}

	/**
	 * Returns all the structure maps.
	 *
	 * @return the structure maps
	 */
	public static List<StructureMap> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the structure maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @return the range of structure maps
	 */
	public static List<StructureMap> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the structure maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of structure maps
	 */
	public static List<StructureMap> findAll(
		int start, int end, OrderByComparator<StructureMap> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the structure maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of structure maps
	 */
	public static List<StructureMap> findAll(
		int start, int end, OrderByComparator<StructureMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the structure maps from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of structure maps.
	 *
	 * @return the number of structure maps
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static StructureMapPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<StructureMapPersistence, StructureMapPersistence> _serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(StructureMapPersistence.class);

		ServiceTracker<StructureMapPersistence, StructureMapPersistence>
			serviceTracker =
				new ServiceTracker
					<StructureMapPersistence, StructureMapPersistence>(
						bundle.getBundleContext(),
						StructureMapPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}