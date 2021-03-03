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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.uuid.PortalUUIDUtil;

import ir.sain.cmsimporter.exception.NoSuchOrganizationMapException;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.model.impl.OrganizationMapImpl;
import ir.sain.cmsimporter.model.impl.OrganizationMapModelImpl;
import ir.sain.cmsimporter.service.persistence.OrganizationMapPersistence;
import ir.sain.cmsimporter.service.persistence.impl.constants.CIPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the organization map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = OrganizationMapPersistence.class)
public class OrganizationMapPersistenceImpl
	extends BasePersistenceImpl<OrganizationMap>
	implements OrganizationMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>OrganizationMapUtil</code> to access the organization map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		OrganizationMapImpl.class.getName();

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
	 * Returns all the organization maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<OrganizationMap> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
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

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if (!uuid.equals(organizationMap.getUuid())) {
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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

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
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByUuid_First(
			String uuid, OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByUuid_First(
			uuid, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByUuid_First(
		String uuid, OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByUuid_Last(
			String uuid, OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByUuid_Last(
			uuid, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByUuid_Last(
		String uuid, OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByUuid(uuid);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByUuid(
			uuid, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where uuid = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap[] findByUuid_PrevAndNext(
			long organizationMapId, String uuid,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		uuid = Objects.toString(uuid, "");

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByUuid_PrevAndNext(
				session, organizationMap, uuid, orderByComparator, true);

			array[1] = organizationMap;

			array[2] = getByUuid_PrevAndNext(
				session, organizationMap, uuid, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected OrganizationMap getByUuid_PrevAndNext(
		Session session, OrganizationMap organizationMap, String uuid,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (OrganizationMap organizationMap :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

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
		"organizationMap.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(organizationMap.uuid IS NULL OR organizationMap.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByUuid_C;
	private FinderPath _finderPathWithoutPaginationFindByUuid_C;
	private FinderPath _finderPathCountByUuid_C;

	/**
	 * Returns all the organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByUuid_C(String uuid, long companyId) {
		return findByUuid_C(
			uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return findByUuid_C(uuid, companyId, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByUuid_C(
			uuid, companyId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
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

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if (!uuid.equals(organizationMap.getUuid()) ||
						(companyId != organizationMap.getCompanyId())) {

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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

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
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByUuid_C_First(
			uuid, companyId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByUuid_C(
			uuid, companyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByUuid_C(uuid, companyId);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByUuid_C(
			uuid, companyId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public OrganizationMap[] findByUuid_C_PrevAndNext(
			long organizationMapId, String uuid, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		uuid = Objects.toString(uuid, "");

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByUuid_C_PrevAndNext(
				session, organizationMap, uuid, companyId, orderByComparator,
				true);

			array[1] = organizationMap;

			array[2] = getByUuid_C_PrevAndNext(
				session, organizationMap, uuid, companyId, orderByComparator,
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

	protected OrganizationMap getByUuid_C_PrevAndNext(
		Session session, OrganizationMap organizationMap, String uuid,
		long companyId, OrderByComparator<OrganizationMap> orderByComparator,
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

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	@Override
	public void removeByUuid_C(String uuid, long companyId) {
		for (OrganizationMap organizationMap :
				findByUuid_C(
					uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByUuid_C(String uuid, long companyId) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid_C;

		Object[] finderArgs = new Object[] {uuid, companyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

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
		"organizationMap.uuid = ? AND ";

	private static final String _FINDER_COLUMN_UUID_C_UUID_3 =
		"(organizationMap.uuid IS NULL OR organizationMap.uuid = '') AND ";

	private static final String _FINDER_COLUMN_UUID_C_COMPANYID_2 =
		"organizationMap.companyId = ?";

	private FinderPath _finderPathWithPaginationFindByC_SO;
	private FinderPath _finderPathWithoutPaginationFindByC_SO;
	private FinderPath _finderPathCountByC_SO;

	/**
	 * Returns all the organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId) {

		return findByC_SO(
			companyId, srcOrganizationId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
	}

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
	@Override
	public List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end) {

		return findByC_SO(companyId, srcOrganizationId, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByC_SO(
			companyId, srcOrganizationId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByC_SO(
		long companyId, String srcOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		srcOrganizationId = Objects.toString(srcOrganizationId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByC_SO;
				finderArgs = new Object[] {companyId, srcOrganizationId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByC_SO;
			finderArgs = new Object[] {
				companyId, srcOrganizationId, start, end, orderByComparator
			};
		}

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if ((companyId != organizationMap.getCompanyId()) ||
						!srcOrganizationId.equals(
							organizationMap.getSrcOrganizationId())) {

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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_SO_COMPANYID_2);

			boolean bindSrcOrganizationId = false;

			if (srcOrganizationId.isEmpty()) {
				sb.append(_FINDER_COLUMN_C_SO_SRCORGANIZATIONID_3);
			}
			else {
				bindSrcOrganizationId = true;

				sb.append(_FINDER_COLUMN_C_SO_SRCORGANIZATIONID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				if (bindSrcOrganizationId) {
					queryPos.add(srcOrganizationId);
				}

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_SO_First(
			long companyId, String srcOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_SO_First(
			companyId, srcOrganizationId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", srcOrganizationId=");
		sb.append(srcOrganizationId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_SO_First(
		long companyId, String srcOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByC_SO(
			companyId, srcOrganizationId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_SO_Last(
			long companyId, String srcOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_SO_Last(
			companyId, srcOrganizationId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", srcOrganizationId=");
		sb.append(srcOrganizationId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_SO_Last(
		long companyId, String srcOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByC_SO(companyId, srcOrganizationId);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByC_SO(
			companyId, srcOrganizationId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public OrganizationMap[] findByC_SO_PrevAndNext(
			long organizationMapId, long companyId, String srcOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		srcOrganizationId = Objects.toString(srcOrganizationId, "");

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByC_SO_PrevAndNext(
				session, organizationMap, companyId, srcOrganizationId,
				orderByComparator, true);

			array[1] = organizationMap;

			array[2] = getByC_SO_PrevAndNext(
				session, organizationMap, companyId, srcOrganizationId,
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

	protected OrganizationMap getByC_SO_PrevAndNext(
		Session session, OrganizationMap organizationMap, long companyId,
		String srcOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator,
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

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

		sb.append(_FINDER_COLUMN_C_SO_COMPANYID_2);

		boolean bindSrcOrganizationId = false;

		if (srcOrganizationId.isEmpty()) {
			sb.append(_FINDER_COLUMN_C_SO_SRCORGANIZATIONID_3);
		}
		else {
			bindSrcOrganizationId = true;

			sb.append(_FINDER_COLUMN_C_SO_SRCORGANIZATIONID_2);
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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(companyId);

		if (bindSrcOrganizationId) {
			queryPos.add(srcOrganizationId);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and srcOrganizationId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 */
	@Override
	public void removeByC_SO(long companyId, String srcOrganizationId) {
		for (OrganizationMap organizationMap :
				findByC_SO(
					companyId, srcOrganizationId, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and srcOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcOrganizationId the src organization ID
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByC_SO(long companyId, String srcOrganizationId) {
		srcOrganizationId = Objects.toString(srcOrganizationId, "");

		FinderPath finderPath = _finderPathCountByC_SO;

		Object[] finderArgs = new Object[] {companyId, srcOrganizationId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_SO_COMPANYID_2);

			boolean bindSrcOrganizationId = false;

			if (srcOrganizationId.isEmpty()) {
				sb.append(_FINDER_COLUMN_C_SO_SRCORGANIZATIONID_3);
			}
			else {
				bindSrcOrganizationId = true;

				sb.append(_FINDER_COLUMN_C_SO_SRCORGANIZATIONID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				if (bindSrcOrganizationId) {
					queryPos.add(srcOrganizationId);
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

	private static final String _FINDER_COLUMN_C_SO_COMPANYID_2 =
		"organizationMap.companyId = ? AND ";

	private static final String _FINDER_COLUMN_C_SO_SRCORGANIZATIONID_2 =
		"organizationMap.srcOrganizationId = ?";

	private static final String _FINDER_COLUMN_C_SO_SRCORGANIZATIONID_3 =
		"(organizationMap.srcOrganizationId IS NULL OR organizationMap.srcOrganizationId = '')";

	private FinderPath _finderPathWithPaginationFindByC_SG;
	private FinderPath _finderPathWithoutPaginationFindByC_SG;
	private FinderPath _finderPathCountByC_SG;

	/**
	 * Returns all the organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByC_SG(long companyId, String srcGroupId) {
		return findByC_SG(
			companyId, srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end) {

		return findByC_SG(companyId, srcGroupId, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByC_SG(
			companyId, srcGroupId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByC_SG(
		long companyId, String srcGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByC_SG;
				finderArgs = new Object[] {companyId, srcGroupId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByC_SG;
			finderArgs = new Object[] {
				companyId, srcGroupId, start, end, orderByComparator
			};
		}

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if ((companyId != organizationMap.getCompanyId()) ||
						!srcGroupId.equals(organizationMap.getSrcGroupId())) {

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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_SG_COMPANYID_2);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_C_SG_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_C_SG_SRCGROUPID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_SG_First(
			long companyId, String srcGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_SG_First(
			companyId, srcGroupId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_SG_First(
		long companyId, String srcGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByC_SG(
			companyId, srcGroupId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_SG_Last(
			long companyId, String srcGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_SG_Last(
			companyId, srcGroupId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_SG_Last(
		long companyId, String srcGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByC_SG(companyId, srcGroupId);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByC_SG(
			companyId, srcGroupId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public OrganizationMap[] findByC_SG_PrevAndNext(
			long organizationMapId, long companyId, String srcGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByC_SG_PrevAndNext(
				session, organizationMap, companyId, srcGroupId,
				orderByComparator, true);

			array[1] = organizationMap;

			array[2] = getByC_SG_PrevAndNext(
				session, organizationMap, companyId, srcGroupId,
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

	protected OrganizationMap getByC_SG_PrevAndNext(
		Session session, OrganizationMap organizationMap, long companyId,
		String srcGroupId, OrderByComparator<OrganizationMap> orderByComparator,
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

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

		sb.append(_FINDER_COLUMN_C_SG_COMPANYID_2);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_C_SG_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_C_SG_SRCGROUPID_2);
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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(companyId);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and srcGroupId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 */
	@Override
	public void removeByC_SG(long companyId, String srcGroupId) {
		for (OrganizationMap organizationMap :
				findByC_SG(
					companyId, srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and srcGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param srcGroupId the src group ID
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByC_SG(long companyId, String srcGroupId) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountByC_SG;

		Object[] finderArgs = new Object[] {companyId, srcGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_SG_COMPANYID_2);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_C_SG_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_C_SG_SRCGROUPID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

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

	private static final String _FINDER_COLUMN_C_SG_COMPANYID_2 =
		"organizationMap.companyId = ? AND ";

	private static final String _FINDER_COLUMN_C_SG_SRCGROUPID_2 =
		"organizationMap.srcGroupId = ?";

	private static final String _FINDER_COLUMN_C_SG_SRCGROUPID_3 =
		"(organizationMap.srcGroupId IS NULL OR organizationMap.srcGroupId = '')";

	private FinderPath _finderPathWithPaginationFindByC_DO;
	private FinderPath _finderPathWithoutPaginationFindByC_DO;
	private FinderPath _finderPathCountByC_DO;

	/**
	 * Returns all the organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId) {

		return findByC_DO(
			companyId, desOrganizationId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
	}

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
	@Override
	public List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end) {

		return findByC_DO(companyId, desOrganizationId, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByC_DO(
			companyId, desOrganizationId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByC_DO(
		long companyId, long desOrganizationId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByC_DO;
				finderArgs = new Object[] {companyId, desOrganizationId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByC_DO;
			finderArgs = new Object[] {
				companyId, desOrganizationId, start, end, orderByComparator
			};
		}

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if ((companyId != organizationMap.getCompanyId()) ||
						(desOrganizationId !=
							organizationMap.getDesOrganizationId())) {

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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_DO_COMPANYID_2);

			sb.append(_FINDER_COLUMN_C_DO_DESORGANIZATIONID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				queryPos.add(desOrganizationId);

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_DO_First(
			long companyId, long desOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_DO_First(
			companyId, desOrganizationId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", desOrganizationId=");
		sb.append(desOrganizationId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_DO_First(
		long companyId, long desOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByC_DO(
			companyId, desOrganizationId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_DO_Last(
			long companyId, long desOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_DO_Last(
			companyId, desOrganizationId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", desOrganizationId=");
		sb.append(desOrganizationId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_DO_Last(
		long companyId, long desOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByC_DO(companyId, desOrganizationId);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByC_DO(
			companyId, desOrganizationId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public OrganizationMap[] findByC_DO_PrevAndNext(
			long organizationMapId, long companyId, long desOrganizationId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByC_DO_PrevAndNext(
				session, organizationMap, companyId, desOrganizationId,
				orderByComparator, true);

			array[1] = organizationMap;

			array[2] = getByC_DO_PrevAndNext(
				session, organizationMap, companyId, desOrganizationId,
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

	protected OrganizationMap getByC_DO_PrevAndNext(
		Session session, OrganizationMap organizationMap, long companyId,
		long desOrganizationId,
		OrderByComparator<OrganizationMap> orderByComparator,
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

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

		sb.append(_FINDER_COLUMN_C_DO_COMPANYID_2);

		sb.append(_FINDER_COLUMN_C_DO_DESORGANIZATIONID_2);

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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(companyId);

		queryPos.add(desOrganizationId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and desOrganizationId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 */
	@Override
	public void removeByC_DO(long companyId, long desOrganizationId) {
		for (OrganizationMap organizationMap :
				findByC_DO(
					companyId, desOrganizationId, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and desOrganizationId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desOrganizationId the des organization ID
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByC_DO(long companyId, long desOrganizationId) {
		FinderPath finderPath = _finderPathCountByC_DO;

		Object[] finderArgs = new Object[] {companyId, desOrganizationId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_DO_COMPANYID_2);

			sb.append(_FINDER_COLUMN_C_DO_DESORGANIZATIONID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				queryPos.add(desOrganizationId);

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

	private static final String _FINDER_COLUMN_C_DO_COMPANYID_2 =
		"organizationMap.companyId = ? AND ";

	private static final String _FINDER_COLUMN_C_DO_DESORGANIZATIONID_2 =
		"organizationMap.desOrganizationId = ?";

	private FinderPath _finderPathWithPaginationFindByC_DG;
	private FinderPath _finderPathWithoutPaginationFindByC_DG;
	private FinderPath _finderPathCountByC_DG;

	/**
	 * Returns all the organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByC_DG(long companyId, long desGroupId) {
		return findByC_DG(
			companyId, desGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end) {

		return findByC_DG(companyId, desGroupId, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByC_DG(
			companyId, desGroupId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByC_DG(
		long companyId, long desGroupId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByC_DG;
				finderArgs = new Object[] {companyId, desGroupId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByC_DG;
			finderArgs = new Object[] {
				companyId, desGroupId, start, end, orderByComparator
			};
		}

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if ((companyId != organizationMap.getCompanyId()) ||
						(desGroupId != organizationMap.getDesGroupId())) {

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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_DG_COMPANYID_2);

			sb.append(_FINDER_COLUMN_C_DG_DESGROUPID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				queryPos.add(desGroupId);

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_DG_First(
			long companyId, long desGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_DG_First(
			companyId, desGroupId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", desGroupId=");
		sb.append(desGroupId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_DG_First(
		long companyId, long desGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByC_DG(
			companyId, desGroupId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByC_DG_Last(
			long companyId, long desGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByC_DG_Last(
			companyId, desGroupId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append(", desGroupId=");
		sb.append(desGroupId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByC_DG_Last(
		long companyId, long desGroupId,
		OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByC_DG(companyId, desGroupId);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByC_DG(
			companyId, desGroupId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public OrganizationMap[] findByC_DG_PrevAndNext(
			long organizationMapId, long companyId, long desGroupId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByC_DG_PrevAndNext(
				session, organizationMap, companyId, desGroupId,
				orderByComparator, true);

			array[1] = organizationMap;

			array[2] = getByC_DG_PrevAndNext(
				session, organizationMap, companyId, desGroupId,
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

	protected OrganizationMap getByC_DG_PrevAndNext(
		Session session, OrganizationMap organizationMap, long companyId,
		long desGroupId, OrderByComparator<OrganizationMap> orderByComparator,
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

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

		sb.append(_FINDER_COLUMN_C_DG_COMPANYID_2);

		sb.append(_FINDER_COLUMN_C_DG_DESGROUPID_2);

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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(companyId);

		queryPos.add(desGroupId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where companyId = &#63; and desGroupId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 */
	@Override
	public void removeByC_DG(long companyId, long desGroupId) {
		for (OrganizationMap organizationMap :
				findByC_DG(
					companyId, desGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where companyId = &#63; and desGroupId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param desGroupId the des group ID
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByC_DG(long companyId, long desGroupId) {
		FinderPath finderPath = _finderPathCountByC_DG;

		Object[] finderArgs = new Object[] {companyId, desGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_C_DG_COMPANYID_2);

			sb.append(_FINDER_COLUMN_C_DG_DESGROUPID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				queryPos.add(desGroupId);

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

	private static final String _FINDER_COLUMN_C_DG_COMPANYID_2 =
		"organizationMap.companyId = ? AND ";

	private static final String _FINDER_COLUMN_C_DG_DESGROUPID_2 =
		"organizationMap.desGroupId = ?";

	private FinderPath _finderPathWithPaginationFindByCompanyId;
	private FinderPath _finderPathWithoutPaginationFindByCompanyId;
	private FinderPath _finderPathCountByCompanyId;

	/**
	 * Returns all the organization maps where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @return the matching organization maps
	 */
	@Override
	public List<OrganizationMap> findByCompanyId(long companyId) {
		return findByCompanyId(
			companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end) {

		return findByCompanyId(companyId, start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findByCompanyId(companyId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findByCompanyId(
		long companyId, int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByCompanyId;
				finderArgs = new Object[] {companyId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByCompanyId;
			finderArgs = new Object[] {
				companyId, start, end, orderByComparator
			};
		}

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (OrganizationMap organizationMap : list) {
					if (companyId != organizationMap.getCompanyId()) {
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

			sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(companyId);

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Returns the first organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByCompanyId_First(
			long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByCompanyId_First(
			companyId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the first organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByCompanyId_First(
		long companyId, OrderByComparator<OrganizationMap> orderByComparator) {

		List<OrganizationMap> list = findByCompanyId(
			companyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map
	 * @throws NoSuchOrganizationMapException if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap findByCompanyId_Last(
			long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByCompanyId_Last(
			companyId, orderByComparator);

		if (organizationMap != null) {
			return organizationMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchOrganizationMapException(sb.toString());
	}

	/**
	 * Returns the last organization map in the ordered set where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching organization map, or <code>null</code> if a matching organization map could not be found
	 */
	@Override
	public OrganizationMap fetchByCompanyId_Last(
		long companyId, OrderByComparator<OrganizationMap> orderByComparator) {

		int count = countByCompanyId(companyId);

		if (count == 0) {
			return null;
		}

		List<OrganizationMap> list = findByCompanyId(
			companyId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the organization maps before and after the current organization map in the ordered set where companyId = &#63;.
	 *
	 * @param organizationMapId the primary key of the current organization map
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap[] findByCompanyId_PrevAndNext(
			long organizationMapId, long companyId,
			OrderByComparator<OrganizationMap> orderByComparator)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = findByPrimaryKey(organizationMapId);

		Session session = null;

		try {
			session = openSession();

			OrganizationMap[] array = new OrganizationMapImpl[3];

			array[0] = getByCompanyId_PrevAndNext(
				session, organizationMap, companyId, orderByComparator, true);

			array[1] = organizationMap;

			array[2] = getByCompanyId_PrevAndNext(
				session, organizationMap, companyId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected OrganizationMap getByCompanyId_PrevAndNext(
		Session session, OrganizationMap organizationMap, long companyId,
		OrderByComparator<OrganizationMap> orderByComparator,
		boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_ORGANIZATIONMAP_WHERE);

		sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);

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
			sb.append(OrganizationMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(companyId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						organizationMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<OrganizationMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the organization maps where companyId = &#63; from the database.
	 *
	 * @param companyId the company ID
	 */
	@Override
	public void removeByCompanyId(long companyId) {
		for (OrganizationMap organizationMap :
				findByCompanyId(
					companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps where companyId = &#63;.
	 *
	 * @param companyId the company ID
	 * @return the number of matching organization maps
	 */
	@Override
	public int countByCompanyId(long companyId) {
		FinderPath finderPath = _finderPathCountByCompanyId;

		Object[] finderArgs = new Object[] {companyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_ORGANIZATIONMAP_WHERE);

			sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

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

	private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 =
		"organizationMap.companyId = ?";

	public OrganizationMapPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(OrganizationMap.class);

		setModelImplClass(OrganizationMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the organization map in the entity cache if it is enabled.
	 *
	 * @param organizationMap the organization map
	 */
	@Override
	public void cacheResult(OrganizationMap organizationMap) {
		entityCache.putResult(
			OrganizationMapImpl.class, organizationMap.getPrimaryKey(),
			organizationMap);

		organizationMap.resetOriginalValues();
	}

	/**
	 * Caches the organization maps in the entity cache if it is enabled.
	 *
	 * @param organizationMaps the organization maps
	 */
	@Override
	public void cacheResult(List<OrganizationMap> organizationMaps) {
		for (OrganizationMap organizationMap : organizationMaps) {
			if (entityCache.getResult(
					OrganizationMapImpl.class,
					organizationMap.getPrimaryKey()) == null) {

				cacheResult(organizationMap);
			}
			else {
				organizationMap.resetOriginalValues();
			}
		}
	}

	/**
	 * Clears the cache for all organization maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(OrganizationMapImpl.class);

		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the organization map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(OrganizationMap organizationMap) {
		entityCache.removeResult(
			OrganizationMapImpl.class, organizationMap.getPrimaryKey());

		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	@Override
	public void clearCache(List<OrganizationMap> organizationMaps) {
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (OrganizationMap organizationMap : organizationMaps) {
			entityCache.removeResult(
				OrganizationMapImpl.class, organizationMap.getPrimaryKey());
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(OrganizationMapImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new organization map with the primary key. Does not add the organization map to the database.
	 *
	 * @param organizationMapId the primary key for the new organization map
	 * @return the new organization map
	 */
	@Override
	public OrganizationMap create(long organizationMapId) {
		OrganizationMap organizationMap = new OrganizationMapImpl();

		organizationMap.setNew(true);
		organizationMap.setPrimaryKey(organizationMapId);

		String uuid = PortalUUIDUtil.generate();

		organizationMap.setUuid(uuid);

		organizationMap.setCompanyId(CompanyThreadLocal.getCompanyId());

		return organizationMap;
	}

	/**
	 * Removes the organization map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map that was removed
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap remove(long organizationMapId)
		throws NoSuchOrganizationMapException {

		return remove((Serializable)organizationMapId);
	}

	/**
	 * Removes the organization map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the organization map
	 * @return the organization map that was removed
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap remove(Serializable primaryKey)
		throws NoSuchOrganizationMapException {

		Session session = null;

		try {
			session = openSession();

			OrganizationMap organizationMap = (OrganizationMap)session.get(
				OrganizationMapImpl.class, primaryKey);

			if (organizationMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchOrganizationMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(organizationMap);
		}
		catch (NoSuchOrganizationMapException noSuchEntityException) {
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
	protected OrganizationMap removeImpl(OrganizationMap organizationMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(organizationMap)) {
				organizationMap = (OrganizationMap)session.get(
					OrganizationMapImpl.class,
					organizationMap.getPrimaryKeyObj());
			}

			if (organizationMap != null) {
				session.delete(organizationMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (organizationMap != null) {
			clearCache(organizationMap);
		}

		return organizationMap;
	}

	@Override
	public OrganizationMap updateImpl(OrganizationMap organizationMap) {
		boolean isNew = organizationMap.isNew();

		if (!(organizationMap instanceof OrganizationMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(organizationMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					organizationMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in organizationMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom OrganizationMap implementation " +
					organizationMap.getClass());
		}

		OrganizationMapModelImpl organizationMapModelImpl =
			(OrganizationMapModelImpl)organizationMap;

		if (Validator.isNull(organizationMap.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			organizationMap.setUuid(uuid);
		}

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date now = new Date();

		if (isNew && (organizationMap.getCreateDate() == null)) {
			if (serviceContext == null) {
				organizationMap.setCreateDate(now);
			}
			else {
				organizationMap.setCreateDate(
					serviceContext.getCreateDate(now));
			}
		}

		if (!organizationMapModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				organizationMap.setModifiedDate(now);
			}
			else {
				organizationMap.setModifiedDate(
					serviceContext.getModifiedDate(now));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (organizationMap.isNew()) {
				session.save(organizationMap);

				organizationMap.setNew(false);
			}
			else {
				organizationMap = (OrganizationMap)session.merge(
					organizationMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);

		if (isNew) {
			Object[] args = new Object[] {organizationMapModelImpl.getUuid()};

			finderCache.removeResult(_finderPathCountByUuid, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByUuid, args);

			args = new Object[] {
				organizationMapModelImpl.getUuid(),
				organizationMapModelImpl.getCompanyId()
			};

			finderCache.removeResult(_finderPathCountByUuid_C, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByUuid_C, args);

			args = new Object[] {
				organizationMapModelImpl.getCompanyId(),
				organizationMapModelImpl.getSrcOrganizationId()
			};

			finderCache.removeResult(_finderPathCountByC_SO, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByC_SO, args);

			args = new Object[] {
				organizationMapModelImpl.getCompanyId(),
				organizationMapModelImpl.getSrcGroupId()
			};

			finderCache.removeResult(_finderPathCountByC_SG, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByC_SG, args);

			args = new Object[] {
				organizationMapModelImpl.getCompanyId(),
				organizationMapModelImpl.getDesOrganizationId()
			};

			finderCache.removeResult(_finderPathCountByC_DO, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByC_DO, args);

			args = new Object[] {
				organizationMapModelImpl.getCompanyId(),
				organizationMapModelImpl.getDesGroupId()
			};

			finderCache.removeResult(_finderPathCountByC_DG, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByC_DG, args);

			args = new Object[] {organizationMapModelImpl.getCompanyId()};

			finderCache.removeResult(_finderPathCountByCompanyId, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByCompanyId, args);

			finderCache.removeResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindAll, FINDER_ARGS_EMPTY);
		}
		else {
			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByUuid.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalUuid()
				};

				finderCache.removeResult(_finderPathCountByUuid, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByUuid, args);

				args = new Object[] {organizationMapModelImpl.getUuid()};

				finderCache.removeResult(_finderPathCountByUuid, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByUuid, args);
			}

			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByUuid_C.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalUuid(),
					organizationMapModelImpl.getOriginalCompanyId()
				};

				finderCache.removeResult(_finderPathCountByUuid_C, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByUuid_C, args);

				args = new Object[] {
					organizationMapModelImpl.getUuid(),
					organizationMapModelImpl.getCompanyId()
				};

				finderCache.removeResult(_finderPathCountByUuid_C, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByUuid_C, args);
			}

			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByC_SO.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalCompanyId(),
					organizationMapModelImpl.getOriginalSrcOrganizationId()
				};

				finderCache.removeResult(_finderPathCountByC_SO, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_SO, args);

				args = new Object[] {
					organizationMapModelImpl.getCompanyId(),
					organizationMapModelImpl.getSrcOrganizationId()
				};

				finderCache.removeResult(_finderPathCountByC_SO, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_SO, args);
			}

			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByC_SG.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalCompanyId(),
					organizationMapModelImpl.getOriginalSrcGroupId()
				};

				finderCache.removeResult(_finderPathCountByC_SG, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_SG, args);

				args = new Object[] {
					organizationMapModelImpl.getCompanyId(),
					organizationMapModelImpl.getSrcGroupId()
				};

				finderCache.removeResult(_finderPathCountByC_SG, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_SG, args);
			}

			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByC_DO.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalCompanyId(),
					organizationMapModelImpl.getOriginalDesOrganizationId()
				};

				finderCache.removeResult(_finderPathCountByC_DO, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_DO, args);

				args = new Object[] {
					organizationMapModelImpl.getCompanyId(),
					organizationMapModelImpl.getDesOrganizationId()
				};

				finderCache.removeResult(_finderPathCountByC_DO, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_DO, args);
			}

			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByC_DG.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalCompanyId(),
					organizationMapModelImpl.getOriginalDesGroupId()
				};

				finderCache.removeResult(_finderPathCountByC_DG, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_DG, args);

				args = new Object[] {
					organizationMapModelImpl.getCompanyId(),
					organizationMapModelImpl.getDesGroupId()
				};

				finderCache.removeResult(_finderPathCountByC_DG, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByC_DG, args);
			}

			if ((organizationMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByCompanyId.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					organizationMapModelImpl.getOriginalCompanyId()
				};

				finderCache.removeResult(_finderPathCountByCompanyId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByCompanyId, args);

				args = new Object[] {organizationMapModelImpl.getCompanyId()};

				finderCache.removeResult(_finderPathCountByCompanyId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByCompanyId, args);
			}
		}

		entityCache.putResult(
			OrganizationMapImpl.class, organizationMap.getPrimaryKey(),
			organizationMap, false);

		organizationMap.resetOriginalValues();

		return organizationMap;
	}

	/**
	 * Returns the organization map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the organization map
	 * @return the organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchOrganizationMapException {

		OrganizationMap organizationMap = fetchByPrimaryKey(primaryKey);

		if (organizationMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchOrganizationMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return organizationMap;
	}

	/**
	 * Returns the organization map with the primary key or throws a <code>NoSuchOrganizationMapException</code> if it could not be found.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map
	 * @throws NoSuchOrganizationMapException if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap findByPrimaryKey(long organizationMapId)
		throws NoSuchOrganizationMapException {

		return findByPrimaryKey((Serializable)organizationMapId);
	}

	/**
	 * Returns the organization map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param organizationMapId the primary key of the organization map
	 * @return the organization map, or <code>null</code> if a organization map with the primary key could not be found
	 */
	@Override
	public OrganizationMap fetchByPrimaryKey(long organizationMapId) {
		return fetchByPrimaryKey((Serializable)organizationMapId);
	}

	/**
	 * Returns all the organization maps.
	 *
	 * @return the organization maps
	 */
	@Override
	public List<OrganizationMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<OrganizationMap> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<OrganizationMap> findAll(
		int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<OrganizationMap> findAll(
		int start, int end,
		OrderByComparator<OrganizationMap> orderByComparator,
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

		List<OrganizationMap> list = null;

		if (useFinderCache) {
			list = (List<OrganizationMap>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_ORGANIZATIONMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_ORGANIZATIONMAP;

				sql = sql.concat(OrganizationMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<OrganizationMap>)QueryUtil.list(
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
	 * Removes all the organization maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (OrganizationMap organizationMap : findAll()) {
			remove(organizationMap);
		}
	}

	/**
	 * Returns the number of organization maps.
	 *
	 * @return the number of organization maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_ORGANIZATIONMAP);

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
		return "organizationMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_ORGANIZATIONMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return OrganizationMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the organization map persistence.
	 */
	@Activate
	public void activate() {
		_finderPathWithPaginationFindAll = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findAll", new String[0]);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll",
			new String[0]);

		_finderPathCountAll = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0]);

		_finderPathWithPaginationFindByUuid = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByUuid",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByUuid = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid",
			new String[] {String.class.getName()},
			OrganizationMapModelImpl.UUID_COLUMN_BITMASK |
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByUuid = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByUuid", new String[] {String.class.getName()});

		_finderPathWithPaginationFindByUuid_C = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByUuid_C",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByUuid_C = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			OrganizationMapModelImpl.UUID_COLUMN_BITMASK |
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByUuid_C = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()});

		_finderPathWithPaginationFindByC_SO = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByC_SO",
			new String[] {
				Long.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByC_SO = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByC_SO",
			new String[] {Long.class.getName(), String.class.getName()},
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.SRCORGANIZATIONID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByC_SO = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByC_SO",
			new String[] {Long.class.getName(), String.class.getName()});

		_finderPathWithPaginationFindByC_SG = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByC_SG",
			new String[] {
				Long.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByC_SG = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByC_SG",
			new String[] {Long.class.getName(), String.class.getName()},
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByC_SG = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByC_SG",
			new String[] {Long.class.getName(), String.class.getName()});

		_finderPathWithPaginationFindByC_DO = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByC_DO",
			new String[] {
				Long.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByC_DO = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByC_DO",
			new String[] {Long.class.getName(), Long.class.getName()},
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.DESORGANIZATIONID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByC_DO = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByC_DO",
			new String[] {Long.class.getName(), Long.class.getName()});

		_finderPathWithPaginationFindByC_DG = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByC_DG",
			new String[] {
				Long.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByC_DG = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByC_DG",
			new String[] {Long.class.getName(), Long.class.getName()},
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.DESGROUPID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByC_DG = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByC_DG",
			new String[] {Long.class.getName(), Long.class.getName()});

		_finderPathWithPaginationFindByCompanyId = new FinderPath(
			OrganizationMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByCompanyId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByCompanyId = new FinderPath(
			OrganizationMapImpl.class,
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
			new String[] {Long.class.getName()},
			OrganizationMapModelImpl.COMPANYID_COLUMN_BITMASK |
			OrganizationMapModelImpl.MODIFIEDDATE_COLUMN_BITMASK);

		_finderPathCountByCompanyId = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByCompanyId", new String[] {Long.class.getName()});
	}

	@Deactivate
	public void deactivate() {
		entityCache.removeCache(OrganizationMapImpl.class.getName());
		finderCache.removeCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.removeCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.removeCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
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

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_ORGANIZATIONMAP =
		"SELECT organizationMap FROM OrganizationMap organizationMap";

	private static final String _SQL_SELECT_ORGANIZATIONMAP_WHERE =
		"SELECT organizationMap FROM OrganizationMap organizationMap WHERE ";

	private static final String _SQL_COUNT_ORGANIZATIONMAP =
		"SELECT COUNT(organizationMap) FROM OrganizationMap organizationMap";

	private static final String _SQL_COUNT_ORGANIZATIONMAP_WHERE =
		"SELECT COUNT(organizationMap) FROM OrganizationMap organizationMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "organizationMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No OrganizationMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No OrganizationMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		OrganizationMapPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

	static {
		try {
			Class.forName(CIPersistenceConstants.class.getName());
		}
		catch (ClassNotFoundException classNotFoundException) {
			throw new ExceptionInInitializerError(classNotFoundException);
		}
	}

}