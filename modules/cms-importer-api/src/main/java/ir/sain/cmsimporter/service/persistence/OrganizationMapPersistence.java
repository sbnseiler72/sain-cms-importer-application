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

import ir.sain.cmsimporter.exception.NoSuchOrganizationMapException;
import ir.sain.cmsimporter.model.OrganizationMap;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the organization map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see OrganizationMapUtil
 * @generated
 */
@ProviderType
public interface OrganizationMapPersistence
	extends BasePersistence<OrganizationMap> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link OrganizationMapUtil} to access the organization map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the organization maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByUuid(String uuid);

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
	public java.util.List<OrganizationMap> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<OrganizationMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByUuid_Last(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByUuid_Last(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where uuid = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public OrganizationMap[] findByUuid_PrevAndNext(
			long organizationMapId, String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of organization maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching organization maps
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByUuid_C(
		String uuid, long companyId);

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
	public java.util.List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end);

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
	public java.util.List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByUuid_C_First(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByUuid_C_First(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByUuid_C_Last(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByUuid_C_Last(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public OrganizationMap[] findByUuid_C_PrevAndNext(
			long organizationMapId, String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public void removeByUuid_C(String uuid, long companyId);

	/**
	 * Returns the number of organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching organization maps
	 */
	public int countByUuid_C(String uuid, long companyId);

	/**
	 * Returns all the organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId);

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
	public java.util.List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end);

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
	public java.util.List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_SO_First(
			long companyId, String srcOrganizationId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_SO_First(
		long companyId, String srcOrganizationId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_SO_Last(
			long companyId, String srcOrganizationId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_SO_Last(
		long companyId, String srcOrganizationId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public OrganizationMap[] findByC_SO_PrevAndNext(
			long organizationMapId, long companyId, String srcOrganizationId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where companyId = &#63; and srcOrganizationId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 */
	public void removeByC_SO(long companyId, String srcOrganizationId);

	/**
	 * Returns the number of organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @return the number of matching organization maps
	 */
	public int countByC_SO(long companyId, String srcOrganizationId);

	/**
	 * Returns all the organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId);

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
	public java.util.List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end);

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
	public java.util.List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_SG_First(
			long companyId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_SG_First(
		long companyId, String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_SG_Last(
			long companyId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_SG_Last(
		long companyId, String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public OrganizationMap[] findByC_SG_PrevAndNext(
			long organizationMapId, long companyId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where companyId = &#63; and srcGroupId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 */
	public void removeByC_SG(long companyId, String srcGroupId);

	/**
	 * Returns the number of organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @return the number of matching organization maps
	 */
	public int countByC_SG(long companyId, String srcGroupId);

	/**
	 * Returns all the organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId);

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
	public java.util.List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end);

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
	public java.util.List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_DO_First(
			long companyId, long desOrganizationId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_DO_First(
		long companyId, long desOrganizationId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_DO_Last(
			long companyId, long desOrganizationId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_DO_Last(
		long companyId, long desOrganizationId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public OrganizationMap[] findByC_DO_PrevAndNext(
			long organizationMapId, long companyId, long desOrganizationId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where companyId = &#63; and desOrganizationId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 */
	public void removeByC_DO(long companyId, long desOrganizationId);

	/**
	 * Returns the number of organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @return the number of matching organization maps
	 */
	public int countByC_DO(long companyId, long desOrganizationId);

	/**
	 * Returns all the organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId);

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
	public java.util.List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end);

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
	public java.util.List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_DG_First(
			long companyId, long desGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_DG_First(
		long companyId, long desGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByC_DG_Last(
			long companyId, long desGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByC_DG_Last(
		long companyId, long desGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public OrganizationMap[] findByC_DG_PrevAndNext(
			long organizationMapId, long companyId, long desGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where companyId = &#63; and desGroupId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 */
	public void removeByC_DG(long companyId, long desGroupId);

	/**
	 * Returns the number of organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @return the number of matching organization maps
	 */
	public int countByC_DG(long companyId, long desGroupId);

	/**
	 * Returns all the organization maps where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @return the matching organization maps
	 */
	public java.util.List<OrganizationMap> findByCompanyId(long companyId);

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
	public java.util.List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end);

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
	public java.util.List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByCompanyId_First(
			long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByCompanyId_First(
		long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	public OrganizationMap findByCompanyId_Last(
			long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	public OrganizationMap fetchByCompanyId_Last(
		long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public OrganizationMap[] findByCompanyId_PrevAndNext(
			long organizationMapId, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
				orderByComparator)
		throws NoSuchOrganizationMapException;

	/**
	 * Removes all the organization maps where companyId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 */
	public void removeByCompanyId(long companyId);

	/**
	 * Returns the number of organization maps where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @return the number of matching organization maps
	 */
	public int countByCompanyId(long companyId);

	/**
	 * Caches the organization map in the entity cache if it is enabled.
	 *
	 * @param organizationMap the organization map
	 */
	public void cacheResult(OrganizationMap organizationMap);

	/**
	 * Caches the organization maps in the entity cache if it is enabled.
	 *
	 * @param organizationMaps the organization maps
	 */
	public void cacheResult(java.util.List<OrganizationMap> organizationMaps);

	/**
	 * Creates a new organization map with the primary key. Does not add the organization map to the database.
	 *
	 * @param organizationMapId the primary key for the new organization map
	 * @return the new organization map
	 */
	public OrganizationMap create(long organizationMapId);

	/**
	 * Removes the organization map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map that was removed
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public OrganizationMap remove(long organizationMapId)
		throws NoSuchOrganizationMapException;

	public OrganizationMap updateImpl(OrganizationMap organizationMap);

	/**
	 * Returns the organization map with the primary key or throws a <code>NoSuchOrganizationMapException</code> if it could not be found.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	public OrganizationMap findByPrimaryKey(long organizationMapId)
		throws NoSuchOrganizationMapException;

	/**
	 * Returns the organization map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map, or <code>null</code> if a organization map with the primary key could not be found
	 */
	public OrganizationMap fetchByPrimaryKey(long organizationMapId);

	/**
	 * Returns all the organization maps.
	 *
	 * @return the organization maps
	 */
	public java.util.List<OrganizationMap> findAll();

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
	public java.util.List<OrganizationMap> findAll(int start, int end);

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
	public java.util.List<OrganizationMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator);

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
	public java.util.List<OrganizationMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<OrganizationMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the organization maps from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of organization maps.
	 *
	 * @return the number of organization maps
	 */
	public int countAll();

}