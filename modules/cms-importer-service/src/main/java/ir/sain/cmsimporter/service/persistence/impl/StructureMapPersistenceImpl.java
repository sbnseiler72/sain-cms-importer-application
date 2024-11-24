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

import ir.sain.cmsimporter.exception.NoSuchStructureMapException;
import ir.sain.cmsimporter.model.StructureMap;
import ir.sain.cmsimporter.model.impl.StructureMapImpl;
import ir.sain.cmsimporter.model.impl.StructureMapModelImpl;
import ir.sain.cmsimporter.service.persistence.StructureMapPersistence;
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
 * The persistence implementation for the structure map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = StructureMapPersistence.class)
public class StructureMapPersistenceImpl
	extends BasePersistenceImpl<StructureMap>
	implements StructureMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>StructureMapUtil</code> to access the structure map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		StructureMapImpl.class.getName();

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
	 * Returns all the structure maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching structure maps
	 */
	@Override
	public List<StructureMap> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<StructureMap> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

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
	@Override
	public List<StructureMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<StructureMap> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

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
	@Override
	public List<StructureMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<StructureMap> orderByComparator,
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

		List<StructureMap> list = null;

		if (useFinderCache) {
			list = (List<StructureMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (StructureMap structureMap : list) {
					if (!uuid.equals(structureMap.getUuid())) {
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

			sb.append(_SQL_SELECT_STRUCTUREMAP_WHERE);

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
				sb.append(StructureMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<StructureMap>)QueryUtil.list(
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
	 * Returns the first structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	@Override
	public StructureMap findByUuid_First(
			String uuid, OrderByComparator<StructureMap> orderByComparator)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchByUuid_First(uuid, orderByComparator);

		if (structureMap != null) {
			return structureMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchStructureMapException(sb.toString());
	}

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchByUuid_First(
		String uuid, OrderByComparator<StructureMap> orderByComparator) {

		List<StructureMap> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	@Override
	public StructureMap findByUuid_Last(
			String uuid, OrderByComparator<StructureMap> orderByComparator)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchByUuid_Last(uuid, orderByComparator);

		if (structureMap != null) {
			return structureMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchStructureMapException(sb.toString());
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchByUuid_Last(
		String uuid, OrderByComparator<StructureMap> orderByComparator) {

		int count = countByUuid(uuid);

		if (count == 0) {
			return null;
		}

		List<StructureMap> list = findByUuid(
			uuid, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the structure maps before and after the current structure map in the ordered set where uuid = &#63;.
	 *
	 * @param structureMapId the primary key of the current structure map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	@Override
	public StructureMap[] findByUuid_PrevAndNext(
			long structureMapId, String uuid,
			OrderByComparator<StructureMap> orderByComparator)
		throws NoSuchStructureMapException {

		uuid = Objects.toString(uuid, "");

		StructureMap structureMap = findByPrimaryKey(structureMapId);

		Session session = null;

		try {
			session = openSession();

			StructureMap[] array = new StructureMapImpl[3];

			array[0] = getByUuid_PrevAndNext(
				session, structureMap, uuid, orderByComparator, true);

			array[1] = structureMap;

			array[2] = getByUuid_PrevAndNext(
				session, structureMap, uuid, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected StructureMap getByUuid_PrevAndNext(
		Session session, StructureMap structureMap, String uuid,
		OrderByComparator<StructureMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_STRUCTUREMAP_WHERE);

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
			sb.append(StructureMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(structureMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<StructureMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the structure maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (StructureMap structureMap :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(structureMap);
		}
	}

	/**
	 * Returns the number of structure maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching structure maps
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_STRUCTUREMAP_WHERE);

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
		"structureMap.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(structureMap.uuid IS NULL OR structureMap.uuid = '')";

	private FinderPath _finderPathWithPaginationFindByUuid_C;
	private FinderPath _finderPathWithoutPaginationFindByUuid_C;
	private FinderPath _finderPathCountByUuid_C;

	/**
	 * Returns all the structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching structure maps
	 */
	@Override
	public List<StructureMap> findByUuid_C(String uuid, long companyId) {
		return findByUuid_C(
			uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return findByUuid_C(uuid, companyId, start, end, null);
	}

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
	@Override
	public List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<StructureMap> orderByComparator) {

		return findByUuid_C(
			uuid, companyId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<StructureMap> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<StructureMap> orderByComparator,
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

		List<StructureMap> list = null;

		if (useFinderCache) {
			list = (List<StructureMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (StructureMap structureMap : list) {
					if (!uuid.equals(structureMap.getUuid()) ||
						(companyId != structureMap.getCompanyId())) {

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

			sb.append(_SQL_SELECT_STRUCTUREMAP_WHERE);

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
				sb.append(StructureMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<StructureMap>)QueryUtil.list(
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
	 * Returns the first structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	@Override
	public StructureMap findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<StructureMap> orderByComparator)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchByUuid_C_First(
			uuid, companyId, orderByComparator);

		if (structureMap != null) {
			return structureMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchStructureMapException(sb.toString());
	}

	/**
	 * Returns the first structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<StructureMap> orderByComparator) {

		List<StructureMap> list = findByUuid_C(
			uuid, companyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	@Override
	public StructureMap findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<StructureMap> orderByComparator)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);

		if (structureMap != null) {
			return structureMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchStructureMapException(sb.toString());
	}

	/**
	 * Returns the last structure map in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<StructureMap> orderByComparator) {

		int count = countByUuid_C(uuid, companyId);

		if (count == 0) {
			return null;
		}

		List<StructureMap> list = findByUuid_C(
			uuid, companyId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public StructureMap[] findByUuid_C_PrevAndNext(
			long structureMapId, String uuid, long companyId,
			OrderByComparator<StructureMap> orderByComparator)
		throws NoSuchStructureMapException {

		uuid = Objects.toString(uuid, "");

		StructureMap structureMap = findByPrimaryKey(structureMapId);

		Session session = null;

		try {
			session = openSession();

			StructureMap[] array = new StructureMapImpl[3];

			array[0] = getByUuid_C_PrevAndNext(
				session, structureMap, uuid, companyId, orderByComparator,
				true);

			array[1] = structureMap;

			array[2] = getByUuid_C_PrevAndNext(
				session, structureMap, uuid, companyId, orderByComparator,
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

	protected StructureMap getByUuid_C_PrevAndNext(
		Session session, StructureMap structureMap, String uuid, long companyId,
		OrderByComparator<StructureMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_STRUCTUREMAP_WHERE);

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
			sb.append(StructureMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(structureMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<StructureMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the structure maps where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	@Override
	public void removeByUuid_C(String uuid, long companyId) {
		for (StructureMap structureMap :
				findByUuid_C(
					uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(structureMap);
		}
	}

	/**
	 * Returns the number of structure maps where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching structure maps
	 */
	@Override
	public int countByUuid_C(String uuid, long companyId) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid_C;

		Object[] finderArgs = new Object[] {uuid, companyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_STRUCTUREMAP_WHERE);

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
		"structureMap.uuid = ? AND ";

	private static final String _FINDER_COLUMN_UUID_C_UUID_3 =
		"(structureMap.uuid IS NULL OR structureMap.uuid = '') AND ";

	private static final String _FINDER_COLUMN_UUID_C_COMPANYID_2 =
		"structureMap.companyId = ?";

	private FinderPath _finderPathFetchBySG_SS;
	private FinderPath _finderPathCountBySG_SS;

	/**
	 * Returns the structure map where srcStructureId = &#63; and srcGroupId = &#63; or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	@Override
	public StructureMap findBySG_SS(String srcStructureId, String srcGroupId)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchBySG_SS(srcStructureId, srcGroupId);

		if (structureMap == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("srcStructureId=");
			sb.append(srcStructureId);

			sb.append(", srcGroupId=");
			sb.append(srcGroupId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchStructureMapException(sb.toString());
		}

		return structureMap;
	}

	/**
	 * Returns the structure map where srcStructureId = &#63; and srcGroupId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchBySG_SS(String srcStructureId, String srcGroupId) {
		return fetchBySG_SS(srcStructureId, srcGroupId, true);
	}

	/**
	 * Returns the structure map where srcStructureId = &#63; and srcGroupId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchBySG_SS(
		String srcStructureId, String srcGroupId, boolean useFinderCache) {

		srcStructureId = Objects.toString(srcStructureId, "");
		srcGroupId = Objects.toString(srcGroupId, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {srcStructureId, srcGroupId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchBySG_SS, finderArgs, this);
		}

		if (result instanceof StructureMap) {
			StructureMap structureMap = (StructureMap)result;

			if (!Objects.equals(
					srcStructureId, structureMap.getSrcStructureId()) ||
				!Objects.equals(srcGroupId, structureMap.getSrcGroupId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_STRUCTUREMAP_WHERE);

			boolean bindSrcStructureId = false;

			if (srcStructureId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SS_SRCSTRUCTUREID_3);
			}
			else {
				bindSrcStructureId = true;

				sb.append(_FINDER_COLUMN_SG_SS_SRCSTRUCTUREID_2);
			}

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SS_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SS_SRCGROUPID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcStructureId) {
					queryPos.add(srcStructureId);
				}

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				List<StructureMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchBySG_SS, finderArgs, list);
					}
				}
				else {
					StructureMap structureMap = list.get(0);

					result = structureMap;

					cacheResult(structureMap);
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
			return (StructureMap)result;
		}
	}

	/**
	 * Removes the structure map where srcStructureId = &#63; and srcGroupId = &#63; from the database.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the structure map that was removed
	 */
	@Override
	public StructureMap removeBySG_SS(String srcStructureId, String srcGroupId)
		throws NoSuchStructureMapException {

		StructureMap structureMap = findBySG_SS(srcStructureId, srcGroupId);

		return remove(structureMap);
	}

	/**
	 * Returns the number of structure maps where srcStructureId = &#63; and srcGroupId = &#63;.
	 *
	 * @param srcStructureId the src structure ID
	 * @param srcGroupId the src group ID
	 * @return the number of matching structure maps
	 */
	@Override
	public int countBySG_SS(String srcStructureId, String srcGroupId) {
		srcStructureId = Objects.toString(srcStructureId, "");
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySG_SS;

		Object[] finderArgs = new Object[] {srcStructureId, srcGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_STRUCTUREMAP_WHERE);

			boolean bindSrcStructureId = false;

			if (srcStructureId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SS_SRCSTRUCTUREID_3);
			}
			else {
				bindSrcStructureId = true;

				sb.append(_FINDER_COLUMN_SG_SS_SRCSTRUCTUREID_2);
			}

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SS_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SS_SRCGROUPID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcStructureId) {
					queryPos.add(srcStructureId);
				}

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

	private static final String _FINDER_COLUMN_SG_SS_SRCSTRUCTUREID_2 =
		"structureMap.srcStructureId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SS_SRCSTRUCTUREID_3 =
		"(structureMap.srcStructureId IS NULL OR structureMap.srcStructureId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SS_SRCGROUPID_2 =
		"structureMap.srcGroupId = ?";

	private static final String _FINDER_COLUMN_SG_SS_SRCGROUPID_3 =
		"(structureMap.srcGroupId IS NULL OR structureMap.srcGroupId = '')";

	private FinderPath _finderPathFetchByDG_DS;
	private FinderPath _finderPathCountByDG_DS;

	/**
	 * Returns the structure map where desStructureId = &#63; and desGroupId = &#63; or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the matching structure map
	 * @throws NoSuchStructureMapException if a matching structure map could not be found
	 */
	@Override
	public StructureMap findByDG_DS(long desStructureId, long desGroupId)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchByDG_DS(desStructureId, desGroupId);

		if (structureMap == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("desStructureId=");
			sb.append(desStructureId);

			sb.append(", desGroupId=");
			sb.append(desGroupId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchStructureMapException(sb.toString());
		}

		return structureMap;
	}

	/**
	 * Returns the structure map where desStructureId = &#63; and desGroupId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchByDG_DS(long desStructureId, long desGroupId) {
		return fetchByDG_DS(desStructureId, desGroupId, true);
	}

	/**
	 * Returns the structure map where desStructureId = &#63; and desGroupId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public StructureMap fetchByDG_DS(
		long desStructureId, long desGroupId, boolean useFinderCache) {

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {desStructureId, desGroupId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchByDG_DS, finderArgs, this);
		}

		if (result instanceof StructureMap) {
			StructureMap structureMap = (StructureMap)result;

			if ((desStructureId != structureMap.getDesStructureId()) ||
				(desGroupId != structureMap.getDesGroupId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_STRUCTUREMAP_WHERE);

			sb.append(_FINDER_COLUMN_DG_DS_DESSTRUCTUREID_2);

			sb.append(_FINDER_COLUMN_DG_DS_DESGROUPID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desStructureId);

				queryPos.add(desGroupId);

				List<StructureMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchByDG_DS, finderArgs, list);
					}
				}
				else {
					StructureMap structureMap = list.get(0);

					result = structureMap;

					cacheResult(structureMap);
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
			return (StructureMap)result;
		}
	}

	/**
	 * Removes the structure map where desStructureId = &#63; and desGroupId = &#63; from the database.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the structure map that was removed
	 */
	@Override
	public StructureMap removeByDG_DS(long desStructureId, long desGroupId)
		throws NoSuchStructureMapException {

		StructureMap structureMap = findByDG_DS(desStructureId, desGroupId);

		return remove(structureMap);
	}

	/**
	 * Returns the number of structure maps where desStructureId = &#63; and desGroupId = &#63;.
	 *
	 * @param desStructureId the des structure ID
	 * @param desGroupId the des group ID
	 * @return the number of matching structure maps
	 */
	@Override
	public int countByDG_DS(long desStructureId, long desGroupId) {
		FinderPath finderPath = _finderPathCountByDG_DS;

		Object[] finderArgs = new Object[] {desStructureId, desGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_STRUCTUREMAP_WHERE);

			sb.append(_FINDER_COLUMN_DG_DS_DESSTRUCTUREID_2);

			sb.append(_FINDER_COLUMN_DG_DS_DESGROUPID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desStructureId);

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

	private static final String _FINDER_COLUMN_DG_DS_DESSTRUCTUREID_2 =
		"structureMap.desStructureId = ? AND ";

	private static final String _FINDER_COLUMN_DG_DS_DESGROUPID_2 =
		"structureMap.desGroupId = ?";

	public StructureMapPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(StructureMap.class);

		setModelImplClass(StructureMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the structure map in the entity cache if it is enabled.
	 *
	 * @param structureMap the structure map
	 */
	@Override
	public void cacheResult(StructureMap structureMap) {
		entityCache.putResult(
			StructureMapImpl.class, structureMap.getPrimaryKey(), structureMap);

		finderCache.putResult(
			_finderPathFetchBySG_SS,
			new Object[] {
				structureMap.getSrcStructureId(), structureMap.getSrcGroupId()
			},
			structureMap);

		finderCache.putResult(
			_finderPathFetchByDG_DS,
			new Object[] {
				structureMap.getDesStructureId(), structureMap.getDesGroupId()
			},
			structureMap);
	}

	/**
	 * Caches the structure maps in the entity cache if it is enabled.
	 *
	 * @param structureMaps the structure maps
	 */
	@Override
	public void cacheResult(List<StructureMap> structureMaps) {
		for (StructureMap structureMap : structureMaps) {
			if (entityCache.getResult(
					StructureMapImpl.class, structureMap.getPrimaryKey()) ==
						null) {

				cacheResult(structureMap);
			}
		}
	}

	/**
	 * Clears the cache for all structure maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(StructureMapImpl.class);

		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the structure map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(StructureMap structureMap) {
		entityCache.removeResult(StructureMapImpl.class, structureMap);
	}

	@Override
	public void clearCache(List<StructureMap> structureMaps) {
		for (StructureMap structureMap : structureMaps) {
			entityCache.removeResult(StructureMapImpl.class, structureMap);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(StructureMapImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		StructureMapModelImpl structureMapModelImpl) {

		Object[] args = new Object[] {
			structureMapModelImpl.getSrcStructureId(),
			structureMapModelImpl.getSrcGroupId()
		};

		finderCache.putResult(
			_finderPathCountBySG_SS, args, Long.valueOf(1), false);
		finderCache.putResult(
			_finderPathFetchBySG_SS, args, structureMapModelImpl, false);

		args = new Object[] {
			structureMapModelImpl.getDesStructureId(),
			structureMapModelImpl.getDesGroupId()
		};

		finderCache.putResult(
			_finderPathCountByDG_DS, args, Long.valueOf(1), false);
		finderCache.putResult(
			_finderPathFetchByDG_DS, args, structureMapModelImpl, false);
	}

	/**
	 * Creates a new structure map with the primary key. Does not add the structure map to the database.
	 *
	 * @param structureMapId the primary key for the new structure map
	 * @return the new structure map
	 */
	@Override
	public StructureMap create(long structureMapId) {
		StructureMap structureMap = new StructureMapImpl();

		structureMap.setNew(true);
		structureMap.setPrimaryKey(structureMapId);

		String uuid = PortalUUIDUtil.generate();

		structureMap.setUuid(uuid);

		structureMap.setCompanyId(CompanyThreadLocal.getCompanyId());

		return structureMap;
	}

	/**
	 * Removes the structure map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map that was removed
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	@Override
	public StructureMap remove(long structureMapId)
		throws NoSuchStructureMapException {

		return remove((Serializable)structureMapId);
	}

	/**
	 * Removes the structure map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the structure map
	 * @return the structure map that was removed
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	@Override
	public StructureMap remove(Serializable primaryKey)
		throws NoSuchStructureMapException {

		Session session = null;

		try {
			session = openSession();

			StructureMap structureMap = (StructureMap)session.get(
				StructureMapImpl.class, primaryKey);

			if (structureMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchStructureMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(structureMap);
		}
		catch (NoSuchStructureMapException noSuchEntityException) {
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
	protected StructureMap removeImpl(StructureMap structureMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(structureMap)) {
				structureMap = (StructureMap)session.get(
					StructureMapImpl.class, structureMap.getPrimaryKeyObj());
			}

			if (structureMap != null) {
				session.delete(structureMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (structureMap != null) {
			clearCache(structureMap);
		}

		return structureMap;
	}

	@Override
	public StructureMap updateImpl(StructureMap structureMap) {
		boolean isNew = structureMap.isNew();

		if (!(structureMap instanceof StructureMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(structureMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					structureMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in structureMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom StructureMap implementation " +
					structureMap.getClass());
		}

		StructureMapModelImpl structureMapModelImpl =
			(StructureMapModelImpl)structureMap;

		if (Validator.isNull(structureMap.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			structureMap.setUuid(uuid);
		}

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (structureMap.getCreateDate() == null)) {
			if (serviceContext == null) {
				structureMap.setCreateDate(date);
			}
			else {
				structureMap.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!structureMapModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				structureMap.setModifiedDate(date);
			}
			else {
				structureMap.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(structureMap);
			}
			else {
				structureMap = (StructureMap)session.merge(structureMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			StructureMapImpl.class, structureMapModelImpl, false, true);

		cacheUniqueFindersCache(structureMapModelImpl);

		if (isNew) {
			structureMap.setNew(false);
		}

		structureMap.resetOriginalValues();

		return structureMap;
	}

	/**
	 * Returns the structure map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the structure map
	 * @return the structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	@Override
	public StructureMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchStructureMapException {

		StructureMap structureMap = fetchByPrimaryKey(primaryKey);

		if (structureMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchStructureMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return structureMap;
	}

	/**
	 * Returns the structure map with the primary key or throws a <code>NoSuchStructureMapException</code> if it could not be found.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map
	 * @throws NoSuchStructureMapException if a structure map with the primary key could not be found
	 */
	@Override
	public StructureMap findByPrimaryKey(long structureMapId)
		throws NoSuchStructureMapException {

		return findByPrimaryKey((Serializable)structureMapId);
	}

	/**
	 * Returns the structure map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map, or <code>null</code> if a structure map with the primary key could not be found
	 */
	@Override
	public StructureMap fetchByPrimaryKey(long structureMapId) {
		return fetchByPrimaryKey((Serializable)structureMapId);
	}

	/**
	 * Returns all the structure maps.
	 *
	 * @return the structure maps
	 */
	@Override
	public List<StructureMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<StructureMap> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<StructureMap> findAll(
		int start, int end, OrderByComparator<StructureMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<StructureMap> findAll(
		int start, int end, OrderByComparator<StructureMap> orderByComparator,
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

		List<StructureMap> list = null;

		if (useFinderCache) {
			list = (List<StructureMap>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_STRUCTUREMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_STRUCTUREMAP;

				sql = sql.concat(StructureMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<StructureMap>)QueryUtil.list(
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
	 * Removes all the structure maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (StructureMap structureMap : findAll()) {
			remove(structureMap);
		}
	}

	/**
	 * Returns the number of structure maps.
	 *
	 * @return the number of structure maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_STRUCTUREMAP);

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
		return "structureMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_STRUCTUREMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return StructureMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the structure map persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new StructureMapModelArgumentsResolver(),
			MapUtil.singletonDictionary(
				"model.class.name", StructureMap.class.getName()));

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

		_finderPathFetchBySG_SS = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBySG_SS",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcStructureId", "srcGroupId"}, true);

		_finderPathCountBySG_SS = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_SS",
			new String[] {String.class.getName(), String.class.getName()},
			new String[] {"srcStructureId", "srcGroupId"}, false);

		_finderPathFetchByDG_DS = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByDG_DS",
			new String[] {Long.class.getName(), Long.class.getName()},
			new String[] {"desStructureId", "desGroupId"}, true);

		_finderPathCountByDG_DS = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByDG_DS",
			new String[] {Long.class.getName(), Long.class.getName()},
			new String[] {"desStructureId", "desGroupId"}, false);
	}

	@Deactivate
	public void deactivate() {
		entityCache.removeCache(StructureMapImpl.class.getName());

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

	private static final String _SQL_SELECT_STRUCTUREMAP =
		"SELECT structureMap FROM StructureMap structureMap";

	private static final String _SQL_SELECT_STRUCTUREMAP_WHERE =
		"SELECT structureMap FROM StructureMap structureMap WHERE ";

	private static final String _SQL_COUNT_STRUCTUREMAP =
		"SELECT COUNT(structureMap) FROM StructureMap structureMap";

	private static final String _SQL_COUNT_STRUCTUREMAP_WHERE =
		"SELECT COUNT(structureMap) FROM StructureMap structureMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "structureMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No StructureMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No StructureMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		StructureMapPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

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

	private static class StructureMapModelArgumentsResolver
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

			StructureMapModelImpl structureMapModelImpl =
				(StructureMapModelImpl)baseModel;

			long columnBitmask = structureMapModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(structureMapModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						structureMapModelImpl.getColumnBitmask(columnName);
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
				return _getValue(structureMapModelImpl, columnNames, original);
			}

			return null;
		}

		private static Object[] _getValue(
			StructureMapModelImpl structureMapModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] = structureMapModelImpl.getColumnOriginalValue(
						columnName);
				}
				else {
					arguments[i] = structureMapModelImpl.getColumnValue(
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

			orderByColumnsBitmask |= StructureMapModelImpl.getColumnBitmask(
				"companyId");
			orderByColumnsBitmask |= StructureMapModelImpl.getColumnBitmask(
				"modifiedDate");

			_ORDER_BY_COLUMNS_BITMASK = orderByColumnsBitmask;
		}

	}

}