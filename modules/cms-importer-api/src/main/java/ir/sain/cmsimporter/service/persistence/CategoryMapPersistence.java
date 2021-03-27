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
	 * Returns the category map where srcCategoryId = &#63; or throws a <code>NoSuchCategoryMapException</code> if it could not be found.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	public CategoryMap findBysrcCategoryId(long srcCategoryId)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the category map where srcCategoryId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBysrcCategoryId(long srcCategoryId);

	/**
	 * Returns the category map where srcCategoryId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcCategoryId the src category ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching category map, or <code>null</code> if a matching category map could not be found
	 */
	public CategoryMap fetchBysrcCategoryId(
		long srcCategoryId, boolean useFinderCache);

	/**
	 * Removes the category map where srcCategoryId = &#63; from the database.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the category map that was removed
	 */
	public CategoryMap removeBysrcCategoryId(long srcCategoryId)
		throws NoSuchCategoryMapException;

	/**
	 * Returns the number of category maps where srcCategoryId = &#63;.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the number of matching category maps
	 */
	public int countBysrcCategoryId(long srcCategoryId);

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