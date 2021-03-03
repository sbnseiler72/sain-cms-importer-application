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

import ir.sain.cmsimporter.exception.NoSuchJournalMapException;
import ir.sain.cmsimporter.model.JournalMap;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the journal map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see JournalMapUtil
 * @generated
 */
@ProviderType
public interface JournalMapPersistence extends BasePersistence<JournalMap> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link JournalMapUtil} to access the journal map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the journal maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findByUuid(String uuid);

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
	public java.util.List<JournalMap> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<JournalMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findByUuid_Last(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchByUuid_Last(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where uuid = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public JournalMap[] findByUuid_PrevAndNext(
			long journalMapId, String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of journal maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching journal maps
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the journal maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBysrcGroupId(String srcGroupId);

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
	public java.util.List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end);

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
	public java.util.List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBysrcGroupId_First(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBysrcGroupId_First(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBysrcGroupId_Last(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBysrcGroupId_Last(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public JournalMap[] findBysrcGroupId_PrevAndNext(
			long journalMapId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public void removeBysrcGroupId(String srcGroupId);

	/**
	 * Returns the number of journal maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching journal maps
	 */
	public int countBysrcGroupId(String srcGroupId);

	/**
	 * Returns all the journal maps where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBydesJournalId(long desJournalId);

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
	public java.util.List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end);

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
	public java.util.List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBydesJournalId_First(
			long desJournalId,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBydesJournalId_First(
		long desJournalId,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBydesJournalId_Last(
			long desJournalId,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBydesJournalId_Last(
		long desJournalId,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public JournalMap[] findBydesJournalId_PrevAndNext(
			long journalMapId, long desJournalId,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where desJournalId = &#63; from the database.
	 *
	 * @param desJournalId the des journal ID
	 */
	public void removeBydesJournalId(long desJournalId);

	/**
	 * Returns the number of journal maps where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @return the number of matching journal maps
	 */
	public int countBydesJournalId(long desJournalId);

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type);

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
	public java.util.List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end);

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
	public java.util.List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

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
	public JournalMap findBySG_S_T_First(
			String srcGroupId, int status, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySG_S_T_First(
		String srcGroupId, int status, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap findBySG_S_T_Last(
			String srcGroupId, int status, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySG_S_T_Last(
		String srcGroupId, int status, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap[] findBySG_S_T_PrevAndNext(
			long journalMapId, String srcGroupId, int status, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 */
	public void removeBySG_S_T(String srcGroupId, int status, String type);

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public int countBySG_S_T(String srcGroupId, int status, String type);

	/**
	 * Returns all the journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBySJ_T(
		String srcJournalId, String type);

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
	public java.util.List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end);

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
	public java.util.List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBySJ_T_First(
			String srcJournalId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySJ_T_First(
		String srcJournalId, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBySJ_T_Last(
			String srcJournalId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySJ_T_Last(
		String srcJournalId, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap[] findBySJ_T_PrevAndNext(
			long journalMapId, String srcJournalId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where srcJournalId = &#63; and type = &#63; from the database.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 */
	public void removeBySJ_T(String srcJournalId, String type);

	/**
	 * Returns the number of journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public int countBySJ_T(String srcJournalId, String type);

	/**
	 * Returns all the journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBySJ_S(
		String srcJournalId, int status);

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
	public java.util.List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end);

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
	public java.util.List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBySJ_S_First(
			String srcJournalId, int status,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySJ_S_First(
		String srcJournalId, int status,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBySJ_S_Last(
			String srcJournalId, int status,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySJ_S_Last(
		String srcJournalId, int status,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap[] findBySJ_S_PrevAndNext(
			long journalMapId, String srcJournalId, int status,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where srcJournalId = &#63; and status = &#63; from the database.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 */
	public void removeBySJ_S(String srcJournalId, int status);

	/**
	 * Returns the number of journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @return the number of matching journal maps
	 */
	public int countBySJ_S(String srcJournalId, int status);

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type);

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
	public java.util.List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start,
		int end);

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
	public java.util.List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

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
	public JournalMap findBySG_SJ_T_First(
			String srcGroupId, String srcJournalId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySG_SJ_T_First(
		String srcGroupId, String srcJournalId, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap findBySG_SJ_T_Last(
			String srcGroupId, String srcJournalId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySG_SJ_T_Last(
		String srcGroupId, String srcJournalId, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap[] findBySG_SJ_T_PrevAndNext(
			long journalMapId, String srcGroupId, String srcJournalId,
			String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 */
	public void removeBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type);

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public int countBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type);

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBySG_T(
		String srcGroupId, String type);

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
	public java.util.List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end);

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
	public java.util.List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBySG_T_First(
			String srcGroupId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySG_T_First(
		String srcGroupId, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBySG_T_Last(
			String srcGroupId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBySG_T_Last(
		String srcGroupId, String type,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public JournalMap[] findBySG_T_PrevAndNext(
			long journalMapId, String srcGroupId, String type,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 */
	public void removeBySG_T(String srcGroupId, String type);

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	public int countBySG_T(String srcGroupId, String type);

	/**
	 * Returns all the journal maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching journal maps
	 */
	public java.util.List<JournalMap> findBystatus(int status);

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
	public java.util.List<JournalMap> findBystatus(
		int status, int start, int end);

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
	public java.util.List<JournalMap> findBystatus(
		int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findBystatus(
		int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBystatus_First(
			int status,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the first journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBystatus_First(
		int status,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the last journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	public JournalMap findBystatus_Last(
			int status,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Returns the last journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	public JournalMap fetchBystatus_Last(
		int status,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where status = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public JournalMap[] findBystatus_PrevAndNext(
			long journalMapId, int status,
			com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
				orderByComparator)
		throws NoSuchJournalMapException;

	/**
	 * Removes all the journal maps where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBystatus(int status);

	/**
	 * Returns the number of journal maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching journal maps
	 */
	public int countBystatus(int status);

	/**
	 * Caches the journal map in the entity cache if it is enabled.
	 *
	 * @param journalMap the journal map
	 */
	public void cacheResult(JournalMap journalMap);

	/**
	 * Caches the journal maps in the entity cache if it is enabled.
	 *
	 * @param journalMaps the journal maps
	 */
	public void cacheResult(java.util.List<JournalMap> journalMaps);

	/**
	 * Creates a new journal map with the primary key. Does not add the journal map to the database.
	 *
	 * @param journalMapId the primary key for the new journal map
	 * @return the new journal map
	 */
	public JournalMap create(long journalMapId);

	/**
	 * Removes the journal map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map that was removed
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public JournalMap remove(long journalMapId)
		throws NoSuchJournalMapException;

	public JournalMap updateImpl(JournalMap journalMap);

	/**
	 * Returns the journal map with the primary key or throws a <code>NoSuchJournalMapException</code> if it could not be found.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	public JournalMap findByPrimaryKey(long journalMapId)
		throws NoSuchJournalMapException;

	/**
	 * Returns the journal map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map, or <code>null</code> if a journal map with the primary key could not be found
	 */
	public JournalMap fetchByPrimaryKey(long journalMapId);

	/**
	 * Returns all the journal maps.
	 *
	 * @return the journal maps
	 */
	public java.util.List<JournalMap> findAll();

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
	public java.util.List<JournalMap> findAll(int start, int end);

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
	public java.util.List<JournalMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator);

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
	public java.util.List<JournalMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<JournalMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the journal maps from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of journal maps.
	 *
	 * @return the number of journal maps
	 */
	public int countAll();

}