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

import ir.sain.cmsimporter.exception.NoSuchDocumentMapException;
import ir.sain.cmsimporter.model.DocumentMap;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the document map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see DocumentMapUtil
 * @generated
 */
@ProviderType
public interface DocumentMapPersistence extends BasePersistence<DocumentMap> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link DocumentMapUtil} to access the document map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Returns all the document maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findByUuid(String uuid);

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
	public java.util.List<DocumentMap> findByUuid(
		String uuid, int start, int end);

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
	public java.util.List<DocumentMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findByUuid(
		String uuid, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findByUuid_First(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchByUuid_First(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findByUuid_Last(
			String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchByUuid_Last(
		String uuid,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where uuid = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findByUuid_PrevAndNext(
			long documentMapId, String uuid,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public void removeByUuid(String uuid);

	/**
	 * Returns the number of document maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching document maps
	 */
	public int countByUuid(String uuid);

	/**
	 * Returns all the document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findByUuid_C(
		String uuid, long companyId);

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
	public java.util.List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end);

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
	public java.util.List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findByUuid_C_First(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchByUuid_C_First(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findByUuid_C_Last(
			String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchByUuid_C_Last(
		String uuid, long companyId,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findByUuid_C_PrevAndNext(
			long documentMapId, String uuid, long companyId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public void removeByUuid_C(String uuid, long companyId);

	/**
	 * Returns the number of document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching document maps
	 */
	public int countByUuid_C(String uuid, long companyId);

	/**
	 * Returns all the document maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBysrcGroupId(String srcGroupId);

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
	public java.util.List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end);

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
	public java.util.List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBysrcGroupId_First(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBysrcGroupId_First(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBysrcGroupId_Last(
			String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBysrcGroupId_Last(
		String srcGroupId,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findBysrcGroupId_PrevAndNext(
			long documentMapId, String srcGroupId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	public void removeBysrcGroupId(String srcGroupId);

	/**
	 * Returns the number of document maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching document maps
	 */
	public int countBysrcGroupId(String srcGroupId);

	/**
	 * Returns all the document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl);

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
	public java.util.List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end);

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
	public java.util.List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySG_SU_First(
			String srcGroupId, String srcUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_SU_First(
		String srcGroupId, String srcUrl,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySG_SU_Last(
			String srcGroupId, String srcUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_SU_Last(
		String srcGroupId, String srcUrl,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findBySG_SU_PrevAndNext(
			long documentMapId, String srcGroupId, String srcUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcGroupId = &#63; and srcUrl = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 */
	public void removeBySG_SU(String srcGroupId, String srcUrl);

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @return the number of matching document maps
	 */
	public int countBySG_SU(String srcGroupId, String srcUrl);

	/**
	 * Returns all the document maps where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySU(String srcUrl);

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
	public java.util.List<DocumentMap> findBySU(
		String srcUrl, int start, int end);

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
	public java.util.List<DocumentMap> findBySU(
		String srcUrl, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySU(
		String srcUrl, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySU_First(
			String srcUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySU_First(
		String srcUrl,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySU_Last(
			String srcUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySU_Last(
		String srcUrl,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findBySU_PrevAndNext(
			long documentMapId, String srcUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcUrl = &#63; from the database.
	 *
	 * @param srcUrl the src url
	 */
	public void removeBySU(String srcUrl);

	/**
	 * Returns the number of document maps where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @return the number of matching document maps
	 */
	public int countBySU(String srcUrl);

	/**
	 * Returns all the document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName);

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
	public java.util.List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end);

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
	public java.util.List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySF_SN_First(
			String srcFolderId, String srcName,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySF_SN_First(
		String srcFolderId, String srcName,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySF_SN_Last(
			String srcFolderId, String srcName,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySF_SN_Last(
		String srcFolderId, String srcName,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findBySF_SN_PrevAndNext(
			long documentMapId, String srcFolderId, String srcName,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcFolderId = &#63; and srcName = &#63; from the database.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 */
	public void removeBySF_SN(String srcFolderId, String srcName);

	/**
	 * Returns the number of document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @return the number of matching document maps
	 */
	public int countBySF_SN(String srcFolderId, String srcName);

	/**
	 * Returns all the document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySF_T(String srcFolderId, int type);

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
	public java.util.List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end);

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
	public java.util.List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySF_T_First(
			String srcFolderId, int type,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySF_T_First(
		String srcFolderId, int type,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySF_T_Last(
			String srcFolderId, int type,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySF_T_Last(
		String srcFolderId, int type,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findBySF_T_PrevAndNext(
			long documentMapId, String srcFolderId, int type,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcFolderId = &#63; and type = &#63; from the database.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 */
	public void removeBySF_T(String srcFolderId, int type);

	/**
	 * Returns the number of document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @return the number of matching document maps
	 */
	public int countBySF_T(String srcFolderId, int type);

	/**
	 * Returns all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status);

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
	public java.util.List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end);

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
	public java.util.List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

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
	public DocumentMap findBySG_T_S_First(
			String srcGroupId, int type, int status,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_T_S_First(
		String srcGroupId, int type, int status,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap findBySG_T_S_Last(
			String srcGroupId, int type, int status,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_T_S_Last(
		String srcGroupId, int type, int status,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findBySG_T_S_PrevAndNext(
			long documentMapId, String srcGroupId, int type, int status,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 */
	public void removeBySG_T_S(String srcGroupId, int type, int status);

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @return the number of matching document maps
	 */
	public int countBySG_T_S(String srcGroupId, int type, int status);

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySG_SF(String srcGroupId, String srcFileId)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_SF(String srcGroupId, String srcFileId);

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_SF(
		String srcGroupId, String srcFileId, boolean useFinderCache);

	/**
	 * Removes the document map where srcGroupId = &#63; and srcFileId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the document map that was removed
	 */
	public DocumentMap removeBySG_SF(String srcGroupId, String srcFileId)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcFileId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the number of matching document maps
	 */
	public int countBySG_SF(String srcGroupId, String srcFileId);

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySG_SFD(String srcGroupId, String srcFolderId)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_SFD(String srcGroupId, String srcFolderId);

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_SFD(
		String srcGroupId, String srcFolderId, boolean useFinderCache);

	/**
	 * Removes the document map where srcGroupId = &#63; and srcFolderId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the document map that was removed
	 */
	public DocumentMap removeBySG_SFD(String srcGroupId, String srcFolderId)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcFolderId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the number of matching document maps
	 */
	public int countBySG_SFD(String srcGroupId, String srcFolderId);

	/**
	 * Returns all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type);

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
	public java.util.List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start,
		int end);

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
	public java.util.List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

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
	public DocumentMap findBySG_DPF_T_First(
			String srcGroupId, long desParentFolderId, int type,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_DPF_T_First(
		String srcGroupId, long desParentFolderId, int type,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap findBySG_DPF_T_Last(
			String srcGroupId, long desParentFolderId, int type,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_DPF_T_Last(
		String srcGroupId, long desParentFolderId, int type,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findBySG_DPF_T_PrevAndNext(
			long documentMapId, String srcGroupId, long desParentFolderId,
			int type,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 */
	public void removeBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type);

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @return the number of matching document maps
	 */
	public int countBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type);

	/**
	 * Returns all the document maps where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId);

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
	public java.util.List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end);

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
	public java.util.List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBydesFileEntryId_First(
			long desFileEntryId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBydesFileEntryId_First(
		long desFileEntryId,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBydesFileEntryId_Last(
			long desFileEntryId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBydesFileEntryId_Last(
		long desFileEntryId,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findBydesFileEntryId_PrevAndNext(
			long documentMapId, long desFileEntryId,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where desFileEntryId = &#63; from the database.
	 *
	 * @param desFileEntryId the des file entry ID
	 */
	public void removeBydesFileEntryId(long desFileEntryId);

	/**
	 * Returns the number of document maps where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @return the number of matching document maps
	 */
	public int countBydesFileEntryId(long desFileEntryId);

	/**
	 * Returns all the document maps where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBydesUrl(String desUrl);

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
	public java.util.List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end);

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
	public java.util.List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBydesUrl_First(
			String desUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBydesUrl_First(
		String desUrl,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBydesUrl_Last(
			String desUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBydesUrl_Last(
		String desUrl,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where desUrl = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findBydesUrl_PrevAndNext(
			long documentMapId, String desUrl,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where desUrl = &#63; from the database.
	 *
	 * @param desUrl the des url
	 */
	public void removeBydesUrl(String desUrl);

	/**
	 * Returns the number of document maps where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @return the number of matching document maps
	 */
	public int countBydesUrl(String desUrl);

	/**
	 * Returns all the document maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBystatus(int status);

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
	public java.util.List<DocumentMap> findBystatus(
		int status, int start, int end);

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
	public java.util.List<DocumentMap> findBystatus(
		int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBystatus(
		int status, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBystatus_First(
			int status,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBystatus_First(
		int status,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBystatus_Last(
			int status,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBystatus_Last(
		int status,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where status = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findBystatus_PrevAndNext(
			long documentMapId, int status,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	public void removeBystatus(int status);

	/**
	 * Returns the number of document maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching document maps
	 */
	public int countBystatus(int status);

	/**
	 * Returns all the document maps where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBysrcName(String srcName);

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
	public java.util.List<DocumentMap> findBysrcName(
		String srcName, int start, int end);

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
	public java.util.List<DocumentMap> findBysrcName(
		String srcName, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBysrcName(
		String srcName, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBysrcName_First(
			String srcName,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBysrcName_First(
		String srcName,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBysrcName_Last(
			String srcName,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBysrcName_Last(
		String srcName,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the document maps before and after the current document map in the ordered set where srcName = &#63;.
	 *
	 * @param documentMapId the primary key of the current document map
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap[] findBysrcName_PrevAndNext(
			long documentMapId, String srcName,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcName = &#63; from the database.
	 *
	 * @param srcName the src name
	 */
	public void removeBysrcName(String srcName);

	/**
	 * Returns the number of document maps where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @return the number of matching document maps
	 */
	public int countBysrcName(String srcName);

	/**
	 * Returns all the document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @return the matching document maps
	 */
	public java.util.List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType);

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
	public java.util.List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end);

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
	public java.util.List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySG_CT_First(
			String srcGroupId, int contentType,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_CT_First(
		String srcGroupId, int contentType,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	public DocumentMap findBySG_CT_Last(
			String srcGroupId, int contentType,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	public DocumentMap fetchBySG_CT_Last(
		String srcGroupId, int contentType,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public DocumentMap[] findBySG_CT_PrevAndNext(
			long documentMapId, String srcGroupId, int contentType,
			com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
				orderByComparator)
		throws NoSuchDocumentMapException;

	/**
	 * Removes all the document maps where srcGroupId = &#63; and contentType = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 */
	public void removeBySG_CT(String srcGroupId, int contentType);

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @return the number of matching document maps
	 */
	public int countBySG_CT(String srcGroupId, int contentType);

	/**
	 * Caches the document map in the entity cache if it is enabled.
	 *
	 * @param documentMap the document map
	 */
	public void cacheResult(DocumentMap documentMap);

	/**
	 * Caches the document maps in the entity cache if it is enabled.
	 *
	 * @param documentMaps the document maps
	 */
	public void cacheResult(java.util.List<DocumentMap> documentMaps);

	/**
	 * Creates a new document map with the primary key. Does not add the document map to the database.
	 *
	 * @param documentMapId the primary key for the new document map
	 * @return the new document map
	 */
	public DocumentMap create(long documentMapId);

	/**
	 * Removes the document map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map that was removed
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap remove(long documentMapId)
		throws NoSuchDocumentMapException;

	public DocumentMap updateImpl(DocumentMap documentMap);

	/**
	 * Returns the document map with the primary key or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	public DocumentMap findByPrimaryKey(long documentMapId)
		throws NoSuchDocumentMapException;

	/**
	 * Returns the document map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map, or <code>null</code> if a document map with the primary key could not be found
	 */
	public DocumentMap fetchByPrimaryKey(long documentMapId);

	/**
	 * Returns all the document maps.
	 *
	 * @return the document maps
	 */
	public java.util.List<DocumentMap> findAll();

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
	public java.util.List<DocumentMap> findAll(int start, int end);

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
	public java.util.List<DocumentMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator);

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
	public java.util.List<DocumentMap> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<DocumentMap>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the document maps from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of document maps.
	 *
	 * @return the number of document maps
	 */
	public int countAll();

}