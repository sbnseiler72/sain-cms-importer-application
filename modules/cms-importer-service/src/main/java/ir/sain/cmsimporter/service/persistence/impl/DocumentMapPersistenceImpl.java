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

package ir.sain.cmsimporter.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.MapUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.uuid.PortalUUIDUtil;

import ir.sain.cmsimporter.exception.NoSuchDocumentMapException;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.impl.DocumentMapImpl;
import ir.sain.cmsimporter.model.impl.DocumentMapModelImpl;
import ir.sain.cmsimporter.service.persistence.DocumentMapPersistence;
import ir.sain.cmsimporter.service.persistence.impl.constants.CIPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the document map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = DocumentMapPersistence.class)
public class DocumentMapPersistenceImpl
	extends BasePersistenceImpl<DocumentMap> implements DocumentMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>DocumentMapUtil</code> to access the document map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		DocumentMapImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindByUuid;
	private FinderPath _finderPathWithoutPaginationFindByUuid;
	private FinderPath _finderPathCountByUuid;

	/**
	 * Returns all the document maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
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
	@Override
	public List<DocumentMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid;
				finderArgs = new Object[] {uuid};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid;
			finderArgs = new Object[] {uuid, start, end, orderByComparator};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!uuid.equals(documentMap.getUuid())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findByUuid_First(
			String uuid, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchByUuid_First(uuid, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchByUuid_First(
		String uuid, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findByUuid_Last(
			String uuid, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchByUuid_Last(uuid, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchByUuid_Last(
		String uuid, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countByUuid(uuid);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findByUuid(
			uuid, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findByUuid_PrevAndNext(
			long documentMapId, String uuid,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		uuid = Objects.toString(uuid, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getByUuid_PrevAndNext(
				session, documentMap, uuid, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getByUuid_PrevAndNext(
				session, documentMap, uuid, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getByUuid_PrevAndNext(
		Session session, DocumentMap documentMap, String uuid,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindUuid = false;

		if (uuid.isEmpty()) {
			sb.append(_FINDER_COLUMN_UUID_UUID_3);
		}
		else {
			bindUuid = true;

			sb.append(_FINDER_COLUMN_UUID_UUID_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindUuid) {
			queryPos.add(uuid);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (DocumentMap documentMap :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching document maps
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_UUID_2 =
		"documentMap.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(documentMap.uuid IS NULL OR documentMap.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByUuid_C;
	private FinderPath _finderPathWithoutPaginationFindByUuid_C;
	private FinderPath _finderPathCountByUuid_C;

	/**
	 * Returns all the document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findByUuid_C(String uuid, long companyId) {
		return findByUuid_C(
			uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return findByUuid_C(uuid, companyId, start, end, null);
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
	@Override
	public List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findByUuid_C(
			uuid, companyId, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid_C;
				finderArgs = new Object[] {uuid, companyId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid_C;
			finderArgs = new Object[] {
				uuid, companyId, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!uuid.equals(documentMap.getUuid()) ||
						(companyId != documentMap.getCompanyId())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(companyId);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchByUuid_C_First(
			uuid, companyId, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findByUuid_C(
			uuid, companyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countByUuid_C(uuid, companyId);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findByUuid_C(
			uuid, companyId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findByUuid_C_PrevAndNext(
			long documentMapId, String uuid, long companyId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		uuid = Objects.toString(uuid, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getByUuid_C_PrevAndNext(
				session, documentMap, uuid, companyId, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getByUuid_C_PrevAndNext(
				session, documentMap, uuid, companyId, orderByComparator,
				false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getByUuid_C_PrevAndNext(
		Session session, DocumentMap documentMap, String uuid, long companyId,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindUuid = false;

		if (uuid.isEmpty()) {
			sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
		}
		else {
			bindUuid = true;

			sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
		}

		sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindUuid) {
			queryPos.add(uuid);
		}

		queryPos.add(companyId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	@Override
	public void removeByUuid_C(String uuid, long companyId) {
		for (DocumentMap documentMap :
				findByUuid_C(
					uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching document maps
	 */
	@Override
	public int countByUuid_C(String uuid, long companyId) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid_C;

		Object[] finderArgs = new Object[] {uuid, companyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(companyId);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_C_UUID_2 =
		"documentMap.uuid = ? AND ";

	private static final String _FINDER_COLUMN_UUID_C_UUID_3 =
		"(documentMap.uuid IS NULL OR documentMap.uuid = '') AND ";

	private static final String _FINDER_COLUMN_UUID_C_COMPANYID_2 =
		"documentMap.companyId = ?";

	private FinderPath _finderPathWithPaginationFindBysrcGroupId;
	private FinderPath _finderPathWithoutPaginationFindBysrcGroupId;
	private FinderPath _finderPathCountBysrcGroupId;

	/**
	 * Returns all the document maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBysrcGroupId(String srcGroupId) {
		return findBysrcGroupId(
			srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end) {

		return findBysrcGroupId(srcGroupId, start, end, null);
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
	@Override
	public List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBysrcGroupId(
			srcGroupId, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBysrcGroupId;
				finderArgs = new Object[] {srcGroupId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBysrcGroupId;
			finderArgs = new Object[] {
				srcGroupId, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcGroupId.equals(documentMap.getSrcGroupId())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBysrcGroupId_First(
			String srcGroupId, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBysrcGroupId_First(
			srcGroupId, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBysrcGroupId_First(
		String srcGroupId, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBysrcGroupId(
			srcGroupId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBysrcGroupId_Last(
			String srcGroupId, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBysrcGroupId_Last(
			srcGroupId, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBysrcGroupId_Last(
		String srcGroupId, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBysrcGroupId(srcGroupId);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBysrcGroupId(
			srcGroupId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBysrcGroupId_PrevAndNext(
			long documentMapId, String srcGroupId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBysrcGroupId_PrevAndNext(
				session, documentMap, srcGroupId, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBysrcGroupId_PrevAndNext(
				session, documentMap, srcGroupId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBysrcGroupId_PrevAndNext(
		Session session, DocumentMap documentMap, String srcGroupId,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	@Override
	public void removeBysrcGroupId(String srcGroupId) {
		for (DocumentMap documentMap :
				findBysrcGroupId(
					srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching document maps
	 */
	@Override
	public int countBysrcGroupId(String srcGroupId) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBysrcGroupId;

		Object[] finderArgs = new Object[] {srcGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SRCGROUPID_SRCGROUPID_2 =
		"documentMap.srcGroupId = ?";

	private static final String _FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '')";

	private FinderPath _finderPathWithPaginationFindBysrcName;
	private FinderPath _finderPathWithoutPaginationFindBysrcName;
	private FinderPath _finderPathCountBysrcName;

	/**
	 * Returns all the document maps where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBysrcName(String srcName) {
		return findBysrcName(
			srcName, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBysrcName(String srcName, int start, int end) {
		return findBysrcName(srcName, start, end, null);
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
	@Override
	public List<DocumentMap> findBysrcName(
		String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBysrcName(srcName, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBysrcName(
		String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcName = Objects.toString(srcName, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBysrcName;
				finderArgs = new Object[] {srcName};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBysrcName;
			finderArgs = new Object[] {srcName, start, end, orderByComparator};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcName.equals(documentMap.getSrcName())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcName = false;

			if (srcName.isEmpty()) {
				sb.append(_FINDER_COLUMN_SRCNAME_SRCNAME_3);
			}
			else {
				bindSrcName = true;

				sb.append(_FINDER_COLUMN_SRCNAME_SRCNAME_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcName) {
					queryPos.add(srcName);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBysrcName_First(
			String srcName, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBysrcName_First(
			srcName, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcName=");
		sb.append(srcName);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBysrcName_First(
		String srcName, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBysrcName(
			srcName, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBysrcName_Last(
			String srcName, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBysrcName_Last(
			srcName, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcName=");
		sb.append(srcName);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBysrcName_Last(
		String srcName, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBysrcName(srcName);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBysrcName(
			srcName, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBysrcName_PrevAndNext(
			long documentMapId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcName = Objects.toString(srcName, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBysrcName_PrevAndNext(
				session, documentMap, srcName, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBysrcName_PrevAndNext(
				session, documentMap, srcName, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBysrcName_PrevAndNext(
		Session session, DocumentMap documentMap, String srcName,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcName = false;

		if (srcName.isEmpty()) {
			sb.append(_FINDER_COLUMN_SRCNAME_SRCNAME_3);
		}
		else {
			bindSrcName = true;

			sb.append(_FINDER_COLUMN_SRCNAME_SRCNAME_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcName) {
			queryPos.add(srcName);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcName = &#63; from the database.
	 *
	 * @param srcName the src name
	 */
	@Override
	public void removeBysrcName(String srcName) {
		for (DocumentMap documentMap :
				findBysrcName(
					srcName, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcName = &#63;.
	 *
	 * @param srcName the src name
	 * @return the number of matching document maps
	 */
	@Override
	public int countBysrcName(String srcName) {
		srcName = Objects.toString(srcName, "");

		FinderPath finderPath = _finderPathCountBysrcName;

		Object[] finderArgs = new Object[] {srcName};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcName = false;

			if (srcName.isEmpty()) {
				sb.append(_FINDER_COLUMN_SRCNAME_SRCNAME_3);
			}
			else {
				bindSrcName = true;

				sb.append(_FINDER_COLUMN_SRCNAME_SRCNAME_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcName) {
					queryPos.add(srcName);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SRCNAME_SRCNAME_2 =
		"documentMap.srcName = ?";

	private static final String _FINDER_COLUMN_SRCNAME_SRCNAME_3 =
		"(documentMap.srcName IS NULL OR documentMap.srcName = '')";

	private FinderPath _finderPathWithPaginationFindBydesUrl;
	private FinderPath _finderPathWithoutPaginationFindBydesUrl;
	private FinderPath _finderPathCountBydesUrl;

	/**
	 * Returns all the document maps where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBydesUrl(String desUrl) {
		return findBydesUrl(desUrl, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBydesUrl(String desUrl, int start, int end) {
		return findBydesUrl(desUrl, start, end, null);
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
	@Override
	public List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBydesUrl(desUrl, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBydesUrl(
		String desUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		desUrl = Objects.toString(desUrl, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBydesUrl;
				finderArgs = new Object[] {desUrl};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBydesUrl;
			finderArgs = new Object[] {desUrl, start, end, orderByComparator};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!desUrl.equals(documentMap.getDesUrl())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindDesUrl = false;

			if (desUrl.isEmpty()) {
				sb.append(_FINDER_COLUMN_DESURL_DESURL_3);
			}
			else {
				bindDesUrl = true;

				sb.append(_FINDER_COLUMN_DESURL_DESURL_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindDesUrl) {
					queryPos.add(desUrl);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBydesUrl_First(
			String desUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBydesUrl_First(
			desUrl, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("desUrl=");
		sb.append(desUrl);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBydesUrl_First(
		String desUrl, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBydesUrl(desUrl, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBydesUrl_Last(
			String desUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBydesUrl_Last(desUrl, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("desUrl=");
		sb.append(desUrl);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBydesUrl_Last(
		String desUrl, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBydesUrl(desUrl);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBydesUrl(
			desUrl, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBydesUrl_PrevAndNext(
			long documentMapId, String desUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		desUrl = Objects.toString(desUrl, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBydesUrl_PrevAndNext(
				session, documentMap, desUrl, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBydesUrl_PrevAndNext(
				session, documentMap, desUrl, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBydesUrl_PrevAndNext(
		Session session, DocumentMap documentMap, String desUrl,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindDesUrl = false;

		if (desUrl.isEmpty()) {
			sb.append(_FINDER_COLUMN_DESURL_DESURL_3);
		}
		else {
			bindDesUrl = true;

			sb.append(_FINDER_COLUMN_DESURL_DESURL_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindDesUrl) {
			queryPos.add(desUrl);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where desUrl = &#63; from the database.
	 *
	 * @param desUrl the des url
	 */
	@Override
	public void removeBydesUrl(String desUrl) {
		for (DocumentMap documentMap :
				findBydesUrl(
					desUrl, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where desUrl = &#63;.
	 *
	 * @param desUrl the des url
	 * @return the number of matching document maps
	 */
	@Override
	public int countBydesUrl(String desUrl) {
		desUrl = Objects.toString(desUrl, "");

		FinderPath finderPath = _finderPathCountBydesUrl;

		Object[] finderArgs = new Object[] {desUrl};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindDesUrl = false;

			if (desUrl.isEmpty()) {
				sb.append(_FINDER_COLUMN_DESURL_DESURL_3);
			}
			else {
				bindDesUrl = true;

				sb.append(_FINDER_COLUMN_DESURL_DESURL_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindDesUrl) {
					queryPos.add(desUrl);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_DESURL_DESURL_2 =
		"documentMap.desUrl = ?";

	private static final String _FINDER_COLUMN_DESURL_DESURL_3 =
		"(documentMap.desUrl IS NULL OR documentMap.desUrl = '')";

	private FinderPath _finderPathWithPaginationFindBydesFileEntryId;
	private FinderPath _finderPathWithoutPaginationFindBydesFileEntryId;
	private FinderPath _finderPathCountBydesFileEntryId;

	/**
	 * Returns all the document maps where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBydesFileEntryId(long desFileEntryId) {
		return findBydesFileEntryId(
			desFileEntryId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end) {

		return findBydesFileEntryId(desFileEntryId, start, end, null);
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
	@Override
	public List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBydesFileEntryId(
			desFileEntryId, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBydesFileEntryId(
		long desFileEntryId, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBydesFileEntryId;
				finderArgs = new Object[] {desFileEntryId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBydesFileEntryId;
			finderArgs = new Object[] {
				desFileEntryId, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (desFileEntryId != documentMap.getDesFileEntryId()) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			sb.append(_FINDER_COLUMN_DESFILEENTRYID_DESFILEENTRYID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desFileEntryId);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBydesFileEntryId_First(
			long desFileEntryId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBydesFileEntryId_First(
			desFileEntryId, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("desFileEntryId=");
		sb.append(desFileEntryId);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBydesFileEntryId_First(
		long desFileEntryId, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBydesFileEntryId(
			desFileEntryId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBydesFileEntryId_Last(
			long desFileEntryId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBydesFileEntryId_Last(
			desFileEntryId, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("desFileEntryId=");
		sb.append(desFileEntryId);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBydesFileEntryId_Last(
		long desFileEntryId, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBydesFileEntryId(desFileEntryId);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBydesFileEntryId(
			desFileEntryId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBydesFileEntryId_PrevAndNext(
			long documentMapId, long desFileEntryId,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBydesFileEntryId_PrevAndNext(
				session, documentMap, desFileEntryId, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBydesFileEntryId_PrevAndNext(
				session, documentMap, desFileEntryId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBydesFileEntryId_PrevAndNext(
		Session session, DocumentMap documentMap, long desFileEntryId,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		sb.append(_FINDER_COLUMN_DESFILEENTRYID_DESFILEENTRYID_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(desFileEntryId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where desFileEntryId = &#63; from the database.
	 *
	 * @param desFileEntryId the des file entry ID
	 */
	@Override
	public void removeBydesFileEntryId(long desFileEntryId) {
		for (DocumentMap documentMap :
				findBydesFileEntryId(
					desFileEntryId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where desFileEntryId = &#63;.
	 *
	 * @param desFileEntryId the des file entry ID
	 * @return the number of matching document maps
	 */
	@Override
	public int countBydesFileEntryId(long desFileEntryId) {
		FinderPath finderPath = _finderPathCountBydesFileEntryId;

		Object[] finderArgs = new Object[] {desFileEntryId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			sb.append(_FINDER_COLUMN_DESFILEENTRYID_DESFILEENTRYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desFileEntryId);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_DESFILEENTRYID_DESFILEENTRYID_2 =
		"documentMap.desFileEntryId = ?";

	private FinderPath _finderPathWithPaginationFindBySU;
	private FinderPath _finderPathWithoutPaginationFindBySU;
	private FinderPath _finderPathCountBySU;

	/**
	 * Returns all the document maps where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySU(String srcUrl) {
		return findBySU(srcUrl, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBySU(String srcUrl, int start, int end) {
		return findBySU(srcUrl, start, end, null);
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
	@Override
	public List<DocumentMap> findBySU(
		String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySU(srcUrl, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBySU(
		String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcUrl = Objects.toString(srcUrl, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySU;
				finderArgs = new Object[] {srcUrl};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySU;
			finderArgs = new Object[] {srcUrl, start, end, orderByComparator};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcUrl.equals(documentMap.getSrcUrl())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcUrl = false;

			if (srcUrl.isEmpty()) {
				sb.append(_FINDER_COLUMN_SU_SRCURL_3);
			}
			else {
				bindSrcUrl = true;

				sb.append(_FINDER_COLUMN_SU_SRCURL_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcUrl) {
					queryPos.add(srcUrl);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBySU_First(
			String srcUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySU_First(srcUrl, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcUrl=");
		sb.append(srcUrl);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySU_First(
		String srcUrl, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySU(srcUrl, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBySU_Last(
			String srcUrl, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySU_Last(srcUrl, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcUrl=");
		sb.append(srcUrl);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySU_Last(
		String srcUrl, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySU(srcUrl);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySU(
			srcUrl, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySU_PrevAndNext(
			long documentMapId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcUrl = Objects.toString(srcUrl, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySU_PrevAndNext(
				session, documentMap, srcUrl, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBySU_PrevAndNext(
				session, documentMap, srcUrl, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySU_PrevAndNext(
		Session session, DocumentMap documentMap, String srcUrl,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcUrl = false;

		if (srcUrl.isEmpty()) {
			sb.append(_FINDER_COLUMN_SU_SRCURL_3);
		}
		else {
			bindSrcUrl = true;

			sb.append(_FINDER_COLUMN_SU_SRCURL_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcUrl) {
			queryPos.add(srcUrl);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcUrl = &#63; from the database.
	 *
	 * @param srcUrl the src url
	 */
	@Override
	public void removeBySU(String srcUrl) {
		for (DocumentMap documentMap :
				findBySU(srcUrl, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcUrl = &#63;.
	 *
	 * @param srcUrl the src url
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySU(String srcUrl) {
		srcUrl = Objects.toString(srcUrl, "");

		FinderPath finderPath = _finderPathCountBySU;

		Object[] finderArgs = new Object[] {srcUrl};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcUrl = false;

			if (srcUrl.isEmpty()) {
				sb.append(_FINDER_COLUMN_SU_SRCURL_3);
			}
			else {
				bindSrcUrl = true;

				sb.append(_FINDER_COLUMN_SU_SRCURL_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcUrl) {
					queryPos.add(srcUrl);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SU_SRCURL_2 =
		"documentMap.srcUrl = ?";

	private static final String _FINDER_COLUMN_SU_SRCURL_3 =
		"(documentMap.srcUrl IS NULL OR documentMap.srcUrl = '')";

	private FinderPath _finderPathWithPaginationFindBystatus;
	private FinderPath _finderPathWithoutPaginationFindBystatus;
	private FinderPath _finderPathCountBystatus;

	/**
	 * Returns all the document maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBystatus(int status) {
		return findBystatus(status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBystatus(int status, int start, int end) {
		return findBystatus(status, start, end, null);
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
	@Override
	public List<DocumentMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBystatus(status, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBystatus;
				finderArgs = new Object[] {status};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBystatus;
			finderArgs = new Object[] {status, start, end, orderByComparator};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (status != documentMap.getStatus()) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			sb.append(_FINDER_COLUMN_STATUS_STATUS_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(status);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBystatus_First(
			int status, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBystatus_First(
			status, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBystatus_First(
		int status, OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBystatus(status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBystatus_Last(
			int status, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBystatus_Last(status, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBystatus_Last(
		int status, OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBystatus(status);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBystatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBystatus_PrevAndNext(
			long documentMapId, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBystatus_PrevAndNext(
				session, documentMap, status, orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBystatus_PrevAndNext(
				session, documentMap, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBystatus_PrevAndNext(
		Session session, DocumentMap documentMap, int status,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		sb.append(_FINDER_COLUMN_STATUS_STATUS_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(status);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBystatus(int status) {
		for (DocumentMap documentMap :
				findBystatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching document maps
	 */
	@Override
	public int countBystatus(int status) {
		FinderPath finderPath = _finderPathCountBystatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			sb.append(_FINDER_COLUMN_STATUS_STATUS_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(status);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_STATUS_STATUS_2 =
		"documentMap.status = ?";

	private FinderPath _finderPathFetchBySG_SFD;
	private FinderPath _finderPathCountBySG_SFD;

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBySG_SFD(String srcGroupId, String srcFolderId)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_SFD(srcGroupId, srcFolderId);

		if (documentMap == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("srcGroupId=");
			sb.append(srcGroupId);

			sb.append(", srcFolderId=");
			sb.append(srcFolderId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchDocumentMapException(sb.toString());
		}

		return documentMap;
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_SFD(String srcGroupId, String srcFolderId) {
		return fetchBySG_SFD(srcGroupId, srcFolderId, true);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFolderId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_SFD(
		String srcGroupId, String srcFolderId, boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcFolderId = Objects.toString(srcFolderId, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {srcGroupId, srcFolderId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBySG_SFD, finderArgs, this);
		}

		if (result instanceof DocumentMap) {
			DocumentMap documentMap = (DocumentMap)result;

			if (!Objects.equals(srcGroupId, documentMap.getSrcGroupId()) ||
				!Objects.equals(srcFolderId, documentMap.getSrcFolderId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SFD_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SFD_SRCGROUPID_2);
			}

			boolean bindSrcFolderId = false;

			if (srcFolderId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SFD_SRCFOLDERID_3);
			}
			else {
				bindSrcFolderId = true;

				sb.append(_FINDER_COLUMN_SG_SFD_SRCFOLDERID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindSrcFolderId) {
					queryPos.add(srcFolderId);
				}

				List<DocumentMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBySG_SFD, finderArgs, list);
					}
				}
				else {
					DocumentMap documentMap = list.get(0);

					result = documentMap;

					cacheResult(documentMap);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (DocumentMap)result;
		}
	}

	/**
	 * Removes the document map where srcGroupId = &#63; and srcFolderId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the document map that was removed
	 */
	@Override
	public DocumentMap removeBySG_SFD(String srcGroupId, String srcFolderId)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = findBySG_SFD(srcGroupId, srcFolderId);

		return remove(documentMap);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcFolderId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFolderId the src folder ID
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySG_SFD(String srcGroupId, String srcFolderId) {
		srcGroupId = Objects.toString(srcGroupId, "");
		srcFolderId = Objects.toString(srcFolderId, "");

		FinderPath finderPath = _finderPathCountBySG_SFD;

		Object[] finderArgs = new Object[] {srcGroupId, srcFolderId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SFD_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SFD_SRCGROUPID_2);
			}

			boolean bindSrcFolderId = false;

			if (srcFolderId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SFD_SRCFOLDERID_3);
			}
			else {
				bindSrcFolderId = true;

				sb.append(_FINDER_COLUMN_SG_SFD_SRCFOLDERID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindSrcFolderId) {
					queryPos.add(srcFolderId);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_SFD_SRCGROUPID_2 =
		"documentMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SFD_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SFD_SRCFOLDERID_2 =
		"documentMap.srcFolderId = ?";

	private static final String _FINDER_COLUMN_SG_SFD_SRCFOLDERID_3 =
		"(documentMap.srcFolderId IS NULL OR documentMap.srcFolderId = '')";

	private FinderPath _finderPathFetchBySG_SF;
	private FinderPath _finderPathCountBySG_SF;

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the matching document map
	 * @throws NoSuchDocumentMapException if a matching document map could not be found
	 */
	@Override
	public DocumentMap findBySG_SF(String srcGroupId, String srcFileId)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_SF(srcGroupId, srcFileId);

		if (documentMap == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("srcGroupId=");
			sb.append(srcGroupId);

			sb.append(", srcFileId=");
			sb.append(srcFileId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchDocumentMapException(sb.toString());
		}

		return documentMap;
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_SF(String srcGroupId, String srcFileId) {
		return fetchBySG_SF(srcGroupId, srcFileId, true);
	}

	/**
	 * Returns the document map where srcGroupId = &#63; and srcFileId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_SF(
		String srcGroupId, String srcFileId, boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcFileId = Objects.toString(srcFileId, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {srcGroupId, srcFileId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBySG_SF, finderArgs, this);
		}

		if (result instanceof DocumentMap) {
			DocumentMap documentMap = (DocumentMap)result;

			if (!Objects.equals(srcGroupId, documentMap.getSrcGroupId()) ||
				!Objects.equals(srcFileId, documentMap.getSrcFileId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SF_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SF_SRCGROUPID_2);
			}

			boolean bindSrcFileId = false;

			if (srcFileId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SF_SRCFILEID_3);
			}
			else {
				bindSrcFileId = true;

				sb.append(_FINDER_COLUMN_SG_SF_SRCFILEID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindSrcFileId) {
					queryPos.add(srcFileId);
				}

				List<DocumentMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBySG_SF, finderArgs, list);
					}
				}
				else {
					DocumentMap documentMap = list.get(0);

					result = documentMap;

					cacheResult(documentMap);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (DocumentMap)result;
		}
	}

	/**
	 * Removes the document map where srcGroupId = &#63; and srcFileId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the document map that was removed
	 */
	@Override
	public DocumentMap removeBySG_SF(String srcGroupId, String srcFileId)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = findBySG_SF(srcGroupId, srcFileId);

		return remove(documentMap);
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcFileId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcFileId the src file ID
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySG_SF(String srcGroupId, String srcFileId) {
		srcGroupId = Objects.toString(srcGroupId, "");
		srcFileId = Objects.toString(srcFileId, "");

		FinderPath finderPath = _finderPathCountBySG_SF;

		Object[] finderArgs = new Object[] {srcGroupId, srcFileId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SF_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SF_SRCGROUPID_2);
			}

			boolean bindSrcFileId = false;

			if (srcFileId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SF_SRCFILEID_3);
			}
			else {
				bindSrcFileId = true;

				sb.append(_FINDER_COLUMN_SG_SF_SRCFILEID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindSrcFileId) {
					queryPos.add(srcFileId);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_SF_SRCGROUPID_2 =
		"documentMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SF_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SF_SRCFILEID_2 =
		"documentMap.srcFileId = ?";

	private static final String _FINDER_COLUMN_SG_SF_SRCFILEID_3 =
		"(documentMap.srcFileId IS NULL OR documentMap.srcFileId = '')";

	private FinderPath _finderPathWithPaginationFindBySG_CT;
	private FinderPath _finderPathWithoutPaginationFindBySG_CT;
	private FinderPath _finderPathCountBySG_CT;

	/**
	 * Returns all the document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySG_CT(String srcGroupId, int contentType) {
		return findBySG_CT(
			srcGroupId, contentType, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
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
	@Override
	public List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end) {

		return findBySG_CT(srcGroupId, contentType, start, end, null);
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
	@Override
	public List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySG_CT(
			srcGroupId, contentType, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBySG_CT(
		String srcGroupId, int contentType, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_CT;
				finderArgs = new Object[] {srcGroupId, contentType};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_CT;
			finderArgs = new Object[] {
				srcGroupId, contentType, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcGroupId.equals(documentMap.getSrcGroupId()) ||
						(contentType != documentMap.getContentType())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_CT_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_CT_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_CT_CONTENTTYPE_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(contentType);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findBySG_CT_First(
			String srcGroupId, int contentType,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_CT_First(
			srcGroupId, contentType, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", contentType=");
		sb.append(contentType);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_CT_First(
		String srcGroupId, int contentType,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySG_CT(
			srcGroupId, contentType, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findBySG_CT_Last(
			String srcGroupId, int contentType,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_CT_Last(
			srcGroupId, contentType, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", contentType=");
		sb.append(contentType);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_CT_Last(
		String srcGroupId, int contentType,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySG_CT(srcGroupId, contentType);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySG_CT(
			srcGroupId, contentType, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySG_CT_PrevAndNext(
			long documentMapId, String srcGroupId, int contentType,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySG_CT_PrevAndNext(
				session, documentMap, srcGroupId, contentType,
				orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBySG_CT_PrevAndNext(
				session, documentMap, srcGroupId, contentType,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySG_CT_PrevAndNext(
		Session session, DocumentMap documentMap, String srcGroupId,
		int contentType, OrderByComparator<DocumentMap> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_CT_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_CT_SRCGROUPID_2);
		}

		sb.append(_FINDER_COLUMN_SG_CT_CONTENTTYPE_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		queryPos.add(contentType);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and contentType = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 */
	@Override
	public void removeBySG_CT(String srcGroupId, int contentType) {
		for (DocumentMap documentMap :
				findBySG_CT(
					srcGroupId, contentType, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and contentType = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param contentType the content type
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySG_CT(String srcGroupId, int contentType) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySG_CT;

		Object[] finderArgs = new Object[] {srcGroupId, contentType};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_CT_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_CT_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_CT_CONTENTTYPE_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(contentType);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_CT_SRCGROUPID_2 =
		"documentMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_CT_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_CT_CONTENTTYPE_2 =
		"documentMap.contentType = ?";

	private FinderPath _finderPathWithPaginationFindBySG_SU;
	private FinderPath _finderPathWithoutPaginationFindBySG_SU;
	private FinderPath _finderPathCountBySG_SU;

	/**
	 * Returns all the document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySG_SU(String srcGroupId, String srcUrl) {
		return findBySG_SU(
			srcGroupId, srcUrl, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end) {

		return findBySG_SU(srcGroupId, srcUrl, start, end, null);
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
	@Override
	public List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySG_SU(
			srcGroupId, srcUrl, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBySG_SU(
		String srcGroupId, String srcUrl, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcUrl = Objects.toString(srcUrl, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_SU;
				finderArgs = new Object[] {srcGroupId, srcUrl};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_SU;
			finderArgs = new Object[] {
				srcGroupId, srcUrl, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcGroupId.equals(documentMap.getSrcGroupId()) ||
						!srcUrl.equals(documentMap.getSrcUrl())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SU_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SU_SRCGROUPID_2);
			}

			boolean bindSrcUrl = false;

			if (srcUrl.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SU_SRCURL_3);
			}
			else {
				bindSrcUrl = true;

				sb.append(_FINDER_COLUMN_SG_SU_SRCURL_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindSrcUrl) {
					queryPos.add(srcUrl);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findBySG_SU_First(
			String srcGroupId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_SU_First(
			srcGroupId, srcUrl, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcUrl=");
		sb.append(srcUrl);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_SU_First(
		String srcGroupId, String srcUrl,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySG_SU(
			srcGroupId, srcUrl, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findBySG_SU_Last(
			String srcGroupId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_SU_Last(
			srcGroupId, srcUrl, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcUrl=");
		sb.append(srcUrl);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySG_SU_Last(
		String srcGroupId, String srcUrl,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySG_SU(srcGroupId, srcUrl);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySG_SU(
			srcGroupId, srcUrl, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySG_SU_PrevAndNext(
			long documentMapId, String srcGroupId, String srcUrl,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcUrl = Objects.toString(srcUrl, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySG_SU_PrevAndNext(
				session, documentMap, srcGroupId, srcUrl, orderByComparator,
				true);

			array[1] = documentMap;

			array[2] = getBySG_SU_PrevAndNext(
				session, documentMap, srcGroupId, srcUrl, orderByComparator,
				false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySG_SU_PrevAndNext(
		Session session, DocumentMap documentMap, String srcGroupId,
		String srcUrl, OrderByComparator<DocumentMap> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_SU_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_SU_SRCGROUPID_2);
		}

		boolean bindSrcUrl = false;

		if (srcUrl.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_SU_SRCURL_3);
		}
		else {
			bindSrcUrl = true;

			sb.append(_FINDER_COLUMN_SG_SU_SRCURL_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (bindSrcUrl) {
			queryPos.add(srcUrl);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and srcUrl = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 */
	@Override
	public void removeBySG_SU(String srcGroupId, String srcUrl) {
		for (DocumentMap documentMap :
				findBySG_SU(
					srcGroupId, srcUrl, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and srcUrl = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcUrl the src url
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySG_SU(String srcGroupId, String srcUrl) {
		srcGroupId = Objects.toString(srcGroupId, "");
		srcUrl = Objects.toString(srcUrl, "");

		FinderPath finderPath = _finderPathCountBySG_SU;

		Object[] finderArgs = new Object[] {srcGroupId, srcUrl};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SU_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SU_SRCGROUPID_2);
			}

			boolean bindSrcUrl = false;

			if (srcUrl.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SU_SRCURL_3);
			}
			else {
				bindSrcUrl = true;

				sb.append(_FINDER_COLUMN_SG_SU_SRCURL_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				if (bindSrcUrl) {
					queryPos.add(srcUrl);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_SU_SRCGROUPID_2 =
		"documentMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SU_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SU_SRCURL_2 =
		"documentMap.srcUrl = ?";

	private static final String _FINDER_COLUMN_SG_SU_SRCURL_3 =
		"(documentMap.srcUrl IS NULL OR documentMap.srcUrl = '')";

	private FinderPath _finderPathWithPaginationFindBySF_SN;
	private FinderPath _finderPathWithoutPaginationFindBySF_SN;
	private FinderPath _finderPathCountBySF_SN;

	/**
	 * Returns all the document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySF_SN(String srcFolderId, String srcName) {
		return findBySF_SN(
			srcFolderId, srcName, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end) {

		return findBySF_SN(srcFolderId, srcName, start, end, null);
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
	@Override
	public List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySF_SN(
			srcFolderId, srcName, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBySF_SN(
		String srcFolderId, String srcName, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcFolderId = Objects.toString(srcFolderId, "");
		srcName = Objects.toString(srcName, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySF_SN;
				finderArgs = new Object[] {srcFolderId, srcName};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySF_SN;
			finderArgs = new Object[] {
				srcFolderId, srcName, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcFolderId.equals(documentMap.getSrcFolderId()) ||
						!srcName.equals(documentMap.getSrcName())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcFolderId = false;

			if (srcFolderId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SF_SN_SRCFOLDERID_3);
			}
			else {
				bindSrcFolderId = true;

				sb.append(_FINDER_COLUMN_SF_SN_SRCFOLDERID_2);
			}

			boolean bindSrcName = false;

			if (srcName.isEmpty()) {
				sb.append(_FINDER_COLUMN_SF_SN_SRCNAME_3);
			}
			else {
				bindSrcName = true;

				sb.append(_FINDER_COLUMN_SF_SN_SRCNAME_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcFolderId) {
					queryPos.add(srcFolderId);
				}

				if (bindSrcName) {
					queryPos.add(srcName);
				}

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findBySF_SN_First(
			String srcFolderId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySF_SN_First(
			srcFolderId, srcName, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcFolderId=");
		sb.append(srcFolderId);

		sb.append(", srcName=");
		sb.append(srcName);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySF_SN_First(
		String srcFolderId, String srcName,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySF_SN(
			srcFolderId, srcName, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findBySF_SN_Last(
			String srcFolderId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySF_SN_Last(
			srcFolderId, srcName, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcFolderId=");
		sb.append(srcFolderId);

		sb.append(", srcName=");
		sb.append(srcName);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySF_SN_Last(
		String srcFolderId, String srcName,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySF_SN(srcFolderId, srcName);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySF_SN(
			srcFolderId, srcName, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySF_SN_PrevAndNext(
			long documentMapId, String srcFolderId, String srcName,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcFolderId = Objects.toString(srcFolderId, "");
		srcName = Objects.toString(srcName, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySF_SN_PrevAndNext(
				session, documentMap, srcFolderId, srcName, orderByComparator,
				true);

			array[1] = documentMap;

			array[2] = getBySF_SN_PrevAndNext(
				session, documentMap, srcFolderId, srcName, orderByComparator,
				false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySF_SN_PrevAndNext(
		Session session, DocumentMap documentMap, String srcFolderId,
		String srcName, OrderByComparator<DocumentMap> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcFolderId = false;

		if (srcFolderId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SF_SN_SRCFOLDERID_3);
		}
		else {
			bindSrcFolderId = true;

			sb.append(_FINDER_COLUMN_SF_SN_SRCFOLDERID_2);
		}

		boolean bindSrcName = false;

		if (srcName.isEmpty()) {
			sb.append(_FINDER_COLUMN_SF_SN_SRCNAME_3);
		}
		else {
			bindSrcName = true;

			sb.append(_FINDER_COLUMN_SF_SN_SRCNAME_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcFolderId) {
			queryPos.add(srcFolderId);
		}

		if (bindSrcName) {
			queryPos.add(srcName);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcFolderId = &#63; and srcName = &#63; from the database.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 */
	@Override
	public void removeBySF_SN(String srcFolderId, String srcName) {
		for (DocumentMap documentMap :
				findBySF_SN(
					srcFolderId, srcName, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcFolderId = &#63; and srcName = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param srcName the src name
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySF_SN(String srcFolderId, String srcName) {
		srcFolderId = Objects.toString(srcFolderId, "");
		srcName = Objects.toString(srcName, "");

		FinderPath finderPath = _finderPathCountBySF_SN;

		Object[] finderArgs = new Object[] {srcFolderId, srcName};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcFolderId = false;

			if (srcFolderId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SF_SN_SRCFOLDERID_3);
			}
			else {
				bindSrcFolderId = true;

				sb.append(_FINDER_COLUMN_SF_SN_SRCFOLDERID_2);
			}

			boolean bindSrcName = false;

			if (srcName.isEmpty()) {
				sb.append(_FINDER_COLUMN_SF_SN_SRCNAME_3);
			}
			else {
				bindSrcName = true;

				sb.append(_FINDER_COLUMN_SF_SN_SRCNAME_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcFolderId) {
					queryPos.add(srcFolderId);
				}

				if (bindSrcName) {
					queryPos.add(srcName);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SF_SN_SRCFOLDERID_2 =
		"documentMap.srcFolderId = ? AND ";

	private static final String _FINDER_COLUMN_SF_SN_SRCFOLDERID_3 =
		"(documentMap.srcFolderId IS NULL OR documentMap.srcFolderId = '') AND ";

	private static final String _FINDER_COLUMN_SF_SN_SRCNAME_2 =
		"documentMap.srcName = ?";

	private static final String _FINDER_COLUMN_SF_SN_SRCNAME_3 =
		"(documentMap.srcName IS NULL OR documentMap.srcName = '')";

	private FinderPath _finderPathWithPaginationFindBySF_T;
	private FinderPath _finderPathWithoutPaginationFindBySF_T;
	private FinderPath _finderPathCountBySF_T;

	/**
	 * Returns all the document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySF_T(String srcFolderId, int type) {
		return findBySF_T(
			srcFolderId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end) {

		return findBySF_T(srcFolderId, type, start, end, null);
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
	@Override
	public List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySF_T(
			srcFolderId, type, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBySF_T(
		String srcFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcFolderId = Objects.toString(srcFolderId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySF_T;
				finderArgs = new Object[] {srcFolderId, type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySF_T;
			finderArgs = new Object[] {
				srcFolderId, type, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcFolderId.equals(documentMap.getSrcFolderId()) ||
						(type != documentMap.getType())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcFolderId = false;

			if (srcFolderId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SF_T_SRCFOLDERID_3);
			}
			else {
				bindSrcFolderId = true;

				sb.append(_FINDER_COLUMN_SF_T_SRCFOLDERID_2);
			}

			sb.append(_FINDER_COLUMN_SF_T_TYPE_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcFolderId) {
					queryPos.add(srcFolderId);
				}

				queryPos.add(type);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findBySF_T_First(
			String srcFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySF_T_First(
			srcFolderId, type, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcFolderId=");
		sb.append(srcFolderId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the first document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySF_T_First(
		String srcFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySF_T(
			srcFolderId, type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findBySF_T_Last(
			String srcFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySF_T_Last(
			srcFolderId, type, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcFolderId=");
		sb.append(srcFolderId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
	}

	/**
	 * Returns the last document map in the ordered set where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching document map, or <code>null</code> if a matching document map could not be found
	 */
	@Override
	public DocumentMap fetchBySF_T_Last(
		String srcFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySF_T(srcFolderId, type);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySF_T(
			srcFolderId, type, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySF_T_PrevAndNext(
			long documentMapId, String srcFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcFolderId = Objects.toString(srcFolderId, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySF_T_PrevAndNext(
				session, documentMap, srcFolderId, type, orderByComparator,
				true);

			array[1] = documentMap;

			array[2] = getBySF_T_PrevAndNext(
				session, documentMap, srcFolderId, type, orderByComparator,
				false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySF_T_PrevAndNext(
		Session session, DocumentMap documentMap, String srcFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcFolderId = false;

		if (srcFolderId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SF_T_SRCFOLDERID_3);
		}
		else {
			bindSrcFolderId = true;

			sb.append(_FINDER_COLUMN_SF_T_SRCFOLDERID_2);
		}

		sb.append(_FINDER_COLUMN_SF_T_TYPE_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcFolderId) {
			queryPos.add(srcFolderId);
		}

		queryPos.add(type);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcFolderId = &#63; and type = &#63; from the database.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 */
	@Override
	public void removeBySF_T(String srcFolderId, int type) {
		for (DocumentMap documentMap :
				findBySF_T(
					srcFolderId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcFolderId = &#63; and type = &#63;.
	 *
	 * @param srcFolderId the src folder ID
	 * @param type the type
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySF_T(String srcFolderId, int type) {
		srcFolderId = Objects.toString(srcFolderId, "");

		FinderPath finderPath = _finderPathCountBySF_T;

		Object[] finderArgs = new Object[] {srcFolderId, type};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcFolderId = false;

			if (srcFolderId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SF_T_SRCFOLDERID_3);
			}
			else {
				bindSrcFolderId = true;

				sb.append(_FINDER_COLUMN_SF_T_SRCFOLDERID_2);
			}

			sb.append(_FINDER_COLUMN_SF_T_TYPE_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcFolderId) {
					queryPos.add(srcFolderId);
				}

				queryPos.add(type);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SF_T_SRCFOLDERID_2 =
		"documentMap.srcFolderId = ? AND ";

	private static final String _FINDER_COLUMN_SF_T_SRCFOLDERID_3 =
		"(documentMap.srcFolderId IS NULL OR documentMap.srcFolderId = '') AND ";

	private static final String _FINDER_COLUMN_SF_T_TYPE_2 =
		"documentMap.type = ?";

	private FinderPath _finderPathWithPaginationFindBySG_DPF_T;
	private FinderPath _finderPathWithoutPaginationFindBySG_DPF_T;
	private FinderPath _finderPathCountBySG_DPF_T;

	/**
	 * Returns all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type) {

		return findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, QueryUtil.ALL_POS,
			QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start,
		int end) {

		return findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, start, end, null);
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
	@Override
	public List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, start, end, orderByComparator,
			true);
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
	@Override
	public List<DocumentMap> findBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_DPF_T;
				finderArgs = new Object[] {srcGroupId, desParentFolderId, type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_DPF_T;
			finderArgs = new Object[] {
				srcGroupId, desParentFolderId, type, start, end,
				orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcGroupId.equals(documentMap.getSrcGroupId()) ||
						(desParentFolderId !=
							documentMap.getDesParentFolderId()) ||
						(type != documentMap.getType())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					5 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(5);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_DPF_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_DPF_T_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_DPF_T_DESPARENTFOLDERID_2);

			sb.append(_FINDER_COLUMN_SG_DPF_T_TYPE_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(desParentFolderId);

				queryPos.add(type);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findBySG_DPF_T_First(
			String srcGroupId, long desParentFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_DPF_T_First(
			srcGroupId, desParentFolderId, type, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", desParentFolderId=");
		sb.append(desParentFolderId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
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
	@Override
	public DocumentMap fetchBySG_DPF_T_First(
		String srcGroupId, long desParentFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findBySG_DPF_T_Last(
			String srcGroupId, long desParentFolderId, int type,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_DPF_T_Last(
			srcGroupId, desParentFolderId, type, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", desParentFolderId=");
		sb.append(desParentFolderId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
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
	@Override
	public DocumentMap fetchBySG_DPF_T_Last(
		String srcGroupId, long desParentFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySG_DPF_T(srcGroupId, desParentFolderId, type);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySG_DPF_T(
			srcGroupId, desParentFolderId, type, count - 1, count,
			orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySG_DPF_T_PrevAndNext(
			long documentMapId, String srcGroupId, long desParentFolderId,
			int type, OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySG_DPF_T_PrevAndNext(
				session, documentMap, srcGroupId, desParentFolderId, type,
				orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBySG_DPF_T_PrevAndNext(
				session, documentMap, srcGroupId, desParentFolderId, type,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySG_DPF_T_PrevAndNext(
		Session session, DocumentMap documentMap, String srcGroupId,
		long desParentFolderId, int type,
		OrderByComparator<DocumentMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				6 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(5);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_DPF_T_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_DPF_T_SRCGROUPID_2);
		}

		sb.append(_FINDER_COLUMN_SG_DPF_T_DESPARENTFOLDERID_2);

		sb.append(_FINDER_COLUMN_SG_DPF_T_TYPE_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		queryPos.add(desParentFolderId);

		queryPos.add(type);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 */
	@Override
	public void removeBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type) {

		for (DocumentMap documentMap :
				findBySG_DPF_T(
					srcGroupId, desParentFolderId, type, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and desParentFolderId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param desParentFolderId the des parent folder ID
	 * @param type the type
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySG_DPF_T(
		String srcGroupId, long desParentFolderId, int type) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySG_DPF_T;

		Object[] finderArgs = new Object[] {
			srcGroupId, desParentFolderId, type
		};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_DPF_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_DPF_T_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_DPF_T_DESPARENTFOLDERID_2);

			sb.append(_FINDER_COLUMN_SG_DPF_T_TYPE_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(desParentFolderId);

				queryPos.add(type);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_DPF_T_SRCGROUPID_2 =
		"documentMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_DPF_T_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_DPF_T_DESPARENTFOLDERID_2 =
		"documentMap.desParentFolderId = ? AND ";

	private static final String _FINDER_COLUMN_SG_DPF_T_TYPE_2 =
		"documentMap.type = ?";

	private FinderPath _finderPathWithPaginationFindBySG_T_S;
	private FinderPath _finderPathWithoutPaginationFindBySG_T_S;
	private FinderPath _finderPathCountBySG_T_S;

	/**
	 * Returns all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @return the matching document maps
	 */
	@Override
	public List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status) {

		return findBySG_T_S(
			srcGroupId, type, status, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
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
	@Override
	public List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end) {

		return findBySG_T_S(srcGroupId, type, status, start, end, null);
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
	@Override
	public List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator) {

		return findBySG_T_S(
			srcGroupId, type, status, start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findBySG_T_S(
		String srcGroupId, int type, int status, int start, int end,
		OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_T_S;
				finderArgs = new Object[] {srcGroupId, type, status};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_T_S;
			finderArgs = new Object[] {
				srcGroupId, type, status, start, end, orderByComparator
			};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (DocumentMap documentMap : list) {
					if (!srcGroupId.equals(documentMap.getSrcGroupId()) ||
						(type != documentMap.getType()) ||
						(status != documentMap.getStatus())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					5 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(5);
			}

			sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_T_S_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_T_S_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_T_S_TYPE_2);

			sb.append(_FINDER_COLUMN_SG_T_S_STATUS_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(type);

				queryPos.add(status);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public DocumentMap findBySG_T_S_First(
			String srcGroupId, int type, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_T_S_First(
			srcGroupId, type, status, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", type=");
		sb.append(type);

		sb.append(", status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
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
	@Override
	public DocumentMap fetchBySG_T_S_First(
		String srcGroupId, int type, int status,
		OrderByComparator<DocumentMap> orderByComparator) {

		List<DocumentMap> list = findBySG_T_S(
			srcGroupId, type, status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap findBySG_T_S_Last(
			String srcGroupId, int type, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchBySG_T_S_Last(
			srcGroupId, type, status, orderByComparator);

		if (documentMap != null) {
			return documentMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", type=");
		sb.append(type);

		sb.append(", status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchDocumentMapException(sb.toString());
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
	@Override
	public DocumentMap fetchBySG_T_S_Last(
		String srcGroupId, int type, int status,
		OrderByComparator<DocumentMap> orderByComparator) {

		int count = countBySG_T_S(srcGroupId, type, status);

		if (count == 0) {
			return null;
		}

		List<DocumentMap> list = findBySG_T_S(
			srcGroupId, type, status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public DocumentMap[] findBySG_T_S_PrevAndNext(
			long documentMapId, String srcGroupId, int type, int status,
			OrderByComparator<DocumentMap> orderByComparator)
		throws NoSuchDocumentMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		DocumentMap documentMap = findByPrimaryKey(documentMapId);

		Session session = null;

		try {
			session = openSession();

			DocumentMap[] array = new DocumentMapImpl[3];

			array[0] = getBySG_T_S_PrevAndNext(
				session, documentMap, srcGroupId, type, status,
				orderByComparator, true);

			array[1] = documentMap;

			array[2] = getBySG_T_S_PrevAndNext(
				session, documentMap, srcGroupId, type, status,
				orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected DocumentMap getBySG_T_S_PrevAndNext(
		Session session, DocumentMap documentMap, String srcGroupId, int type,
		int status, OrderByComparator<DocumentMap> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				6 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(5);
		}

		sb.append(_SQL_SELECT_DOCUMENTMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_T_S_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_T_S_SRCGROUPID_2);
		}

		sb.append(_FINDER_COLUMN_SG_T_S_TYPE_2);

		sb.append(_FINDER_COLUMN_SG_T_S_STATUS_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(DocumentMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		queryPos.add(type);

		queryPos.add(status);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(documentMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<DocumentMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the document maps where srcGroupId = &#63; and type = &#63; and status = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 */
	@Override
	public void removeBySG_T_S(String srcGroupId, int type, int status) {
		for (DocumentMap documentMap :
				findBySG_T_S(
					srcGroupId, type, status, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps where srcGroupId = &#63; and type = &#63; and status = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param status the status
	 * @return the number of matching document maps
	 */
	@Override
	public int countBySG_T_S(String srcGroupId, int type, int status) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySG_T_S;

		Object[] finderArgs = new Object[] {srcGroupId, type, status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_COUNT_DOCUMENTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_T_S_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_T_S_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_T_S_TYPE_2);

			sb.append(_FINDER_COLUMN_SG_T_S_STATUS_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(type);

				queryPos.add(status);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_SG_T_S_SRCGROUPID_2 =
		"documentMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_T_S_SRCGROUPID_3 =
		"(documentMap.srcGroupId IS NULL OR documentMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_T_S_TYPE_2 =
		"documentMap.type = ? AND ";

	private static final String _FINDER_COLUMN_SG_T_S_STATUS_2 =
		"documentMap.status = ?";

	public DocumentMapPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");
		dbColumnNames.put("type", "type_");

		setDBColumnNames(dbColumnNames);

		setModelClass(DocumentMap.class);

		setModelImplClass(DocumentMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the document map in the entity cache if it is enabled.
	 *
	 * @param documentMap the document map
	 */
	@Override
	public void cacheResult(DocumentMap documentMap) {
		entityCache.putResult(
			DocumentMapImpl.class, documentMap.getPrimaryKey(), documentMap);

		finderCache.putResult(
			_finderPathFetchBySG_SFD,
			new Object[] {
				documentMap.getSrcGroupId(), documentMap.getSrcFolderId()
			},
			documentMap);

		finderCache.putResult(
			_finderPathFetchBySG_SF,
			new Object[] {
				documentMap.getSrcGroupId(), documentMap.getSrcFileId()
			},
			documentMap);
	}

	/**
	 * Caches the document maps in the entity cache if it is enabled.
	 *
	 * @param documentMaps the document maps
	 */
	@Override
	public void cacheResult(List<DocumentMap> documentMaps) {
		for (DocumentMap documentMap : documentMaps) {
			if (entityCache.getResult(
					DocumentMapImpl.class, documentMap.getPrimaryKey()) ==
						null) {

				cacheResult(documentMap);
			}
		}
	}

	/**
	 * Clears the cache for all document maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(DocumentMapImpl.class);

		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the document map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(DocumentMap documentMap) {
		entityCache.removeResult(DocumentMapImpl.class, documentMap);
	}

	@Override
	public void clearCache(List<DocumentMap> documentMaps) {
		for (DocumentMap documentMap : documentMaps) {
			entityCache.removeResult(DocumentMapImpl.class, documentMap);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(DocumentMapImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		DocumentMapModelImpl documentMapModelImpl) {

		Object[] args = new Object[] {
			documentMapModelImpl.getSrcGroupId(),
			documentMapModelImpl.getSrcFolderId()
		};

		finderCache.putResult(
			_finderPathCountBySG_SFD, args, Long.valueOf(1), false);
		finderCache.putResult(
			_finderPathFetchBySG_SFD, args, documentMapModelImpl, false);

		args = new Object[] {
			documentMapModelImpl.getSrcGroupId(),
			documentMapModelImpl.getSrcFileId()
		};

		finderCache.putResult(
			_finderPathCountBySG_SF, args, Long.valueOf(1), false);
		finderCache.putResult(
			_finderPathFetchBySG_SF, args, documentMapModelImpl, false);
	}

	/**
	 * Creates a new document map with the primary key. Does not add the document map to the database.
	 *
	 * @param documentMapId the primary key for the new document map
	 * @return the new document map
	 */
	@Override
	public DocumentMap create(long documentMapId) {
		DocumentMap documentMap = new DocumentMapImpl();

		documentMap.setNew(true);
		documentMap.setPrimaryKey(documentMapId);

		String uuid = PortalUUIDUtil.generate();

		documentMap.setUuid(uuid);

		documentMap.setCompanyId(CompanyThreadLocal.getCompanyId());

		return documentMap;
	}

	/**
	 * Removes the document map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map that was removed
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	@Override
	public DocumentMap remove(long documentMapId)
		throws NoSuchDocumentMapException {

		return remove((Serializable)documentMapId);
	}

	/**
	 * Removes the document map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the document map
	 * @return the document map that was removed
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	@Override
	public DocumentMap remove(Serializable primaryKey)
		throws NoSuchDocumentMapException {

		Session session = null;

		try {
			session = openSession();

			DocumentMap documentMap = (DocumentMap)session.get(
				DocumentMapImpl.class, primaryKey);

			if (documentMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchDocumentMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(documentMap);
		}
		catch (NoSuchDocumentMapException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected DocumentMap removeImpl(DocumentMap documentMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(documentMap)) {
				documentMap = (DocumentMap)session.get(
					DocumentMapImpl.class, documentMap.getPrimaryKeyObj());
			}

			if (documentMap != null) {
				session.delete(documentMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (documentMap != null) {
			clearCache(documentMap);
		}

		return documentMap;
	}

	@Override
	public DocumentMap updateImpl(DocumentMap documentMap) {
		boolean isNew = documentMap.isNew();

		if (!(documentMap instanceof DocumentMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(documentMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(documentMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in documentMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom DocumentMap implementation " +
					documentMap.getClass());
		}

		DocumentMapModelImpl documentMapModelImpl =
			(DocumentMapModelImpl)documentMap;

		if (Validator.isNull(documentMap.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			documentMap.setUuid(uuid);
		}

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (documentMap.getCreateDate() == null)) {
			if (serviceContext == null) {
				documentMap.setCreateDate(date);
			}
			else {
				documentMap.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!documentMapModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				documentMap.setModifiedDate(date);
			}
			else {
				documentMap.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(documentMap);
			}
			else {
				documentMap = (DocumentMap)session.merge(documentMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			DocumentMapImpl.class, documentMapModelImpl, false, true);

		cacheUniqueFindersCache(documentMapModelImpl);

		if (isNew) {
			documentMap.setNew(false);
		}

		documentMap.resetOriginalValues();

		return documentMap;
	}

	/**
	 * Returns the document map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the document map
	 * @return the document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	@Override
	public DocumentMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchDocumentMapException {

		DocumentMap documentMap = fetchByPrimaryKey(primaryKey);

		if (documentMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchDocumentMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return documentMap;
	}

	/**
	 * Returns the document map with the primary key or throws a <code>NoSuchDocumentMapException</code> if it could not be found.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map
	 * @throws NoSuchDocumentMapException if a document map with the primary key could not be found
	 */
	@Override
	public DocumentMap findByPrimaryKey(long documentMapId)
		throws NoSuchDocumentMapException {

		return findByPrimaryKey((Serializable)documentMapId);
	}

	/**
	 * Returns the document map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param documentMapId the primary key of the document map
	 * @return the document map, or <code>null</code> if a document map with the primary key could not be found
	 */
	@Override
	public DocumentMap fetchByPrimaryKey(long documentMapId) {
		return fetchByPrimaryKey((Serializable)documentMapId);
	}

	/**
	 * Returns all the document maps.
	 *
	 * @return the document maps
	 */
	@Override
	public List<DocumentMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<DocumentMap> findAll(int start, int end) {
		return findAll(start, end, null);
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
	@Override
	public List<DocumentMap> findAll(
		int start, int end, OrderByComparator<DocumentMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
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
	@Override
	public List<DocumentMap> findAll(
		int start, int end, OrderByComparator<DocumentMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<DocumentMap> list = null;

		if (useFinderCache) {
			list = (List<DocumentMap>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_DOCUMENTMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_DOCUMENTMAP;

				sql = sql.concat(DocumentMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<DocumentMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the document maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (DocumentMap documentMap : findAll()) {
			remove(documentMap);
		}
	}

	/**
	 * Returns the number of document maps.
	 *
	 * @return the number of document maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_DOCUMENTMAP);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	public Set<String> getBadColumnNames() {
		return _badColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "documentMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_DOCUMENTMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return DocumentMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the document map persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new DocumentMapModelArgumentsResolver(),
			MapUtil.singletonDictionary(
				"model.class.name", DocumentMap.class.getName()));

		_finderPathWithPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindByUuid = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"uuid_"}, true);

		_finderPathWithoutPaginationFindByUuid = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			true);

		_finderPathCountByUuid = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			false);

		_finderPathWithPaginationFindByUuid_C = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid_C",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"uuid_", "companyId"}, true);

		_finderPathWithoutPaginationFindByUuid_C = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "companyId"}, true);

		_finderPathCountByUuid_C = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "companyId"}, false);

		_finderPathWithPaginationFindBysrcGroupId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBysrcGroupId",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"srcGroupId"}, true);

		_finderPathWithoutPaginationFindBysrcGroupId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBysrcGroupId",
			new String[] {String.class.getName()}, new String[] {"srcGroupId"},
			true);

		_finderPathCountBysrcGroupId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBysrcGroupId",
			new String[] {String.class.getName()}, new String[] {"srcGroupId"},
			false);

		_finderPathWithPaginationFindBysrcName = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBysrcName",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"srcName"}, true);

		_finderPathWithoutPaginationFindBysrcName = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBysrcName",
			new String[] {String.class.getName()}, new String[] {"srcName"},
			true);

		_finderPathCountBysrcName = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBysrcName",
			new String[] {String.class.getName()}, new String[] {"srcName"},
			false);

		_finderPathWithPaginationFindBydesUrl = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBydesUrl",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"desUrl"}, true);

		_finderPathWithoutPaginationFindBydesUrl = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBydesUrl",
			new String[] {String.class.getName()}, new String[] {"desUrl"},
			true);

		_finderPathCountBydesUrl = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBydesUrl",
			new String[] {String.class.getName()}, new String[] {"desUrl"},
			false);

		_finderPathWithPaginationFindBydesFileEntryId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBydesFileEntryId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"desFileEntryId"}, true);

		_finderPathWithoutPaginationFindBydesFileEntryId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBydesFileEntryId",
			new String[] {Long.class.getName()},
			new String[] {"desFileEntryId"}, true);

		_finderPathCountBydesFileEntryId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBydesFileEntryId",
			new String[] {Long.class.getName()},
			new String[] {"desFileEntryId"}, false);

		_finderPathWithPaginationFindBySU = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySU",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"srcUrl"}, true);

		_finderPathWithoutPaginationFindBySU = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySU",
			new String[] {String.class.getName()}, new String[] {"srcUrl"},
			true);

		_finderPathCountBySU = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySU",
			new String[] {String.class.getName()}, new String[] {"srcUrl"},
			false);

		_finderPathWithPaginationFindBystatus = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBystatus",
			new String[] {
				Integer.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"status"}, true);

		_finderPathWithoutPaginationFindBystatus = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBystatus",
			new String[] {Integer.class.getName()}, new String[] {"status"},
			true);

		_finderPathCountBystatus = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBystatus",
			new String[] {Integer.class.getName()}, new String[] {"status"},
			false);

		_finderPathFetchBySG_SFD = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBySG_SFD",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcGroupId", "srcFolderId"}, true);

		_finderPathCountBySG_SFD = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_SFD",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcGroupId", "srcFolderId"}, false);

		_finderPathFetchBySG_SF = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBySG_SF",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcGroupId", "srcFileId"}, true);

		_finderPathCountBySG_SF = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_SF",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcGroupId", "srcFileId"}, false);

		_finderPathWithPaginationFindBySG_CT = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySG_CT",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"srcGroupId", "contentType"}, true);

		_finderPathWithoutPaginationFindBySG_CT = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySG_CT",
			new String[] {String.class.getName(), Integer.class.getName()},
			new String[] {"srcGroupId", "contentType"}, true);

		_finderPathCountBySG_CT = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_CT",
			new String[] {String.class.getName(), Integer.class.getName()},
			new String[] {"srcGroupId", "contentType"}, false);

		_finderPathWithPaginationFindBySG_SU = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySG_SU",
			new String[] {
				String.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"srcGroupId", "srcUrl"}, true);

		_finderPathWithoutPaginationFindBySG_SU = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySG_SU",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcGroupId", "srcUrl"}, true);

		_finderPathCountBySG_SU = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_SU",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcGroupId", "srcUrl"}, false);

		_finderPathWithPaginationFindBySF_SN = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySF_SN",
			new String[] {
				String.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"srcFolderId", "srcName"}, true);

		_finderPathWithoutPaginationFindBySF_SN = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySF_SN",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcFolderId", "srcName"}, true);

		_finderPathCountBySF_SN = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySF_SN",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcFolderId", "srcName"}, false);

		_finderPathWithPaginationFindBySF_T = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySF_T",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"srcFolderId", "type_"}, true);

		_finderPathWithoutPaginationFindBySF_T = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySF_T",
			new String[] {String.class.getName(), Integer.class.getName()},
			new String[] {"srcFolderId", "type_"}, true);

		_finderPathCountBySF_T = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySF_T",
			new String[] {String.class.getName(), Integer.class.getName()},
			new String[] {"srcFolderId", "type_"}, false);

		_finderPathWithPaginationFindBySG_DPF_T = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySG_DPF_T",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"srcGroupId", "desParentFolderId", "type_"}, true);

		_finderPathWithoutPaginationFindBySG_DPF_T = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySG_DPF_T",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName()
			},
			new String[] {"srcGroupId", "desParentFolderId", "type_"}, true);

		_finderPathCountBySG_DPF_T = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_DPF_T",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName()
			},
			new String[] {"srcGroupId", "desParentFolderId", "type_"}, false);

		_finderPathWithPaginationFindBySG_T_S = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySG_T_S",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"srcGroupId", "type_", "status"}, true);

		_finderPathWithoutPaginationFindBySG_T_S = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySG_T_S",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName()
			},
			new String[] {"srcGroupId", "type_", "status"}, true);

		_finderPathCountBySG_T_S = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_T_S",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName()
			},
			new String[] {"srcGroupId", "type_", "status"}, false);
	}

	@Deactivate
	public void deactivate() {
		entityCache.removeCache(DocumentMapImpl.class.getName());

		_argumentsResolverServiceRegistration.unregister();

		for (ServiceRegistration<FinderPath> serviceRegistration :
				_serviceRegistrations) {

			serviceRegistration.unregister();
		}
	}

	@Override
	@Reference(
		target = CIPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = CIPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = CIPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	private BundleContext _bundleContext;

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_DOCUMENTMAP =
		"SELECT documentMap FROM DocumentMap documentMap";

	private static final String _SQL_SELECT_DOCUMENTMAP_WHERE =
		"SELECT documentMap FROM DocumentMap documentMap WHERE ";

	private static final String _SQL_COUNT_DOCUMENTMAP =
		"SELECT COUNT(documentMap) FROM DocumentMap documentMap";

	private static final String _SQL_COUNT_DOCUMENTMAP_WHERE =
		"SELECT COUNT(documentMap) FROM DocumentMap documentMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "documentMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No DocumentMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No DocumentMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		DocumentMapPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid", "type"});

	private FinderPath _createFinderPath(
		String cacheName, String methodName, String[] params,
		String[] columnNames, boolean baseModelResult) {

		FinderPath finderPath = new FinderPath(
			cacheName, methodName, params, columnNames, baseModelResult);

		if (!cacheName.equals(FINDER_CLASS_NAME_LIST_WITH_PAGINATION)) {
			_serviceRegistrations.add(
				_bundleContext.registerService(
					FinderPath.class, finderPath,
					MapUtil.singletonDictionary("cache.name", cacheName)));
		}

		return finderPath;
	}

	private Set<ServiceRegistration<FinderPath>> _serviceRegistrations =
		new HashSet<>();
	private ServiceRegistration<ArgumentsResolver>
		_argumentsResolverServiceRegistration;

	private static class DocumentMapModelArgumentsResolver
		implements ArgumentsResolver {

		@Override
		public Object[] getArguments(
			FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn,
			boolean original) {

			String[] columnNames = finderPath.getColumnNames();

			if ((columnNames == null) || (columnNames.length == 0)) {
				if (baseModel.isNew()) {
					return FINDER_ARGS_EMPTY;
				}

				return null;
			}

			DocumentMapModelImpl documentMapModelImpl =
				(DocumentMapModelImpl)baseModel;

			long columnBitmask = documentMapModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(documentMapModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						documentMapModelImpl.getColumnBitmask(columnName);
				}

				if (finderPath.isBaseModelResult() &&
					(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION ==
						finderPath.getCacheName())) {

					finderPathColumnBitmask |= _ORDER_BY_COLUMNS_BITMASK;
				}

				_finderPathColumnBitmasksCache.put(
					finderPath, finderPathColumnBitmask);
			}

			if ((columnBitmask & finderPathColumnBitmask) != 0) {
				return _getValue(documentMapModelImpl, columnNames, original);
			}

			return null;
		}

		private static Object[] _getValue(
			DocumentMapModelImpl documentMapModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] = documentMapModelImpl.getColumnOriginalValue(
						columnName);
				}
				else {
					arguments[i] = documentMapModelImpl.getColumnValue(
						columnName);
				}
			}

			return arguments;
		}

		private static final Map<FinderPath, Long>
			_finderPathColumnBitmasksCache = new ConcurrentHashMap<>();

		private static final long _ORDER_BY_COLUMNS_BITMASK;

		static {
			long orderByColumnsBitmask = 0;

			_ORDER_BY_COLUMNS_BITMASK = orderByColumnsBitmask;
		}

	}

}