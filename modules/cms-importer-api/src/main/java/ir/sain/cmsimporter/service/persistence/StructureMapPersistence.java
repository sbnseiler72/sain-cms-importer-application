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

import ir.sain.cmsimporter.exception.NoSuchStructureMapException;
import ir.sain.cmsimporter.model.StructureMap;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the structure map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see StructureMapUtil
 * @generated
 */
@ProviderType
public interface StructureMapPersistence extends BasePersistence<StructureMap> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link StructureMapUtil} to access the structure map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the structure maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching structure maps
	 */
	public java.util.List<StructureMap> findByUuid(String uuid);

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
	public java.util.List<StructureMap> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<StructureMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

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
	public java.util.List<StructureMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public StructureMap findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
				orderByComparator)
		throws NoSuchStructureMapException;

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public StructureMap findByUuid_Last(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
				orderByComparator)
		throws NoSuchStructureMapException;

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchByUuid_Last(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

	/**
	 * Returns the structure maps before and after the current structure map in the ordered set where uuid = &#63;.
	 *
	 * @param structureMapId the primary key of the current structure map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public StructureMap[] findByUuid_PrevAndNext(
			long structureMapId, String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
				orderByComparator)
		throws NoSuchStructureMapException;

	/**
	 * Removes all the structure maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of structure maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching structure maps
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching structure maps
	 */
	public java.util.List<StructureMap> findByUuid_C(
		String uuid, long companyId);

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
	public java.util.List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end);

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
	public java.util.List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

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
	public java.util.List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public StructureMap findByUuid_C_First(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
				orderByComparator)
		throws NoSuchStructureMapException;

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchByUuid_C_First(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public StructureMap findByUuid_C_Last(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
				orderByComparator)
		throws NoSuchStructureMapException;

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchByUuid_C_Last(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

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
	public StructureMap[] findByUuid_C_PrevAndNext(
			long structureMapId, String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
				orderByComparator)
		throws NoSuchStructureMapException;

	/**
	 * Removes all the structure maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public void removeByUuid_C(String uuid, long companyId);

	/**
	 * Returns the number of structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching structure maps
	 */
	public int countByUuid_C(String uuid, long companyId);

	/**
	 * Returns the structure map where srcGroupId = &#63; and srcStructureId = &#63; or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcStructureId the src structure ID
	 * @return the matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public StructureMap findBySG_SS(String srcGroupId, String srcStructureId)
		throws NoSuchStructureMapException;

	/**
	 * Returns the structure map where srcGroupId = &#63; and srcStructureId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcStructureId the src structure ID
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchBySG_SS(String srcGroupId, String srcStructureId);

	/**
	 * Returns the structure map where srcGroupId = &#63; and srcStructureId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcStructureId the src structure ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchBySG_SS(
		String srcGroupId, String srcStructureId, boolean useFinderCache);

	/**
	 * Removes the structure map where srcGroupId = &#63; and srcStructureId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcStructureId the src structure ID
	 * @return the structure map that was removed
	 */
	public StructureMap removeBySG_SS(String srcGroupId, String srcStructureId)
		throws NoSuchStructureMapException;

	/**
	 * Returns the number of structure maps where srcGroupId = &#63; and srcStructureId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcStructureId the src structure ID
	 * @return the number of matching structure maps
	 */
	public int countBySG_SS(String srcGroupId, String srcStructureId);

	/**
	 * Returns the structure map where desGroupId = &#63; and desStructureId = &#63; or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param desGroupId the des group ID
	 * @param desStructureId the des structure ID
	 * @return the matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	public StructureMap findByDG_DS(long desGroupId, long desStructureId)
		throws NoSuchStructureMapException;

	/**
	 * Returns the structure map where desGroupId = &#63; and desStructureId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desStructureId the des structure ID
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchByDG_DS(long desGroupId, long desStructureId);

	/**
	 * Returns the structure map where desGroupId = &#63; and desStructureId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desStructureId the des structure ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public StructureMap fetchByDG_DS(
		long desGroupId, long desStructureId, boolean useFinderCache);

	/**
	 * Removes the structure map where desGroupId = &#63; and desStructureId = &#63; from the database.
	 *
	 * @param desGroupId the des group ID
	 * @param desStructureId the des structure ID
	 * @return the structure map that was removed
	 */
	public StructureMap removeByDG_DS(long desGroupId, long desStructureId)
		throws NoSuchStructureMapException;

	/**
	 * Returns the number of structure maps where desGroupId = &#63; and desStructureId = &#63;.
	 *
	 * @param desGroupId the des group ID
	 * @param desStructureId the des structure ID
	 * @return the number of matching structure maps
	 */
	public int countByDG_DS(long desGroupId, long desStructureId);

	/**
	 * Caches the structure map in the entity cache if it is enabled.
	 *
	 * @param structureMap the structure map
	 */
	public void cacheResult(StructureMap structureMap);

	/**
	 * Caches the structure maps in the entity cache if it is enabled.
	 *
	 * @param structureMaps the structure maps
	 */
	public void cacheResult(java.util.List<StructureMap> structureMaps);

	/**
	 * Creates a new structure map with the primary key. Does not add the structure map to the database.
	 *
	 * @param structureMapId the primary key for the new structure map
	 * @return the new structure map
	 */
	public StructureMap create(long structureMapId);

	/**
	 * Removes the structure map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map that was removed
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public StructureMap remove(long structureMapId)
		throws NoSuchStructureMapException;

	public StructureMap updateImpl(StructureMap structureMap);

	/**
	 * Returns the structure map with the primary key or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	public StructureMap findByPrimaryKey(long structureMapId)
		throws NoSuchStructureMapException;

	/**
	 * Returns the structure map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map, or <code>null</code> if a structure map with the primary key could not be found
	 */
	public StructureMap fetchByPrimaryKey(long structureMapId);

	/**
	 * Returns all the structure maps.
	 *
	 * @return the structure maps
	 */
	public java.util.List<StructureMap> findAll();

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
	public java.util.List<StructureMap> findAll(int start, int end);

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
	public java.util.List<StructureMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator);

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
	public java.util.List<StructureMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<StructureMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the structure maps from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of structure maps.
	 *
	 * @return the number of structure maps
	 */
	public int countAll();

}