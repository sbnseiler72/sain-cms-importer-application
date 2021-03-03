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

import ir.sain.cmsimporter.model.JournalMap;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the journal map service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.JournalMapPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see JournalMapPersistence
 * @generated
 */
public class JournalMapUtil {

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
	public static void clearCache(JournalMap journalMap) {
		getPersistence().clearCache(journalMap);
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
	public static Map<Serializable, JournalMap> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<JournalMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<JournalMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<JournalMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static JournalMap update(JournalMap journalMap) {
		return getPersistence().update(journalMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static JournalMap update(
		JournalMap journalMap, ServiceContext serviceContext) {

		return getPersistence().update(journalMap, serviceContext);
	}

	/**
	 * Returns all the journal maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the journal maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findByUuid(String uuid, int start, int end) {
		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findByUuid_First(
			String uuid, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchByUuid_First(
		String uuid, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findByUuid_Last(
			String uuid, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchByUuid_Last(
		String uuid, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where uuid = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findByUuid_PrevAndNext(
			long journalMapId, String uuid,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findByUuid_PrevAndNext(
			journalMapId, uuid, orderByComparator);
	}

	/**
	 * Removes all the journal maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of journal maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching journal maps
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the journal maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBysrcGroupId(String srcGroupId) {
		return getPersistence().findBysrcGroupId(srcGroupId);
	}

	/**
	 * Returns a range of all the journal maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end) {

		return getPersistence().findBysrcGroupId(srcGroupId, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBysrcGroupId(
			srcGroupId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBysrcGroupId(
			srcGroupId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBysrcGroupId_First(
			String srcGroupId, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBysrcGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBysrcGroupId_First(
		String srcGroupId, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBysrcGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBysrcGroupId_Last(
			String srcGroupId, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBysrcGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBysrcGroupId_Last(
		String srcGroupId, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBysrcGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBysrcGroupId_PrevAndNext(
			long journalMapId, String srcGroupId,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBysrcGroupId_PrevAndNext(
			journalMapId, srcGroupId, orderByComparator);
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public static void removeBysrcGroupId(String srcGroupId) {
		getPersistence().removeBysrcGroupId(srcGroupId);
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching journal maps
	 */
	public static int countBysrcGroupId(String srcGroupId) {
		return getPersistence().countBysrcGroupId(srcGroupId);
	}

	/**
	 * Returns all the journal maps where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBydesJournalId(long desJournalId) {
		return getPersistence().findBydesJournalId(desJournalId);
	}

	/**
	 * Returns a range of all the journal maps where desJournalId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param desJournalId the des journal ID
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end) {

		return getPersistence().findBydesJournalId(desJournalId, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where desJournalId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param desJournalId the des journal ID
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBydesJournalId(
			desJournalId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where desJournalId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param desJournalId the des journal ID
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBydesJournalId(
			desJournalId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBydesJournalId_First(
			long desJournalId, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBydesJournalId_First(
			desJournalId, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBydesJournalId_First(
		long desJournalId, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBydesJournalId_First(
			desJournalId, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBydesJournalId_Last(
			long desJournalId, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBydesJournalId_Last(
			desJournalId, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBydesJournalId_Last(
		long desJournalId, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBydesJournalId_Last(
			desJournalId, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBydesJournalId_PrevAndNext(
			long journalMapId, long desJournalId,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBydesJournalId_PrevAndNext(
			journalMapId, desJournalId, orderByComparator);
	}

	/**
	 * Removes all the journal maps where desJournalId = &#63; from the database.
	 *
	 * @param desJournalId the des journal ID
	 */
	public static void removeBydesJournalId(long desJournalId) {
		getPersistence().removeBydesJournalId(desJournalId);
	}

	/**
	 * Returns the number of journal maps where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @return the number of matching journal maps
	 */
	public static int countBydesJournalId(long desJournalId) {
		return getPersistence().countBydesJournalId(desJournalId);
	}

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type) {

		return getPersistence().findBySG_S_T(srcGroupId, status, type);
	}

	/**
	 * Returns a range of all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end) {

		return getPersistence().findBySG_S_T(
			srcGroupId, status, type, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBySG_S_T(
			srcGroupId, status, type, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_S_T(
			srcGroupId, status, type, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySG_S_T_First(
			String srcGroupId, int status, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_S_T_First(
			srcGroupId, status, type, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySG_S_T_First(
		String srcGroupId, int status, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySG_S_T_First(
			srcGroupId, status, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySG_S_T_Last(
			String srcGroupId, int status, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_S_T_Last(
			srcGroupId, status, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySG_S_T_Last(
		String srcGroupId, int status, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySG_S_T_Last(
			srcGroupId, status, type, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBySG_S_T_PrevAndNext(
			long journalMapId, String srcGroupId, int status, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_S_T_PrevAndNext(
			journalMapId, srcGroupId, status, type, orderByComparator);
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 */
	public static void removeBySG_S_T(
		String srcGroupId, int status, String type) {

		getPersistence().removeBySG_S_T(srcGroupId, status, type);
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public static int countBySG_S_T(
		String srcGroupId, int status, String type) {

		return getPersistence().countBySG_S_T(srcGroupId, status, type);
	}

	/**
	 * Returns all the journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBySJ_T(
		String srcJournalId, String type) {

		return getPersistence().findBySJ_T(srcJournalId, type);
	}

	/**
	 * Returns a range of all the journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end) {

		return getPersistence().findBySJ_T(srcJournalId, type, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBySJ_T(
			srcJournalId, type, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySJ_T(
			srcJournalId, type, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySJ_T_First(
			String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySJ_T_First(
			srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySJ_T_First(
		String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySJ_T_First(
			srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySJ_T_Last(
			String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySJ_T_Last(
			srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySJ_T_Last(
		String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySJ_T_Last(
			srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBySJ_T_PrevAndNext(
			long journalMapId, String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySJ_T_PrevAndNext(
			journalMapId, srcJournalId, type, orderByComparator);
	}

	/**
	 * Removes all the journal maps where srcJournalId = &#63; and type = &#63; from the database.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 */
	public static void removeBySJ_T(String srcJournalId, String type) {
		getPersistence().removeBySJ_T(srcJournalId, type);
	}

	/**
	 * Returns the number of journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public static int countBySJ_T(String srcJournalId, String type) {
		return getPersistence().countBySJ_T(srcJournalId, type);
	}

	/**
	 * Returns all the journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBySJ_S(String srcJournalId, int status) {
		return getPersistence().findBySJ_S(srcJournalId, status);
	}

	/**
	 * Returns a range of all the journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end) {

		return getPersistence().findBySJ_S(srcJournalId, status, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBySJ_S(
			srcJournalId, status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySJ_S(
			srcJournalId, status, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySJ_S_First(
			String srcJournalId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySJ_S_First(
			srcJournalId, status, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySJ_S_First(
		String srcJournalId, int status,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySJ_S_First(
			srcJournalId, status, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySJ_S_Last(
			String srcJournalId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySJ_S_Last(
			srcJournalId, status, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySJ_S_Last(
		String srcJournalId, int status,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySJ_S_Last(
			srcJournalId, status, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBySJ_S_PrevAndNext(
			long journalMapId, String srcJournalId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySJ_S_PrevAndNext(
			journalMapId, srcJournalId, status, orderByComparator);
	}

	/**
	 * Removes all the journal maps where srcJournalId = &#63; and status = &#63; from the database.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 */
	public static void removeBySJ_S(String srcJournalId, int status) {
		getPersistence().removeBySJ_S(srcJournalId, status);
	}

	/**
	 * Returns the number of journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @return the number of matching journal maps
	 */
	public static int countBySJ_S(String srcJournalId, int status) {
		return getPersistence().countBySJ_S(srcJournalId, status);
	}

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type) {

		return getPersistence().findBySG_SJ_T(srcGroupId, srcJournalId, type);
	}

	/**
	 * Returns a range of all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start,
		int end) {

		return getPersistence().findBySG_SJ_T(
			srcGroupId, srcJournalId, type, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBySG_SJ_T(
			srcGroupId, srcJournalId, type, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_SJ_T(
			srcGroupId, srcJournalId, type, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySG_SJ_T_First(
			String srcGroupId, String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_SJ_T_First(
			srcGroupId, srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySG_SJ_T_First(
		String srcGroupId, String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySG_SJ_T_First(
			srcGroupId, srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySG_SJ_T_Last(
			String srcGroupId, String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_SJ_T_Last(
			srcGroupId, srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySG_SJ_T_Last(
		String srcGroupId, String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySG_SJ_T_Last(
			srcGroupId, srcJournalId, type, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBySG_SJ_T_PrevAndNext(
			long journalMapId, String srcGroupId, String srcJournalId,
			String type, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_SJ_T_PrevAndNext(
			journalMapId, srcGroupId, srcJournalId, type, orderByComparator);
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 */
	public static void removeBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type) {

		getPersistence().removeBySG_SJ_T(srcGroupId, srcJournalId, type);
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public static int countBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type) {

		return getPersistence().countBySG_SJ_T(srcGroupId, srcJournalId, type);
	}

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBySG_T(String srcGroupId, String type) {
		return getPersistence().findBySG_T(srcGroupId, type);
	}

	/**
	 * Returns a range of all the journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end) {

		return getPersistence().findBySG_T(srcGroupId, type, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBySG_T(
			srcGroupId, type, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_T(
			srcGroupId, type, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySG_T_First(
			String srcGroupId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_T_First(
			srcGroupId, type, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySG_T_First(
		String srcGroupId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySG_T_First(
			srcGroupId, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBySG_T_Last(
			String srcGroupId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_T_Last(
			srcGroupId, type, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBySG_T_Last(
		String srcGroupId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBySG_T_Last(
			srcGroupId, type, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBySG_T_PrevAndNext(
			long journalMapId, String srcGroupId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBySG_T_PrevAndNext(
			journalMapId, srcGroupId, type, orderByComparator);
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 */
	public static void removeBySG_T(String srcGroupId, String type) {
		getPersistence().removeBySG_T(srcGroupId, type);
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public static int countBySG_T(String srcGroupId, String type) {
		return getPersistence().countBySG_T(srcGroupId, type);
	}

	/**
	 * Returns all the journal maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching journal maps
	 */
	public static List<JournalMap> findBystatus(int status) {
		return getPersistence().findBystatus(status);
	}

	/**
	 * Returns a range of all the journal maps where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of matching journal maps
	 */
	public static List<JournalMap> findBystatus(
		int status, int start, int end) {

		return getPersistence().findBystatus(status, start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findBystatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching journal maps
	 */
	public static List<JournalMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBystatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBystatus_First(
			int status, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBystatus_First(status, orderByComparator);
	}

	/**
	 * Returns the first journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBystatus_First(
		int status, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBystatus_First(status, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public static JournalMap findBystatus_Last(
			int status, OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBystatus_Last(status, orderByComparator);
	}

	/**
	 * Returns the last journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public static JournalMap fetchBystatus_Last(
		int status, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().fetchBystatus_Last(status, orderByComparator);
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where status = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap[] findBystatus_PrevAndNext(
			long journalMapId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findBystatus_PrevAndNext(
			journalMapId, status, orderByComparator);
	}

	/**
	 * Removes all the journal maps where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBystatus(int status) {
		getPersistence().removeBystatus(status);
	}

	/**
	 * Returns the number of journal maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching journal maps
	 */
	public static int countBystatus(int status) {
		return getPersistence().countBystatus(status);
	}

	/**
	 * Caches the journal map in the entity cache if it is enabled.
	 *
	 * @param journalMap the journal map
	 */
	public static void cacheResult(JournalMap journalMap) {
		getPersistence().cacheResult(journalMap);
	}

	/**
	 * Caches the journal maps in the entity cache if it is enabled.
	 *
	 * @param journalMaps the journal maps
	 */
	public static void cacheResult(List<JournalMap> journalMaps) {
		getPersistence().cacheResult(journalMaps);
	}

	/**
	 * Creates a new journal map with the primary key. Does not add the journal map to the database.
	 *
	 * @param journalMapId the primary key for the new journal map
	 * @return the new journal map
	 */
	public static JournalMap create(long journalMapId) {
		return getPersistence().create(journalMapId);
	}

	/**
	 * Removes the journal map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map that was removed
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap remove(long journalMapId)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().remove(journalMapId);
	}

	public static JournalMap updateImpl(JournalMap journalMap) {
		return getPersistence().updateImpl(journalMap);
	}

	/**
	 * Returns the journal map with the primary key or throws a <code>NoSuchJournalMapException</code> if it could not be found.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public static JournalMap findByPrimaryKey(long journalMapId)
		throws ir.sain.cmsimporter.exception.NoSuchJournalMapException {

		return getPersistence().findByPrimaryKey(journalMapId);
	}

	/**
	 * Returns the journal map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map, or <code>null</code> if a journal map with the primary key could not be found
	 */
	public static JournalMap fetchByPrimaryKey(long journalMapId) {
		return getPersistence().fetchByPrimaryKey(journalMapId);
	}

	/**
	 * Returns all the journal maps.
	 *
	 * @return the journal maps
	 */
	public static List<JournalMap> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the journal maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @return the range of journal maps
	 */
	public static List<JournalMap> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the journal maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of journal maps
	 */
	public static List<JournalMap> findAll(
		int start, int end, OrderByComparator<JournalMap> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the journal maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>JournalMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of journal maps
	 * @param end the upper bound of the range of journal maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of journal maps
	 */
	public static List<JournalMap> findAll(
		int start, int end, OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the journal maps from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of journal maps.
	 *
	 * @return the number of journal maps
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static JournalMapPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker<JournalMapPersistence, JournalMapPersistence>
		_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(JournalMapPersistence.class);

		ServiceTracker<JournalMapPersistence, JournalMapPersistence>
			serviceTracker =
				new ServiceTracker
					<JournalMapPersistence, JournalMapPersistence>(
						bundle.getBundleContext(), JournalMapPersistence.class,
						null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}