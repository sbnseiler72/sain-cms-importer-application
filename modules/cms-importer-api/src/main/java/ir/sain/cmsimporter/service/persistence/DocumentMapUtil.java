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

import ir.sain.cmsimporter.model.DocumentMap;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the document map service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.DocumentMapPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see DocumentMapPersistence
 * @generated
 */
public class DocumentMapUtil {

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
	public static void clearCache(DocumentMap documentMap) {
		getPersistence().clearCache(documentMap);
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
	public static Map<Serializable, DocumentMap> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<DocumentMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<DocumentMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<DocumentMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static DocumentMap update(DocumentMap documentMap) {
		return getPersistence().update(documentMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static DocumentMap update(
		DocumentMap documentMap, ServiceContext serviceContext) {

		return getPersistence().update(documentMap, serviceContext);
	}

	/**
	 * Returns all the document maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the document maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findByUuid(
		String uuid, int start, int end) {

		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findByUuid_First(
			String uuid, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchByUuid_First(
		String uuid, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findByUuid_Last(
			String uuid, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchByUuid_Last(
		String uuid, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where uuid = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findByUuid_PrevAndNext(
			long documentMapId, String uuid,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByUuid_PrevAndNext(
			documentMapId, uuid, orderByComparator);
	}

	/**
	 * Removes all the document maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of document maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching document maps
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns all the document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findByUuid_C(String uuid, long companyId) {
		return getPersistence().findByUuid_C(uuid, companyId);
	}

	/**
	 * Returns a range of all the document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return getPersistence().findByUuid_C(uuid, companyId, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findByUuid_C_PrevAndNext(
			long documentMapId, String uuid, long companyId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByUuid_C_PrevAndNext(
			documentMapId, uuid, companyId, orderByComparator);
	}

	/**
	 * Removes all the document maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public static void removeByUuid_C(String uuid, long companyId) {
		getPersistence().removeByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the number of document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching document maps
	 */
	public static int countByUuid_C(String uuid, long companyId) {
		return getPersistence().countByUuid_C(uuid, companyId);
	}

	/**
	 * Returns all the document maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBysrcGroupId(String srcGroupId) {
		return getPersistence().findBysrcGroupId(srcGroupId);
	}

	/**
	 * Returns a range of all the document maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end) {

		return getPersistence().findBysrcGroupId(srcGroupId, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBysrcGroupId(
			srcGroupId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBysrcGroupId(
			srcGroupId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBysrcGroupId_First(
			String srcGroupId, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBysrcGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBysrcGroupId_First(
		String srcGroupId, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBysrcGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBysrcGroupId_Last(
			String srcGroupId, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBysrcGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBysrcGroupId_Last(
		String srcGroupId, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBysrcGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBysrcGroupId_PrevAndNext(
			long documentMapId, String srcGroupId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBysrcGroupId_PrevAndNext(
			documentMapId, srcGroupId, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public static void removeBysrcGroupId(String srcGroupId) {
		getPersistence().removeBysrcGroupId(srcGroupId);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching document maps
	 */
	public static int countBysrcGroupId(String srcGroupId) {
		return getPersistence().countBysrcGroupId(srcGroupId);
	}

	/**
	 * Returns all the document maps where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBysrcName(String srcName) {
		return getPersistence().findBysrcName(srcName);
	}

	/**
	 * Returns a range of all the document maps where srcName = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcName the src name
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBysrcName(
		String srcName, int start, int end) {

		return getPersistence().findBysrcName(srcName, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcName = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcName the src name
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBysrcName(
		String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBysrcName(
			srcName, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcName = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcName the src name
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBysrcName(
		String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBysrcName(
			srcName, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBysrcName_First(
			String srcName, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBysrcName_First(srcName, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBysrcName_First(
		String srcName, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBysrcName_First(
			srcName, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBysrcName_Last(
			String srcName, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBysrcName_Last(srcName, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBysrcName_Last(
		String srcName, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBysrcName_Last(srcName, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcName = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBysrcName_PrevAndNext(
			long documentMapId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBysrcName_PrevAndNext(
			documentMapId, srcName, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcName = &#63; from the database.
	 *
	 * @param srcName the src name
	 */
	public static void removeBysrcName(String srcName) {
		getPersistence().removeBysrcName(srcName);
	}

	/**
	 * Returns the number of document maps where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @return the number of matching document maps
	 */
	public static int countBysrcName(String srcName) {
		return getPersistence().countBysrcName(srcName);
	}

	/**
	 * Returns all the document maps where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBydesUrl(String desUrl) {
		return getPersistence().findBydesUrl(desUrl);
	}

	/**
	 * Returns a range of all the document maps where desUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param desUrl the des url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end) {

		return getPersistence().findBydesUrl(desUrl, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where desUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param desUrl the des url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBydesUrl(
			desUrl, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where desUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param desUrl the des url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBydesUrl(
			desUrl, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBydesUrl_First(
			String desUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBydesUrl_First(desUrl, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBydesUrl_First(
		String desUrl, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBydesUrl_First(desUrl, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBydesUrl_Last(
			String desUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBydesUrl_Last(desUrl, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBydesUrl_Last(
		String desUrl, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBydesUrl_Last(desUrl, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where desUrl = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBydesUrl_PrevAndNext(
			long documentMapId, String desUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBydesUrl_PrevAndNext(
			documentMapId, desUrl, orderByComparator);
	}

	/**
	 * Removes all the document maps where desUrl = &#63; from the database.
	 *
	 * @param desUrl the des url
	 */
	public static void removeBydesUrl(String desUrl) {
		getPersistence().removeBydesUrl(desUrl);
	}

	/**
	 * Returns the number of document maps where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @return the number of matching document maps
	 */
	public static int countBydesUrl(String desUrl) {
		return getPersistence().countBydesUrl(desUrl);
	}

	/**
	 * Returns all the document maps where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBydesFileEntryId(long desFileEntryId) {
		return getPersistence().findBydesFileEntryId(desFileEntryId);
	}

	/**
	 * Returns a range of all the document maps where desFileEntryId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end) {

		return getPersistence().findBydesFileEntryId(
			desFileEntryId, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where desFileEntryId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBydesFileEntryId(
			desFileEntryId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where desFileEntryId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBydesFileEntryId(
			desFileEntryId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBydesFileEntryId_First(
			long desFileEntryId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBydesFileEntryId_First(
			desFileEntryId, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBydesFileEntryId_First(
		long desFileEntryId, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBydesFileEntryId_First(
			desFileEntryId, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBydesFileEntryId_Last(
			long desFileEntryId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBydesFileEntryId_Last(
			desFileEntryId, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBydesFileEntryId_Last(
		long desFileEntryId, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBydesFileEntryId_Last(
			desFileEntryId, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBydesFileEntryId_PrevAndNext(
			long documentMapId, long desFileEntryId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBydesFileEntryId_PrevAndNext(
			documentMapId, desFileEntryId, orderByComparator);
	}

	/**
	 * Removes all the document maps where desFileEntryId = &#63; from the database.
	 *
	 * @param desFileEntryId the des file entry ID
	 */
	public static void removeBydesFileEntryId(long desFileEntryId) {
		getPersistence().removeBydesFileEntryId(desFileEntryId);
	}

	/**
	 * Returns the number of document maps where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @return the number of matching document maps
	 */
	public static int countBydesFileEntryId(long desFileEntryId) {
		return getPersistence().countBydesFileEntryId(desFileEntryId);
	}

	/**
	 * Returns all the document maps where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySU(String srcUrl) {
		return getPersistence().findBySU(srcUrl);
	}

	/**
	 * Returns a range of all the document maps where srcUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcUrl the src url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySU(
		String srcUrl, int start, int end) {

		return getPersistence().findBySU(srcUrl, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcUrl the src url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySU(
		String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySU(srcUrl, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcUrl the src url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySU(
		String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySU(
			srcUrl, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySU_First(
			String srcUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySU_First(srcUrl, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySU_First(
		String srcUrl, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySU_First(srcUrl, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySU_Last(
			String srcUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySU_Last(srcUrl, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySU_Last(
		String srcUrl, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySU_Last(srcUrl, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySU_PrevAndNext(
			long documentMapId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySU_PrevAndNext(
			documentMapId, srcUrl, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcUrl = &#63; from the database.
	 *
	 * @param srcUrl the src url
	 */
	public static void removeBySU(String srcUrl) {
		getPersistence().removeBySU(srcUrl);
	}

	/**
	 * Returns the number of document maps where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @return the number of matching document maps
	 */
	public static int countBySU(String srcUrl) {
		return getPersistence().countBySU(srcUrl);
	}

	/**
	 * Returns all the document maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBystatus(int status) {
		return getPersistence().findBystatus(status);
	}

	/**
	 * Returns a range of all the document maps where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBystatus(
		int status, int start, int end) {

		return getPersistence().findBystatus(status, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBystatus(
			status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param status the status
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBystatus(
			status, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBystatus_First(
			int status, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBystatus_First(status, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBystatus_First(
		int status, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBystatus_First(status, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBystatus_Last(
			int status, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBystatus_Last(status, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBystatus_Last(
		int status, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBystatus_Last(status, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where status = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBystatus_PrevAndNext(
			long documentMapId, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBystatus_PrevAndNext(
			documentMapId, status, orderByComparator);
	}

	/**
	 * Removes all the document maps where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public static void removeBystatus(int status) {
		getPersistence().removeBystatus(status);
	}

	/**
	 * Returns the number of document maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching document maps
	 */
	public static int countBystatus(int status) {
		return getPersistence().countBystatus(status);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_SFD(
			String srcGroupId, String srcFolderId)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_SFD(srcGroupId, srcFolderId);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_SFD(
		String srcGroupId, String srcFolderId) {

		return getPersistence().fetchBySG_SFD(srcGroupId, srcFolderId);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_SFD(
		String srcGroupId, String srcFolderId, boolean useFinderCache) {

		return getPersistence().fetchBySG_SFD(
			srcGroupId, srcFolderId, useFinderCache);
	}

	/**
	 * Removes the document map where srcGroupId = &#63; and srcFolderId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the document map that was removed
	 */
	public static DocumentMap removeBySG_SFD(
			String srcGroupId, String srcFolderId)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().removeBySG_SFD(srcGroupId, srcFolderId);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcFolderId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the number of matching document maps
	 */
	public static int countBySG_SFD(String srcGroupId, String srcFolderId) {
		return getPersistence().countBySG_SFD(srcGroupId, srcFolderId);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_SF(String srcGroupId, String srcFileId)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_SF(srcGroupId, srcFileId);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_SF(
		String srcGroupId, String srcFileId) {

		return getPersistence().fetchBySG_SF(srcGroupId, srcFileId);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_SF(
		String srcGroupId, String srcFileId, boolean useFinderCache) {

		return getPersistence().fetchBySG_SF(
			srcGroupId, srcFileId, useFinderCache);
	}

	/**
	 * Removes the document map where srcGroupId = &#63; and srcFileId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the document map that was removed
	 */
	public static DocumentMap removeBySG_SF(String srcGroupId, String srcFileId)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().removeBySG_SF(srcGroupId, srcFileId);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcFileId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the number of matching document maps
	 */
	public static int countBySG_SF(String srcGroupId, String srcFileId) {
		return getPersistence().countBySG_SF(srcGroupId, srcFileId);
	}

	/**
	 * Returns all the document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType) {

		return getPersistence().findBySG_CT(srcGroupId, contentType);
	}

	/**
	 * Returns a range of all the document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end) {

		return getPersistence().findBySG_CT(
			srcGroupId, contentType, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySG_CT(
			srcGroupId, contentType, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_CT(
			srcGroupId, contentType, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_CT_First(
			String srcGroupId, int contentType,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_CT_First(
			srcGroupId, contentType, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_CT_First(
		String srcGroupId, int contentType,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_CT_First(
			srcGroupId, contentType, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_CT_Last(
			String srcGroupId, int contentType,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_CT_Last(
			srcGroupId, contentType, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_CT_Last(
		String srcGroupId, int contentType,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_CT_Last(
			srcGroupId, contentType, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySG_CT_PrevAndNext(
			long documentMapId, String srcGroupId, int contentType,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_CT_PrevAndNext(
			documentMapId, srcGroupId, contentType, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and contentType = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 */
	public static void removeBySG_CT(String srcGroupId, int contentType) {
		getPersistence().removeBySG_CT(srcGroupId, contentType);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @return the number of matching document maps
	 */
	public static int countBySG_CT(String srcGroupId, int contentType) {
		return getPersistence().countBySG_CT(srcGroupId, contentType);
	}

	/**
	 * Returns all the document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl) {

		return getPersistence().findBySG_SU(srcGroupId, srcUrl);
	}

	/**
	 * Returns a range of all the document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end) {

		return getPersistence().findBySG_SU(srcGroupId, srcUrl, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySG_SU(
			srcGroupId, srcUrl, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_SU(
			srcGroupId, srcUrl, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_SU_First(
			String srcGroupId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_SU_First(
			srcGroupId, srcUrl, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_SU_First(
		String srcGroupId, String srcUrl,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_SU_First(
			srcGroupId, srcUrl, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_SU_Last(
			String srcGroupId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_SU_Last(
			srcGroupId, srcUrl, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_SU_Last(
		String srcGroupId, String srcUrl,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_SU_Last(
			srcGroupId, srcUrl, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySG_SU_PrevAndNext(
			long documentMapId, String srcGroupId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_SU_PrevAndNext(
			documentMapId, srcGroupId, srcUrl, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and srcUrl = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 */
	public static void removeBySG_SU(String srcGroupId, String srcUrl) {
		getPersistence().removeBySG_SU(srcGroupId, srcUrl);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @return the number of matching document maps
	 */
	public static int countBySG_SU(String srcGroupId, String srcUrl) {
		return getPersistence().countBySG_SU(srcGroupId, srcUrl);
	}

	/**
	 * Returns all the document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName) {

		return getPersistence().findBySF_SN(srcFolderId, srcName);
	}

	/**
	 * Returns a range of all the document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end) {

		return getPersistence().findBySF_SN(srcFolderId, srcName, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySF_SN(
			srcFolderId, srcName, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySF_SN(
			srcFolderId, srcName, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySF_SN_First(
			String srcFolderId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySF_SN_First(
			srcFolderId, srcName, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySF_SN_First(
		String srcFolderId, String srcName,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySF_SN_First(
			srcFolderId, srcName, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySF_SN_Last(
			String srcFolderId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySF_SN_Last(
			srcFolderId, srcName, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySF_SN_Last(
		String srcFolderId, String srcName,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySF_SN_Last(
			srcFolderId, srcName, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySF_SN_PrevAndNext(
			long documentMapId, String srcFolderId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySF_SN_PrevAndNext(
			documentMapId, srcFolderId, srcName, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcFolderId = &#63; and srcName = &#63; from the database.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 */
	public static void removeBySF_SN(String srcFolderId, String srcName) {
		getPersistence().removeBySF_SN(srcFolderId, srcName);
	}

	/**
	 * Returns the number of document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @return the number of matching document maps
	 */
	public static int countBySF_SN(String srcFolderId, String srcName) {
		return getPersistence().countBySF_SN(srcFolderId, srcName);
	}

	/**
	 * Returns all the document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySF_T(String srcFolderId, int type) {
		return getPersistence().findBySF_T(srcFolderId, type);
	}

	/**
	 * Returns a range of all the document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end) {

		return getPersistence().findBySF_T(srcFolderId, type, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySF_T(
			srcFolderId, type, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySF_T(
			srcFolderId, type, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySF_T_First(
			String srcFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySF_T_First(
			srcFolderId, type, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySF_T_First(
		String srcFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySF_T_First(
			srcFolderId, type, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySF_T_Last(
			String srcFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySF_T_Last(
			srcFolderId, type, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySF_T_Last(
		String srcFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySF_T_Last(
			srcFolderId, type, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySF_T_PrevAndNext(
			long documentMapId, String srcFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySF_T_PrevAndNext(
			documentMapId, srcFolderId, type, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcFolderId = &#63; and type = &#63; from the database.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 */
	public static void removeBySF_T(String srcFolderId, int type) {
		getPersistence().removeBySF_T(srcFolderId, type);
	}

	/**
	 * Returns the number of document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @return the number of matching document maps
	 */
	public static int countBySF_T(String srcFolderId, int type) {
		return getPersistence().countBySF_T(srcFolderId, type);
	}

	/**
	 * Returns all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type) {

		return getPersistence().findBySG_DPF_T(
			srcGroupId, desParentFolderId, type);
	}

	/**
	 * Returns a range of all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start,
		int end) {

		return getPersistence().findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_DPF_T_First(
			String srcGroupId, long desParentFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_DPF_T_First(
			srcGroupId, desParentFolderId, type, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_DPF_T_First(
		String srcGroupId, long desParentFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_DPF_T_First(
			srcGroupId, desParentFolderId, type, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_DPF_T_Last(
			String srcGroupId, long desParentFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_DPF_T_Last(
			srcGroupId, desParentFolderId, type, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_DPF_T_Last(
		String srcGroupId, long desParentFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_DPF_T_Last(
			srcGroupId, desParentFolderId, type, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySG_DPF_T_PrevAndNext(
			long documentMapId, String srcGroupId, long desParentFolderId,
			int type, OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_DPF_T_PrevAndNext(
			documentMapId, srcGroupId, desParentFolderId, type,
			orderByComparator);
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 */
	public static void removeBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type) {

		getPersistence().removeBySG_DPF_T(srcGroupId, desParentFolderId, type);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @return the number of matching document maps
	 */
	public static int countBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type) {

		return getPersistence().countBySG_DPF_T(
			srcGroupId, desParentFolderId, type);
	}

	/**
	 * Returns all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @return the matching document maps
	 */
	public static List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status) {

		return getPersistence().findBySG_T_S(srcGroupId, type, status);
	}

	/**
	 * Returns a range of all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of matching document maps
	 */
	public static List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end) {

		return getPersistence().findBySG_T_S(
			srcGroupId, type, status, start, end);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findBySG_T_S(
			srcGroupId, type, status, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching document maps
	 */
	public static List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_T_S(
			srcGroupId, type, status, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_T_S_First(
			String srcGroupId, int type, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_T_S_First(
			srcGroupId, type, status, orderByComparator);
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_T_S_First(
		String srcGroupId, int type, int status,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_T_S_First(
			srcGroupId, type, status, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public static DocumentMap findBySG_T_S_Last(
			String srcGroupId, int type, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_T_S_Last(
			srcGroupId, type, status, orderByComparator);
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public static DocumentMap fetchBySG_T_S_Last(
		String srcGroupId, int type, int status,
		OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().fetchBySG_T_S_Last(
			srcGroupId, type, status, orderByComparator);
	}

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap[] findBySG_T_S_PrevAndNext(
			long documentMapId, String srcGroupId, int type, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findBySG_T_S_PrevAndNext(
			documentMapId, srcGroupId, type, status, orderByComparator);
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 */
	public static void removeBySG_T_S(String srcGroupId, int type, int status) {
		getPersistence().removeBySG_T_S(srcGroupId, type, status);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @return the number of matching document maps
	 */
	public static int countBySG_T_S(String srcGroupId, int type, int status) {
		return getPersistence().countBySG_T_S(srcGroupId, type, status);
	}

	/**
	 * Caches the document map in the entity cache if it is enabled.
	 *
	 * @param documentMap the document map
	 */
	public static void cacheResult(DocumentMap documentMap) {
		getPersistence().cacheResult(documentMap);
	}

	/**
	 * Caches the document maps in the entity cache if it is enabled.
	 *
	 * @param documentMaps the document maps
	 */
	public static void cacheResult(List<DocumentMap> documentMaps) {
		getPersistence().cacheResult(documentMaps);
	}

	/**
	 * Creates a new document map with the primary key. Does not add the document map to the database.
	 *
	 * @param documentMapId the primary key for the new document map
	 * @return the new document map
	 */
	public static DocumentMap create(long documentMapId) {
		return getPersistence().create(documentMapId);
	}

	/**
	 * Removes the document map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map that was removed
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap remove(long documentMapId)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().remove(documentMapId);
	}

	public static DocumentMap updateImpl(DocumentMap documentMap) {
		return getPersistence().updateImpl(documentMap);
	}

	/**
	 * Returns the document map with the primary key or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public static DocumentMap findByPrimaryKey(long documentMapId)
		throws ir.sain.cmsimporter.exception.NoSuchDocumentMapException {

		return getPersistence().findByPrimaryKey(documentMapId);
	}

	/**
	 * Returns the document map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map, or <code>null</code> if a document map with the primary key could not be found
	 */
	public static DocumentMap fetchByPrimaryKey(long documentMapId) {
		return getPersistence().fetchByPrimaryKey(documentMapId);
	}

	/**
	 * Returns all the document maps.
	 *
	 * @return the document maps
	 */
	public static List<DocumentMap> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the document maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @return the range of document maps
	 */
	public static List<DocumentMap> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the document maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of document maps
	 */
	public static List<DocumentMap> findAll(
		int start, int end, OrderByComparator<DocumentMap> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the document maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>DocumentMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of document maps
	 * @param end the upper bound of the range of document maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of document maps
	 */
	public static List<DocumentMap> findAll(
		int start, int end, OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the document maps from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of document maps.
	 *
	 * @return the number of document maps
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static DocumentMapPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<DocumentMapPersistence, DocumentMapPersistence> _serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(DocumentMapPersistence.class);

		ServiceTracker<DocumentMapPersistence, DocumentMapPersistence>
			serviceTracker =
				new ServiceTracker
					<DocumentMapPersistence, DocumentMapPersistence>(
						bundle.getBundleContext(), DocumentMapPersistence.class,
						null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}