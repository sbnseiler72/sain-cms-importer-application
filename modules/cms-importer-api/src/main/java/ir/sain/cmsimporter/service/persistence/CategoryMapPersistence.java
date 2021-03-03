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

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import ir.sain.cmsimporter.exception.NoSuchCategoryMapException;
import ir.sain.cmsimporter.model.CategoryMap;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the category map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see CategoryMapUtil
 * @generated
 */
@ProviderType
public interface CategoryMapPersistence extends BasePersistence<CategoryMap> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link CategoryMapUtil} to access the category map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the matching category maps
	 */
	public java.util.List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title);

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
	public java.util.List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end);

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
	public java.util.List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public java.util.List<CategoryMap> findBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator,
		boolean useFinderCache);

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
	public CategoryMap findBySG_STP_V_T_First(
			String srcGroupId, long srcTpID, String vocabulary, String title,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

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
	public CategoryMap fetchBySG_STP_V_T_First(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public CategoryMap findBySG_STP_V_T_Last(
			String srcGroupId, long srcTpID, String vocabulary, String title,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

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
	public CategoryMap fetchBySG_STP_V_T_Last(
		String srcGroupId, long srcTpID, String vocabulary, String title,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public CategoryMap[] findBySG_STP_V_T_PrevAndNext(
			long categoryMapId, String srcGroupId, long srcTpID,
			String vocabulary, String title,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Removes all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 */
	public void removeBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title);

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the number of matching category maps
	 */
	public int countBySG_STP_V_T(
		String srcGroupId, long srcTpID, String vocabulary, String title);

	/**
	 * Returns all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the matching category maps
	 */
	public java.util.List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title);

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
	public java.util.List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end);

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
	public java.util.List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public java.util.List<CategoryMap> findBySG_V_T(
		String srcGroupId, String vocabulary, String title, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator,
		boolean useFinderCache);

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
	public CategoryMap findBySG_V_T_First(
			String srcGroupId, String vocabulary, String title,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBySG_V_T_First(
		String srcGroupId, String vocabulary, String title,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public CategoryMap findBySG_V_T_Last(
			String srcGroupId, String vocabulary, String title,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBySG_V_T_Last(
		String srcGroupId, String vocabulary, String title,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public CategoryMap[] findBySG_V_T_PrevAndNext(
			long categoryMapId, String srcGroupId, String vocabulary,
			String title,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Removes all the category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 */
	public void removeBySG_V_T(
		String srcGroupId, String vocabulary, String title);

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and vocabulary = &#63; and title = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param vocabulary the vocabulary
	 * @param title the title
	 * @return the number of matching category maps
	 */
	public int countBySG_V_T(
		String srcGroupId, String vocabulary, String title);

	/**
	 * Returns all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @return the matching category maps
	 */
	public java.util.List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary);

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
	public java.util.List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end);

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
	public java.util.List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public java.util.List<CategoryMap> findBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator,
		boolean useFinderCache);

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
	public CategoryMap findBySG_STP_V_First(
			String srcGroupId, long srcTpID, String vocabulary,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBySG_STP_V_First(
		String srcGroupId, long srcTpID, String vocabulary,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public CategoryMap findBySG_STP_V_Last(
			String srcGroupId, long srcTpID, String vocabulary,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBySG_STP_V_Last(
		String srcGroupId, long srcTpID, String vocabulary,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public CategoryMap[] findBySG_STP_V_PrevAndNext(
			long categoryMapId, String srcGroupId, long srcTpID,
			String vocabulary,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Removes all the category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 */
	public void removeBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary);

	/**
	 * Returns the number of category maps where srcGroupId = &#63; and srcTpID = &#63; and vocabulary = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcTpID the src tp ID
	 * @param vocabulary the vocabulary
	 * @return the number of matching category maps
	 */
	public int countBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary);

	/**
	 * Returns all the category maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching category maps
	 */
	public java.util.List<CategoryMap> findBySrcGroupId(String srcGroupId);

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
	public java.util.List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end);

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
	public java.util.List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public java.util.List<CategoryMap> findBySrcGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public CategoryMap findBySrcGroupId_First(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the first category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBySrcGroupId_First(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public CategoryMap findBySrcGroupId_Last(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the last category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBySrcGroupId_Last(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

	/**
	 * Returns the category maps before and after the current category map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param categoryMapId the primary key of the current category map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public CategoryMap[] findBySrcGroupId_PrevAndNext(
			long categoryMapId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
				orderByComparator)
		throws NoSuchCategoryMapException;

	/**
	 * Removes all the category maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public void removeBySrcGroupId(String srcGroupId);

	/**
	 * Returns the number of category maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching category maps
	 */
	public int countBySrcGroupId(String srcGroupId);

	/**
	 * Caches the category map in the entity cache if it is enabled.
	 *
	 * @param categoryMap the category map
	 */
	public void cacheResult(CategoryMap categoryMap);

	/**
	 * Caches the category maps in the entity cache if it is enabled.
	 *
	 * @param categoryMaps the category maps
	 */
	public void cacheResult(java.util.List<CategoryMap> categoryMaps);

	/**
	 * Creates a new category map with the primary key. Does not add the category map to the database.
	 *
	 * @param categoryMapId the primary key for the new category map
	 * @return the new category map
	 */
	public CategoryMap create(long categoryMapId);

	/**
	 * Removes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map that was removed
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public CategoryMap remove(long categoryMapId)
		throws NoSuchCategoryMapException;

	public CategoryMap updateImpl(CategoryMap categoryMap);

	/**
	 * Returns the category map with the primary key or throws a <code>NoSuchCategoryMapException</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	public CategoryMap findByPrimaryKey(long categoryMapId)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the category map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map, or <code>null</code> if a category map with the primary key could not be found
	 */
	public CategoryMap fetchByPrimaryKey(long categoryMapId);

	/**
	 * Returns all the category maps.
	 *
	 * @return the category maps
	 */
	public java.util.List<CategoryMap> findAll();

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
	public java.util.List<CategoryMap> findAll(int start, int end);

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
	public java.util.List<CategoryMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator);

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
	public java.util.List<CategoryMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<CategoryMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the category maps from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of category maps.
	 *
	 * @return the number of category maps
	 */
	public int countAll();

}