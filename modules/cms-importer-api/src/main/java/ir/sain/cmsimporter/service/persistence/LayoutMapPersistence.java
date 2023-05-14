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

import ir.sain.cmsimporter.exception.NoSuchLayoutMapException;
import ir.sain.cmsimporter.model.LayoutMap;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the layout map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see LayoutMapUtil
 * @generated
 */
@ProviderType
public interface LayoutMapPersistence extends BasePersistence<LayoutMap> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link LayoutMapUtil} to access the layout map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public LayoutMap findBySG_SL(String srcGroupId, long srcLayoutId)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public LayoutMap fetchBySG_SL(String srcGroupId, long srcLayoutId);

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public LayoutMap fetchBySG_SL(
		String srcGroupId, long srcLayoutId, boolean useFinderCache);

	/**
	 * Removes the layout map where srcGroupId = &#63; and srcLayoutId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the layout map that was removed
	 */
	public LayoutMap removeBySG_SL(String srcGroupId, long srcLayoutId)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the number of layout maps where srcGroupId = &#63; and srcLayoutId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the number of matching layout maps
	 */
	public int countBySG_SL(String srcGroupId, long srcLayoutId);

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public LayoutMap findByDG_DL(long desGroupId, long desLayoutId)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public LayoutMap fetchByDG_DL(long desGroupId, long desLayoutId);

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public LayoutMap fetchByDG_DL(
		long desGroupId, long desLayoutId, boolean useFinderCache);

	/**
	 * Removes the layout map where desGroupId = &#63; and desLayoutId = &#63; from the database.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the layout map that was removed
	 */
	public LayoutMap removeByDG_DL(long desGroupId, long desLayoutId)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the number of layout maps where desGroupId = &#63; and desLayoutId = &#63;.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the number of matching layout maps
	 */
	public int countByDG_DL(long desGroupId, long desLayoutId);

	/**
	 * Returns all the layout maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching layout maps
	 */
	public java.util.List<LayoutMap> findBySRCGroupId(String srcGroupId);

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
	public java.util.List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end);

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
	public java.util.List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
			orderByComparator);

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
	public java.util.List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public LayoutMap findBySRCGroupId_First(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
				orderByComparator)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the first layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public LayoutMap fetchBySRCGroupId_First(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
			orderByComparator);

	/**
	 * Returns the last layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	public LayoutMap findBySRCGroupId_Last(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
				orderByComparator)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the last layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	public LayoutMap fetchBySRCGroupId_Last(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
			orderByComparator);

	/**
	 * Returns the layout maps before and after the current layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param layoutMapId the primary key of the current layout map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	public LayoutMap[] findBySRCGroupId_PrevAndNext(
			long layoutMapId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
				orderByComparator)
		throws NoSuchLayoutMapException;

	/**
	 * Removes all the layout maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public void removeBySRCGroupId(String srcGroupId);

	/**
	 * Returns the number of layout maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching layout maps
	 */
	public int countBySRCGroupId(String srcGroupId);

	/**
	 * Caches the layout map in the entity cache if it is enabled.
	 *
	 * @param layoutMap the layout map
	 */
	public void cacheResult(LayoutMap layoutMap);

	/**
	 * Caches the layout maps in the entity cache if it is enabled.
	 *
	 * @param layoutMaps the layout maps
	 */
	public void cacheResult(java.util.List<LayoutMap> layoutMaps);

	/**
	 * Creates a new layout map with the primary key. Does not add the layout map to the database.
	 *
	 * @param layoutMapId the primary key for the new layout map
	 * @return the new layout map
	 */
	public LayoutMap create(long layoutMapId);

	/**
	 * Removes the layout map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map that was removed
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	public LayoutMap remove(long layoutMapId) throws NoSuchLayoutMapException;

	public LayoutMap updateImpl(LayoutMap layoutMap);

	/**
	 * Returns the layout map with the primary key or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	public LayoutMap findByPrimaryKey(long layoutMapId)
		throws NoSuchLayoutMapException;

	/**
	 * Returns the layout map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map, or <code>null</code> if a layout map with the primary key could not be found
	 */
	public LayoutMap fetchByPrimaryKey(long layoutMapId);

	/**
	 * Returns all the layout maps.
	 *
	 * @return the layout maps
	 */
	public java.util.List<LayoutMap> findAll();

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
	public java.util.List<LayoutMap> findAll(int start, int end);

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
	public java.util.List<LayoutMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
			orderByComparator);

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
	public java.util.List<LayoutMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<LayoutMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the layout maps from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of layout maps.
	 *
	 * @return the number of layout maps
	 */
	public int countAll();

}
