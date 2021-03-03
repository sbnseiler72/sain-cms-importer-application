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

import ir.sain.cmsimporter.model.CategoryMap;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the category map service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.CategoryMapPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see CategoryMapPersistence
 * @generated
 */
public class CategoryMapUtil {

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
	public static void clearCache(CategoryMap categoryMap) {
		getPersistence().clearCache(categoryMap);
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
	public static Map<Serializable, CategoryMap> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<CategoryMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<CategoryMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<CategoryMap> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static CategoryMap update(CategoryMap categoryMap) {
		return getPersistence().update(categoryMap);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static CategoryMap update(
		CategoryMap categoryMap, ServiceContext serviceContext) {

		return getPersistence().update(categoryMap, serviceContext);
	}

	/**
	 * Returns all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title) {

		return getPersistence().findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end) {

		return getPersistence().findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, start, end);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end, OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, start, end,
			orderByComparator);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end, OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title, start, end,
			orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySG_STP_V_T_First(
			String srcGroupId, long srcTpID, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_STP_V_T_First(
			srcGroupId, srcTpID, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySG_STP_V_T_First(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySG_STP_V_T_First(
			srcGroupId, srcTpID, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySG_STP_V_T_Last(
			String srcGroupId, long srcTpID, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_STP_V_T_Last(
			srcGroupId, srcTpID, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySG_STP_V_T_Last(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySG_STP_V_T_Last(
			srcGroupId, srcTpID, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public static CategoryMap[] findBySG_STP_V_T_PrevAndNext(
			long categoryMapId, String srcGroupId, long srcTpID,
			String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_STP_V_T_PrevAndNext(
			categoryMapId, srcGroupId, srcTpID, vocabulary, title,
			orderByComparator);
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 */
	public static void removeBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title) {

		getPersistence().removeBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title);
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the number of matching category maps
	 */
	public static int countBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title) {

		return getPersistence().countBySG_STP_V_T(
			srcGroupId, srcTpID, vocabulary, title);
	}

	/**
	 * Returns all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the matching category maps
	 */
	public static List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		return getPersistence().findBySG_V_T(srcGroupId, vocabulary, title);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	public static List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start,
		int end) {

		return getPersistence().findBySG_V_T(
			srcGroupId, vocabulary, title, start, end);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().findBySG_V_T(
			srcGroupId, vocabulary, title, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_V_T(
			srcGroupId, vocabulary, title, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySG_V_T_First(
			String srcGroupId, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_V_T_First(
			srcGroupId, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySG_V_T_First(
		String srcGroupId, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySG_V_T_First(
			srcGroupId, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySG_V_T_Last(
			String srcGroupId, String vocabulary, String title,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_V_T_Last(
			srcGroupId, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySG_V_T_Last(
		String srcGroupId, String vocabulary, String title,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySG_V_T_Last(
			srcGroupId, vocabulary, title, orderByComparator);
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public static CategoryMap[] findBySG_V_T_PrevAndNext(
			long categoryMapId, String srcGroupId, String vocabulary,
			String title, OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_V_T_PrevAndNext(
			categoryMapId, srcGroupId, vocabulary, title, orderByComparator);
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 */
	public static void removeBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		getPersistence().removeBySG_V_T(srcGroupId, vocabulary, title);
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the number of matching category maps
	 */
	public static int countBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		return getPersistence().countBySG_V_T(srcGroupId, vocabulary, title);
	}

	/**
	 * Returns all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @return the matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		return getPersistence().findBySG_STP_V(srcGroupId, srcTpID, vocabulary);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start,
		int end) {

		return getPersistence().findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, start, end);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySG_STP_V(
			srcGroupId, srcTpID, vocabulary, start, end, orderByComparator,
			useFinderCache);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySG_STP_V_First(
			String srcGroupId, long srcTpID, String vocabulary,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_STP_V_First(
			srcGroupId, srcTpID, vocabulary, orderByComparator);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySG_STP_V_First(
		String srcGroupId, long srcTpID, String vocabulary,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySG_STP_V_First(
			srcGroupId, srcTpID, vocabulary, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySG_STP_V_Last(
			String srcGroupId, long srcTpID, String vocabulary,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_STP_V_Last(
			srcGroupId, srcTpID, vocabulary, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySG_STP_V_Last(
		String srcGroupId, long srcTpID, String vocabulary,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySG_STP_V_Last(
			srcGroupId, srcTpID, vocabulary, orderByComparator);
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public static CategoryMap[] findBySG_STP_V_PrevAndNext(
			long categoryMapId, String srcGroupId, long srcTpID,
			String vocabulary, OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySG_STP_V_PrevAndNext(
			categoryMapId, srcGroupId, srcTpID, vocabulary, orderByComparator);
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 */
	public static void removeBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		getPersistence().removeBySG_STP_V(srcGroupId, srcTpID, vocabulary);
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @return the number of matching category maps
	 */
	public static int countBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		return getPersistence().countBySG_STP_V(
			srcGroupId, srcTpID, vocabulary);
	}

	/**
	 * Returns all the category maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching category maps
	 */
	public static List<CategoryMap> findBySrcGroupId(String srcGroupId) {
		return getPersistence().findBySrcGroupId(srcGroupId);
	}

	/**
	 * Returns a range of all the category maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of matching category maps
	 */
	public static List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end) {

		return getPersistence().findBySrcGroupId(srcGroupId, start, end);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().findBySrcGroupId(
			srcGroupId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the category maps where srcGroupId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param srcGroupId the src group ID
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching category maps
	 */
	public static List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findBySrcGroupId(
			srcGroupId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySrcGroupId_First(
			String srcGroupId, OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySrcGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySrcGroupId_First(
		String srcGroupId, OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySrcGroupId_First(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public static CategoryMap findBySrcGroupId_Last(
			String srcGroupId, OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySrcGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public static CategoryMap fetchBySrcGroupId_Last(
		String srcGroupId, OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().fetchBySrcGroupId_Last(
			srcGroupId, orderByComparator);
	}

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public static CategoryMap[] findBySrcGroupId_PrevAndNext(
			long categoryMapId, String srcGroupId,
			OrderByComparator<CategoryMap> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findBySrcGroupId_PrevAndNext(
			categoryMapId, srcGroupId, orderByComparator);
	}

	/**
	 * Removes all the category maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public static void removeBySrcGroupId(String srcGroupId) {
		getPersistence().removeBySrcGroupId(srcGroupId);
	}

	/**
	 * Returns the number of category maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching category maps
	 */
	public static int countBySrcGroupId(String srcGroupId) {
		return getPersistence().countBySrcGroupId(srcGroupId);
	}

	/**
	 * Caches the category map in the entity cache if it is enabled.
	 *
	 * @param categoryMap the category map
	 */
	public static void cacheResult(CategoryMap categoryMap) {
		getPersistence().cacheResult(categoryMap);
	}

	/**
	 * Caches the category maps in the entity cache if it is enabled.
	 *
	 * @param categoryMaps the category maps
	 */
	public static void cacheResult(List<CategoryMap> categoryMaps) {
		getPersistence().cacheResult(categoryMaps);
	}

	/**
	 * Creates a new category map with the primary key. Does not add the category map to the database.
	 *
	 * @param categoryMapId the primary key for the new category map
	 * @return the new category map
	 */
	public static CategoryMap create(long categoryMapId) {
		return getPersistence().create(categoryMapId);
	}

	/**
	 * Removes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map that was removed
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public static CategoryMap remove(long categoryMapId)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().remove(categoryMapId);
	}

	public static CategoryMap updateImpl(CategoryMap categoryMap) {
		return getPersistence().updateImpl(categoryMap);
	}

	/**
	 * Returns the category map with the primary key or throws a <code>NoSuchCategoryMapException</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public static CategoryMap findByPrimaryKey(long categoryMapId)
		throws ir.sain.cmsimporter.exception.NoSuchCategoryMapException {

		return getPersistence().findByPrimaryKey(categoryMapId);
	}

	/**
	 * Returns the category map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map, or <code>null</code> if a category map with the primary key could not be found
	 */
	public static CategoryMap fetchByPrimaryKey(long categoryMapId) {
		return getPersistence().fetchByPrimaryKey(categoryMapId);
	}

	/**
	 * Returns all the category maps.
	 *
	 * @return the category maps
	 */
	public static List<CategoryMap> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of category maps
	 */
	public static List<CategoryMap> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of category maps
	 */
	public static List<CategoryMap> findAll(
		int start, int end, OrderByComparator<CategoryMap> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of category maps
	 */
	public static List<CategoryMap> findAll(
		int start, int end, OrderByComparator<CategoryMap> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the category maps from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of category maps.
	 *
	 * @return the number of category maps
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static CategoryMapPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<CategoryMapPersistence, CategoryMapPersistence> _serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(CategoryMapPersistence.class);

		ServiceTracker<CategoryMapPersistence, CategoryMapPersistence>
			serviceTracker =
				new ServiceTracker
					<CategoryMapPersistence, CategoryMapPersistence>(
						bundle.getBundleContext(), CategoryMapPersistence.class,
						null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}