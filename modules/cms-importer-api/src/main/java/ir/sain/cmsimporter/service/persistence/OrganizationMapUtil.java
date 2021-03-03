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

import ir.sain.cmsimporter.model.OrganizationMap;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the organization map service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.OrganizationMapPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see OrganizationMapPersistence
 * @generated
 */
public class OrganizationMapUtil {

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
	public static void clearCache(OrganizationMap organizationMap) {
		getPersistence().clearCache(organizationMap);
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
	public static Map<Serializable, OrganizationMap> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<OrganizationMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<OrganizationMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<OrganizationMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static OrganizationMap update(OrganizationMap organizationMap) {
		return getPersistence().update(organizationMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static OrganizationMap update(
		OrganizationMap organizationMap, ServiceContext serviceContext) {

		return getPersistence().update(organizationMap, serviceContext);
	}

	/**
	 * Returns all the organization maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the organization maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByUuid(
		String uuid, int start, int end) {

		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByUuid_First(
			String uuid, OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByUuid_First(
		String uuid, OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByUuid_Last(
			String uuid, OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByUuid_Last(
		String uuid, OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where uuid = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByUuid_PrevAndNext(
			long organizationMapId, String uuid,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByUuid_PrevAndNext(
			organizationMapId, uuid, orderByComparator);
	}

	/**
	 * Removes all the organization maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of organization maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching organization maps
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByUuid_C(
		String uuid, long companyId) {

		return getPersistence().findByUuid_C(uuid, companyId);
	}

	/**
	 * Returns a range of all the organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return getPersistence().findByUuid_C(uuid, companyId, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByUuid_C_PrevAndNext(
			long organizationMapId, String uuid, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByUuid_C_PrevAndNext(
			organizationMapId, uuid, companyId, orderByComparator);
	}

	/**
	 * Removes all the organization maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public static void removeByUuid_C(String uuid, long companyId) {
		getPersistence().removeByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the number of organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching organization maps
	 */
	public static int countByUuid_C(String uuid, long companyId) {
		return getPersistence().countByUuid_C(uuid, companyId);
	}

	/**
	 * Returns all the organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId) {

		return getPersistence().findByC_SO(companyId, srcOrganizationId);
	}

	/**
	 * Returns a range of all the organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end) {

		return getPersistence().findByC_SO(
			companyId, srcOrganizationId, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByC_SO(
			companyId, srcOrganizationId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByC_SO(
			companyId, srcOrganizationId, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_SO_First(
			long companyId, String srcOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_SO_First(
			companyId, srcOrganizationId, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_SO_First(
		long companyId, String srcOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_SO_First(
			companyId, srcOrganizationId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_SO_Last(
			long companyId, String srcOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_SO_Last(
			companyId, srcOrganizationId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_SO_Last(
		long companyId, String srcOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_SO_Last(
			companyId, srcOrganizationId, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByC_SO_PrevAndNext(
			long organizationMapId, long companyId, String srcOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_SO_PrevAndNext(
			organizationMapId, companyId, srcOrganizationId, orderByComparator);
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and srcOrganizationId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 */
	public static void removeByC_SO(long companyId, String srcOrganizationId) {
		getPersistence().removeByC_SO(companyId, srcOrganizationId);
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @return the number of matching organization maps
	 */
	public static int countByC_SO(long companyId, String srcOrganizationId) {
		return getPersistence().countByC_SO(companyId, srcOrganizationId);
	}

	/**
	 * Returns all the organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId) {

		return getPersistence().findByC_SG(companyId, srcGroupId);
	}

	/**
	 * Returns a range of all the organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end) {

		return getPersistence().findByC_SG(companyId, srcGroupId, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByC_SG(
			companyId, srcGroupId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByC_SG(
			companyId, srcGroupId, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_SG_First(
			long companyId, String srcGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_SG_First(
			companyId, srcGroupId, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_SG_First(
		long companyId, String srcGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_SG_First(
			companyId, srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_SG_Last(
			long companyId, String srcGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_SG_Last(
			companyId, srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_SG_Last(
		long companyId, String srcGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_SG_Last(
			companyId, srcGroupId, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByC_SG_PrevAndNext(
			long organizationMapId, long companyId, String srcGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_SG_PrevAndNext(
			organizationMapId, companyId, srcGroupId, orderByComparator);
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and srcGroupId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 */
	public static void removeByC_SG(long companyId, String srcGroupId) {
		getPersistence().removeByC_SG(companyId, srcGroupId);
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @return the number of matching organization maps
	 */
	public static int countByC_SG(long companyId, String srcGroupId) {
		return getPersistence().countByC_SG(companyId, srcGroupId);
	}

	/**
	 * Returns all the organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId) {

		return getPersistence().findByC_DO(companyId, desOrganizationId);
	}

	/**
	 * Returns a range of all the organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end) {

		return getPersistence().findByC_DO(
			companyId, desOrganizationId, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByC_DO(
			companyId, desOrganizationId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByC_DO(
			companyId, desOrganizationId, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_DO_First(
			long companyId, long desOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_DO_First(
			companyId, desOrganizationId, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_DO_First(
		long companyId, long desOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_DO_First(
			companyId, desOrganizationId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_DO_Last(
			long companyId, long desOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_DO_Last(
			companyId, desOrganizationId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_DO_Last(
		long companyId, long desOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_DO_Last(
			companyId, desOrganizationId, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByC_DO_PrevAndNext(
			long organizationMapId, long companyId, long desOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_DO_PrevAndNext(
			organizationMapId, companyId, desOrganizationId, orderByComparator);
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and desOrganizationId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 */
	public static void removeByC_DO(long companyId, long desOrganizationId) {
		getPersistence().removeByC_DO(companyId, desOrganizationId);
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @return the number of matching organization maps
	 */
	public static int countByC_DO(long companyId, long desOrganizationId) {
		return getPersistence().countByC_DO(companyId, desOrganizationId);
	}

	/**
	 * Returns all the organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId) {

		return getPersistence().findByC_DG(companyId, desGroupId);
	}

	/**
	 * Returns a range of all the organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end) {

		return getPersistence().findByC_DG(companyId, desGroupId, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByC_DG(
			companyId, desGroupId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByC_DG(
			companyId, desGroupId, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_DG_First(
			long companyId, long desGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_DG_First(
			companyId, desGroupId, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_DG_First(
		long companyId, long desGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_DG_First(
			companyId, desGroupId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByC_DG_Last(
			long companyId, long desGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_DG_Last(
			companyId, desGroupId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByC_DG_Last(
		long companyId, long desGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByC_DG_Last(
			companyId, desGroupId, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByC_DG_PrevAndNext(
			long organizationMapId, long companyId, long desGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByC_DG_PrevAndNext(
			organizationMapId, companyId, desGroupId, orderByComparator);
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and desGroupId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 */
	public static void removeByC_DG(long companyId, long desGroupId) {
		getPersistence().removeByC_DG(companyId, desGroupId);
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @return the number of matching organization maps
	 */
	public static int countByC_DG(long companyId, long desGroupId) {
		return getPersistence().countByC_DG(companyId, desGroupId);
	}

	/**
	 * Returns all the organization maps where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @return the matching organization maps
	 */
	public static List<OrganizationMap> findByCompanyId(long companyId) {
		return getPersistence().findByCompanyId(companyId);
	}

	/**
	 * Returns a range of all the organization maps where companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of matching organization maps
	 */
	public static List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end) {

		return getPersistence().findByCompanyId(companyId, start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findByCompanyId(
			companyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps where companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param companyId the company ID
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching organization maps
	 */
	public static List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByCompanyId(
			companyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByCompanyId_First(
			long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByCompanyId_First(
			companyId, orderByComparator);
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByCompanyId_First(
		long companyId, OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByCompanyId_First(
			companyId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public static OrganizationMap findByCompanyId_Last(
			long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByCompanyId_Last(
			companyId, orderByComparator);
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public static OrganizationMap fetchByCompanyId_Last(
		long companyId, OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().fetchByCompanyId_Last(
			companyId, orderByComparator);
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap[] findByCompanyId_PrevAndNext(
			long organizationMapId, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByCompanyId_PrevAndNext(
			organizationMapId, companyId, orderByComparator);
	}

	/**
	 * Removes all the organization maps where companyId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 */
	public static void removeByCompanyId(long companyId) {
		getPersistence().removeByCompanyId(companyId);
	}

	/**
	 * Returns the number of organization maps where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @return the number of matching organization maps
	 */
	public static int countByCompanyId(long companyId) {
		return getPersistence().countByCompanyId(companyId);
	}

	/**
	 * Caches the organization map in the entity cache if it is enabled.
	 *
	 * @param organizationMap the organization map
	 */
	public static void cacheResult(OrganizationMap organizationMap) {
		getPersistence().cacheResult(organizationMap);
	}

	/**
	 * Caches the organization maps in the entity cache if it is enabled.
	 *
	 * @param organizationMaps the organization maps
	 */
	public static void cacheResult(List<OrganizationMap> organizationMaps) {
		getPersistence().cacheResult(organizationMaps);
	}

	/**
	 * Creates a new organization map with the primary key. Does not add the organization map to the database.
	 *
	 * @param organizationMapId the primary key for the new organization map
	 * @return the new organization map
	 */
	public static OrganizationMap create(long organizationMapId) {
		return getPersistence().create(organizationMapId);
	}

	/**
	 * Removes the organization map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map that was removed
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap remove(long organizationMapId)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().remove(organizationMapId);
	}

	public static OrganizationMap updateImpl(OrganizationMap organizationMap) {
		return getPersistence().updateImpl(organizationMap);
	}

	/**
	 * Returns the organization map with the primary key or throws a <code>NoSuchOrganizationMapException</code> if it could not be found.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public static OrganizationMap findByPrimaryKey(long organizationMapId)
		throws ir.sain.cmsimporter.exception.NoSuchOrganizationMapException {

		return getPersistence().findByPrimaryKey(organizationMapId);
	}

	/**
	 * Returns the organization map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map, or <code>null</code> if a organization map with the primary key could not be found
	 */
	public static OrganizationMap fetchByPrimaryKey(long organizationMapId) {
		return getPersistence().fetchByPrimaryKey(organizationMapId);
	}

	/**
	 * Returns all the organization maps.
	 *
	 * @return the organization maps
	 */
	public static List<OrganizationMap> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the organization maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @return the range of organization maps
	 */
	public static List<OrganizationMap> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the organization maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of organization maps
	 */
	public static List<OrganizationMap> findAll(
		int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the organization maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>OrganizationMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of organization maps
	 * @param end the upper bound of the range of organization maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of organization maps
	 */
	public static List<OrganizationMap> findAll(
		int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the organization maps from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of organization maps.
	 *
	 * @return the number of organization maps
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static OrganizationMapPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<OrganizationMapPersistence, OrganizationMapPersistence>
			_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(
			OrganizationMapPersistence.class);

		ServiceTracker<OrganizationMapPersistence, OrganizationMapPersistence>
			serviceTracker =
				new ServiceTracker
					<OrganizationMapPersistence, OrganizationMapPersistence>(
						bundle.getBundleContext(),
						OrganizationMapPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}