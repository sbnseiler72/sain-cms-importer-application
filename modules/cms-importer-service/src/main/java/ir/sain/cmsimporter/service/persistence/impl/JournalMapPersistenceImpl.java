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
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.uuid.PortalUUIDUtil;

import ir.sain.cmsimporter.exception.NoSuchJournalMapException;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.impl.JournalMapImpl;
import ir.sain.cmsimporter.model.impl.JournalMapModelImpl;
import ir.sain.cmsimporter.service.persistence.JournalMapPersistence;
import ir.sain.cmsimporter.service.persistence.impl.constants.CIPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the journal map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = JournalMapPersistence.class)
public class JournalMapPersistenceImpl
	extends BasePersistenceImpl<JournalMap> implements JournalMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>JournalMapUtil</code> to access the journal map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		JournalMapImpl.class.getName();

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
	 * Returns all the journal maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
	}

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
	@Override
	public List<JournalMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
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

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!uuid.equals(journalMap.getUuid())) {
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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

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
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findByUuid_First(
			String uuid, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchByUuid_First(uuid, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchByUuid_First(
		String uuid, OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findByUuid_Last(
			String uuid, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchByUuid_Last(uuid, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchByUuid_Last(
		String uuid, OrderByComparator<JournalMap> orderByComparator) {

		int count = countByUuid(uuid);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findByUuid(
			uuid, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where uuid = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap[] findByUuid_PrevAndNext(
			long journalMapId, String uuid,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		uuid = Objects.toString(uuid, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getByUuid_PrevAndNext(
				session, journalMap, uuid, orderByComparator, true);

			array[1] = journalMap;

			array[2] = getByUuid_PrevAndNext(
				session, journalMap, uuid, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected JournalMap getByUuid_PrevAndNext(
		Session session, JournalMap journalMap, String uuid,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (JournalMap journalMap :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching journal maps
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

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
		"journalMap.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(journalMap.uuid IS NULL OR journalMap.uuid = '')";

	private FinderPath _finderPathWithPaginationFindBysrcGroupId;
	private FinderPath _finderPathWithoutPaginationFindBysrcGroupId;
	private FinderPath _finderPathCountBysrcGroupId;

	/**
	 * Returns all the journal maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBysrcGroupId(String srcGroupId) {
		return findBysrcGroupId(
			srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end) {

		return findBysrcGroupId(srcGroupId, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBysrcGroupId(
			srcGroupId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBysrcGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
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

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!srcGroupId.equals(journalMap.getSrcGroupId())) {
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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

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
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBysrcGroupId_First(
			String srcGroupId, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBysrcGroupId_First(
			srcGroupId, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBysrcGroupId_First(
		String srcGroupId, OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBysrcGroupId(
			srcGroupId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBysrcGroupId_Last(
			String srcGroupId, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBysrcGroupId_Last(
			srcGroupId, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBysrcGroupId_Last(
		String srcGroupId, OrderByComparator<JournalMap> orderByComparator) {

		int count = countBysrcGroupId(srcGroupId);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBysrcGroupId(
			srcGroupId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap[] findBysrcGroupId_PrevAndNext(
			long journalMapId, String srcGroupId,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBysrcGroupId_PrevAndNext(
				session, journalMap, srcGroupId, orderByComparator, true);

			array[1] = journalMap;

			array[2] = getBysrcGroupId_PrevAndNext(
				session, journalMap, srcGroupId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected JournalMap getBysrcGroupId_PrevAndNext(
		Session session, JournalMap journalMap, String srcGroupId,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	@Override
	public void removeBysrcGroupId(String srcGroupId) {
		for (JournalMap journalMap :
				findBysrcGroupId(
					srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBysrcGroupId(String srcGroupId) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBysrcGroupId;

		Object[] finderArgs = new Object[] {srcGroupId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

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
		"journalMap.srcGroupId = ?";

	private static final String _FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3 =
		"(journalMap.srcGroupId IS NULL OR journalMap.srcGroupId = '')";

	private FinderPath _finderPathWithPaginationFindBydesJournalId;
	private FinderPath _finderPathWithoutPaginationFindBydesJournalId;
	private FinderPath _finderPathCountBydesJournalId;

	/**
	 * Returns all the journal maps where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBydesJournalId(long desJournalId) {
		return findBydesJournalId(
			desJournalId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end) {

		return findBydesJournalId(desJournalId, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBydesJournalId(
			desJournalId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBydesJournalId(
		long desJournalId, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBydesJournalId;
				finderArgs = new Object[] {desJournalId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBydesJournalId;
			finderArgs = new Object[] {
				desJournalId, start, end, orderByComparator
			};
		}

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (desJournalId != journalMap.getDesJournalId()) {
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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			sb.append(_FINDER_COLUMN_DESJOURNALID_DESJOURNALID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desJournalId);

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBydesJournalId_First(
			long desJournalId, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBydesJournalId_First(
			desJournalId, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("desJournalId=");
		sb.append(desJournalId);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBydesJournalId_First(
		long desJournalId, OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBydesJournalId(
			desJournalId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBydesJournalId_Last(
			long desJournalId, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBydesJournalId_Last(
			desJournalId, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("desJournalId=");
		sb.append(desJournalId);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBydesJournalId_Last(
		long desJournalId, OrderByComparator<JournalMap> orderByComparator) {

		int count = countBydesJournalId(desJournalId);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBydesJournalId(
			desJournalId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where desJournalId = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param desJournalId the des journal ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap[] findBydesJournalId_PrevAndNext(
			long journalMapId, long desJournalId,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBydesJournalId_PrevAndNext(
				session, journalMap, desJournalId, orderByComparator, true);

			array[1] = journalMap;

			array[2] = getBydesJournalId_PrevAndNext(
				session, journalMap, desJournalId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected JournalMap getBydesJournalId_PrevAndNext(
		Session session, JournalMap journalMap, long desJournalId,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

		sb.append(_FINDER_COLUMN_DESJOURNALID_DESJOURNALID_2);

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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(desJournalId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where desJournalId = &#63; from the database.
	 *
	 * @param desJournalId the des journal ID
	 */
	@Override
	public void removeBydesJournalId(long desJournalId) {
		for (JournalMap journalMap :
				findBydesJournalId(
					desJournalId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where desJournalId = &#63;.
	 *
	 * @param desJournalId the des journal ID
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBydesJournalId(long desJournalId) {
		FinderPath finderPath = _finderPathCountBydesJournalId;

		Object[] finderArgs = new Object[] {desJournalId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

			sb.append(_FINDER_COLUMN_DESJOURNALID_DESJOURNALID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desJournalId);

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

	private static final String _FINDER_COLUMN_DESJOURNALID_DESJOURNALID_2 =
		"journalMap.desJournalId = ?";

	private FinderPath _finderPathWithPaginationFindBySG_S_T;
	private FinderPath _finderPathWithoutPaginationFindBySG_S_T;
	private FinderPath _finderPathCountBySG_S_T;

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type) {

		return findBySG_S_T(
			srcGroupId, status, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
			null);
	}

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
	@Override
	public List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end) {

		return findBySG_S_T(srcGroupId, status, type, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBySG_S_T(
			srcGroupId, status, type, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBySG_S_T(
		String srcGroupId, int status, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_S_T;
				finderArgs = new Object[] {srcGroupId, status, type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_S_T;
			finderArgs = new Object[] {
				srcGroupId, status, type, start, end, orderByComparator
			};
		}

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!srcGroupId.equals(journalMap.getSrcGroupId()) ||
						(status != journalMap.getStatus()) ||
						!type.equals(journalMap.getType())) {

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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_S_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_S_T_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_S_T_STATUS_2);

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_S_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SG_S_T_TYPE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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

				queryPos.add(status);

				if (bindType) {
					queryPos.add(type);
				}

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySG_S_T_First(
			String srcGroupId, int status, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySG_S_T_First(
			srcGroupId, status, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", status=");
		sb.append(status);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySG_S_T_First(
		String srcGroupId, int status, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBySG_S_T(
			srcGroupId, status, type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap findBySG_S_T_Last(
			String srcGroupId, int status, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySG_S_T_Last(
			srcGroupId, status, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", status=");
		sb.append(status);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySG_S_T_Last(
		String srcGroupId, int status, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		int count = countBySG_S_T(srcGroupId, status, type);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBySG_S_T(
			srcGroupId, status, type, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap[] findBySG_S_T_PrevAndNext(
			long journalMapId, String srcGroupId, int status, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		type = Objects.toString(type, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBySG_S_T_PrevAndNext(
				session, journalMap, srcGroupId, status, type,
				orderByComparator, true);

			array[1] = journalMap;

			array[2] = getBySG_S_T_PrevAndNext(
				session, journalMap, srcGroupId, status, type,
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

	protected JournalMap getBySG_S_T_PrevAndNext(
		Session session, JournalMap journalMap, String srcGroupId, int status,
		String type, OrderByComparator<JournalMap> orderByComparator,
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

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_S_T_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_S_T_SRCGROUPID_2);
		}

		sb.append(_FINDER_COLUMN_SG_S_T_STATUS_2);

		boolean bindType = false;

		if (type.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_S_T_TYPE_3);
		}
		else {
			bindType = true;

			sb.append(_FINDER_COLUMN_SG_S_T_TYPE_2);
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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		queryPos.add(status);

		if (bindType) {
			queryPos.add(type);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and status = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 */
	@Override
	public void removeBySG_S_T(String srcGroupId, int status, String type) {
		for (JournalMap journalMap :
				findBySG_S_T(
					srcGroupId, status, type, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and status = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param status the status
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBySG_S_T(String srcGroupId, int status, String type) {
		srcGroupId = Objects.toString(srcGroupId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = _finderPathCountBySG_S_T;

		Object[] finderArgs = new Object[] {srcGroupId, status, type};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_S_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_S_T_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_S_T_STATUS_2);

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_S_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SG_S_T_TYPE_2);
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

				queryPos.add(status);

				if (bindType) {
					queryPos.add(type);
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

	private static final String _FINDER_COLUMN_SG_S_T_SRCGROUPID_2 =
		"journalMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_S_T_SRCGROUPID_3 =
		"(journalMap.srcGroupId IS NULL OR journalMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_S_T_STATUS_2 =
		"journalMap.status = ? AND ";

	private static final String _FINDER_COLUMN_SG_S_T_TYPE_2 =
		"journalMap.type = ?";

	private static final String _FINDER_COLUMN_SG_S_T_TYPE_3 =
		"(journalMap.type IS NULL OR journalMap.type = '')";

	private FinderPath _finderPathWithPaginationFindBySJ_T;
	private FinderPath _finderPathWithoutPaginationFindBySJ_T;
	private FinderPath _finderPathCountBySJ_T;

	/**
	 * Returns all the journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBySJ_T(String srcJournalId, String type) {
		return findBySJ_T(
			srcJournalId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end) {

		return findBySJ_T(srcJournalId, type, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBySJ_T(
			srcJournalId, type, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBySJ_T(
		String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		srcJournalId = Objects.toString(srcJournalId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySJ_T;
				finderArgs = new Object[] {srcJournalId, type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySJ_T;
			finderArgs = new Object[] {
				srcJournalId, type, start, end, orderByComparator
			};
		}

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!srcJournalId.equals(journalMap.getSrcJournalId()) ||
						!type.equals(journalMap.getType())) {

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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			boolean bindSrcJournalId = false;

			if (srcJournalId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SJ_T_SRCJOURNALID_3);
			}
			else {
				bindSrcJournalId = true;

				sb.append(_FINDER_COLUMN_SJ_T_SRCJOURNALID_2);
			}

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SJ_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SJ_T_TYPE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcJournalId) {
					queryPos.add(srcJournalId);
				}

				if (bindType) {
					queryPos.add(type);
				}

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySJ_T_First(
			String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySJ_T_First(
			srcJournalId, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcJournalId=");
		sb.append(srcJournalId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySJ_T_First(
		String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBySJ_T(
			srcJournalId, type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySJ_T_Last(
			String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySJ_T_Last(
			srcJournalId, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcJournalId=");
		sb.append(srcJournalId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySJ_T_Last(
		String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		int count = countBySJ_T(srcJournalId, type);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBySJ_T(
			srcJournalId, type, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap[] findBySJ_T_PrevAndNext(
			long journalMapId, String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		srcJournalId = Objects.toString(srcJournalId, "");
		type = Objects.toString(type, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBySJ_T_PrevAndNext(
				session, journalMap, srcJournalId, type, orderByComparator,
				true);

			array[1] = journalMap;

			array[2] = getBySJ_T_PrevAndNext(
				session, journalMap, srcJournalId, type, orderByComparator,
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

	protected JournalMap getBySJ_T_PrevAndNext(
		Session session, JournalMap journalMap, String srcJournalId,
		String type, OrderByComparator<JournalMap> orderByComparator,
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

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

		boolean bindSrcJournalId = false;

		if (srcJournalId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SJ_T_SRCJOURNALID_3);
		}
		else {
			bindSrcJournalId = true;

			sb.append(_FINDER_COLUMN_SJ_T_SRCJOURNALID_2);
		}

		boolean bindType = false;

		if (type.isEmpty()) {
			sb.append(_FINDER_COLUMN_SJ_T_TYPE_3);
		}
		else {
			bindType = true;

			sb.append(_FINDER_COLUMN_SJ_T_TYPE_2);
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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcJournalId) {
			queryPos.add(srcJournalId);
		}

		if (bindType) {
			queryPos.add(type);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where srcJournalId = &#63; and type = &#63; from the database.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 */
	@Override
	public void removeBySJ_T(String srcJournalId, String type) {
		for (JournalMap journalMap :
				findBySJ_T(
					srcJournalId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBySJ_T(String srcJournalId, String type) {
		srcJournalId = Objects.toString(srcJournalId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = _finderPathCountBySJ_T;

		Object[] finderArgs = new Object[] {srcJournalId, type};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

			boolean bindSrcJournalId = false;

			if (srcJournalId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SJ_T_SRCJOURNALID_3);
			}
			else {
				bindSrcJournalId = true;

				sb.append(_FINDER_COLUMN_SJ_T_SRCJOURNALID_2);
			}

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SJ_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SJ_T_TYPE_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcJournalId) {
					queryPos.add(srcJournalId);
				}

				if (bindType) {
					queryPos.add(type);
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

	private static final String _FINDER_COLUMN_SJ_T_SRCJOURNALID_2 =
		"journalMap.srcJournalId = ? AND ";

	private static final String _FINDER_COLUMN_SJ_T_SRCJOURNALID_3 =
		"(journalMap.srcJournalId IS NULL OR journalMap.srcJournalId = '') AND ";

	private static final String _FINDER_COLUMN_SJ_T_TYPE_2 =
		"journalMap.type = ?";

	private static final String _FINDER_COLUMN_SJ_T_TYPE_3 =
		"(journalMap.type IS NULL OR journalMap.type = '')";

	private FinderPath _finderPathWithPaginationFindBySJ_S;
	private FinderPath _finderPathWithoutPaginationFindBySJ_S;
	private FinderPath _finderPathCountBySJ_S;

	/**
	 * Returns all the journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBySJ_S(String srcJournalId, int status) {
		return findBySJ_S(
			srcJournalId, status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end) {

		return findBySJ_S(srcJournalId, status, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBySJ_S(
			srcJournalId, status, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBySJ_S(
		String srcJournalId, int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		srcJournalId = Objects.toString(srcJournalId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySJ_S;
				finderArgs = new Object[] {srcJournalId, status};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySJ_S;
			finderArgs = new Object[] {
				srcJournalId, status, start, end, orderByComparator
			};
		}

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!srcJournalId.equals(journalMap.getSrcJournalId()) ||
						(status != journalMap.getStatus())) {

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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			boolean bindSrcJournalId = false;

			if (srcJournalId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SJ_S_SRCJOURNALID_3);
			}
			else {
				bindSrcJournalId = true;

				sb.append(_FINDER_COLUMN_SJ_S_SRCJOURNALID_2);
			}

			sb.append(_FINDER_COLUMN_SJ_S_STATUS_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcJournalId) {
					queryPos.add(srcJournalId);
				}

				queryPos.add(status);

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySJ_S_First(
			String srcJournalId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySJ_S_First(
			srcJournalId, status, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcJournalId=");
		sb.append(srcJournalId);

		sb.append(", status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySJ_S_First(
		String srcJournalId, int status,
		OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBySJ_S(
			srcJournalId, status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySJ_S_Last(
			String srcJournalId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySJ_S_Last(
			srcJournalId, status, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcJournalId=");
		sb.append(srcJournalId);

		sb.append(", status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySJ_S_Last(
		String srcJournalId, int status,
		OrderByComparator<JournalMap> orderByComparator) {

		int count = countBySJ_S(srcJournalId, status);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBySJ_S(
			srcJournalId, status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap[] findBySJ_S_PrevAndNext(
			long journalMapId, String srcJournalId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		srcJournalId = Objects.toString(srcJournalId, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBySJ_S_PrevAndNext(
				session, journalMap, srcJournalId, status, orderByComparator,
				true);

			array[1] = journalMap;

			array[2] = getBySJ_S_PrevAndNext(
				session, journalMap, srcJournalId, status, orderByComparator,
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

	protected JournalMap getBySJ_S_PrevAndNext(
		Session session, JournalMap journalMap, String srcJournalId, int status,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

		boolean bindSrcJournalId = false;

		if (srcJournalId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SJ_S_SRCJOURNALID_3);
		}
		else {
			bindSrcJournalId = true;

			sb.append(_FINDER_COLUMN_SJ_S_SRCJOURNALID_2);
		}

		sb.append(_FINDER_COLUMN_SJ_S_STATUS_2);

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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcJournalId) {
			queryPos.add(srcJournalId);
		}

		queryPos.add(status);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where srcJournalId = &#63; and status = &#63; from the database.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 */
	@Override
	public void removeBySJ_S(String srcJournalId, int status) {
		for (JournalMap journalMap :
				findBySJ_S(
					srcJournalId, status, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where srcJournalId = &#63; and status = &#63;.
	 *
	 * @param srcJournalId the src journal ID
	 * @param status the status
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBySJ_S(String srcJournalId, int status) {
		srcJournalId = Objects.toString(srcJournalId, "");

		FinderPath finderPath = _finderPathCountBySJ_S;

		Object[] finderArgs = new Object[] {srcJournalId, status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

			boolean bindSrcJournalId = false;

			if (srcJournalId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SJ_S_SRCJOURNALID_3);
			}
			else {
				bindSrcJournalId = true;

				sb.append(_FINDER_COLUMN_SJ_S_SRCJOURNALID_2);
			}

			sb.append(_FINDER_COLUMN_SJ_S_STATUS_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcJournalId) {
					queryPos.add(srcJournalId);
				}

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

	private static final String _FINDER_COLUMN_SJ_S_SRCJOURNALID_2 =
		"journalMap.srcJournalId = ? AND ";

	private static final String _FINDER_COLUMN_SJ_S_SRCJOURNALID_3 =
		"(journalMap.srcJournalId IS NULL OR journalMap.srcJournalId = '') AND ";

	private static final String _FINDER_COLUMN_SJ_S_STATUS_2 =
		"journalMap.status = ?";

	private FinderPath _finderPathWithPaginationFindBySG_SJ_T;
	private FinderPath _finderPathWithoutPaginationFindBySG_SJ_T;
	private FinderPath _finderPathCountBySG_SJ_T;

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type) {

		return findBySG_SJ_T(
			srcGroupId, srcJournalId, type, QueryUtil.ALL_POS,
			QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start,
		int end) {

		return findBySG_SJ_T(srcGroupId, srcJournalId, type, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBySG_SJ_T(
			srcGroupId, srcJournalId, type, start, end, orderByComparator,
			true);
	}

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
	@Override
	public List<JournalMap> findBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcJournalId = Objects.toString(srcJournalId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_SJ_T;
				finderArgs = new Object[] {srcGroupId, srcJournalId, type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_SJ_T;
			finderArgs = new Object[] {
				srcGroupId, srcJournalId, type, start, end, orderByComparator
			};
		}

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!srcGroupId.equals(journalMap.getSrcGroupId()) ||
						!srcJournalId.equals(journalMap.getSrcJournalId()) ||
						!type.equals(journalMap.getType())) {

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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCGROUPID_2);
			}

			boolean bindSrcJournalId = false;

			if (srcJournalId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_3);
			}
			else {
				bindSrcJournalId = true;

				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_2);
			}

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SJ_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SG_SJ_T_TYPE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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

				if (bindSrcJournalId) {
					queryPos.add(srcJournalId);
				}

				if (bindType) {
					queryPos.add(type);
				}

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySG_SJ_T_First(
			String srcGroupId, String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySG_SJ_T_First(
			srcGroupId, srcJournalId, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcJournalId=");
		sb.append(srcJournalId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySG_SJ_T_First(
		String srcGroupId, String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBySG_SJ_T(
			srcGroupId, srcJournalId, type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap findBySG_SJ_T_Last(
			String srcGroupId, String srcJournalId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySG_SJ_T_Last(
			srcGroupId, srcJournalId, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(8);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", srcJournalId=");
		sb.append(srcJournalId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySG_SJ_T_Last(
		String srcGroupId, String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		int count = countBySG_SJ_T(srcGroupId, srcJournalId, type);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBySG_SJ_T(
			srcGroupId, srcJournalId, type, count - 1, count,
			orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap[] findBySG_SJ_T_PrevAndNext(
			long journalMapId, String srcGroupId, String srcJournalId,
			String type, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcJournalId = Objects.toString(srcJournalId, "");
		type = Objects.toString(type, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBySG_SJ_T_PrevAndNext(
				session, journalMap, srcGroupId, srcJournalId, type,
				orderByComparator, true);

			array[1] = journalMap;

			array[2] = getBySG_SJ_T_PrevAndNext(
				session, journalMap, srcGroupId, srcJournalId, type,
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

	protected JournalMap getBySG_SJ_T_PrevAndNext(
		Session session, JournalMap journalMap, String srcGroupId,
		String srcJournalId, String type,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				6 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(5);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_SJ_T_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_SJ_T_SRCGROUPID_2);
		}

		boolean bindSrcJournalId = false;

		if (srcJournalId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_3);
		}
		else {
			bindSrcJournalId = true;

			sb.append(_FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_2);
		}

		boolean bindType = false;

		if (type.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_SJ_T_TYPE_3);
		}
		else {
			bindType = true;

			sb.append(_FINDER_COLUMN_SG_SJ_T_TYPE_2);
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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (bindSrcJournalId) {
			queryPos.add(srcJournalId);
		}

		if (bindType) {
			queryPos.add(type);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 */
	@Override
	public void removeBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type) {

		for (JournalMap journalMap :
				findBySG_SJ_T(
					srcGroupId, srcJournalId, type, QueryUtil.ALL_POS,
					QueryUtil.ALL_POS, null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and srcJournalId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcJournalId the src journal ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBySG_SJ_T(
		String srcGroupId, String srcJournalId, String type) {

		srcGroupId = Objects.toString(srcGroupId, "");
		srcJournalId = Objects.toString(srcJournalId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = _finderPathCountBySG_SJ_T;

		Object[] finderArgs = new Object[] {srcGroupId, srcJournalId, type};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCGROUPID_2);
			}

			boolean bindSrcJournalId = false;

			if (srcJournalId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_3);
			}
			else {
				bindSrcJournalId = true;

				sb.append(_FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_2);
			}

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SJ_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SG_SJ_T_TYPE_2);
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

				if (bindSrcJournalId) {
					queryPos.add(srcJournalId);
				}

				if (bindType) {
					queryPos.add(type);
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

	private static final String _FINDER_COLUMN_SG_SJ_T_SRCGROUPID_2 =
		"journalMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SJ_T_SRCGROUPID_3 =
		"(journalMap.srcGroupId IS NULL OR journalMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_2 =
		"journalMap.srcJournalId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SJ_T_SRCJOURNALID_3 =
		"(journalMap.srcJournalId IS NULL OR journalMap.srcJournalId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SJ_T_TYPE_2 =
		"journalMap.type = ?";

	private static final String _FINDER_COLUMN_SG_SJ_T_TYPE_3 =
		"(journalMap.type IS NULL OR journalMap.type = '')";

	private FinderPath _finderPathWithPaginationFindBySG_T;
	private FinderPath _finderPathWithoutPaginationFindBySG_T;
	private FinderPath _finderPathCountBySG_T;

	/**
	 * Returns all the journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBySG_T(String srcGroupId, String type) {
		return findBySG_T(
			srcGroupId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end) {

		return findBySG_T(srcGroupId, type, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBySG_T(
			srcGroupId, type, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBySG_T(
		String srcGroupId, String type, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySG_T;
				finderArgs = new Object[] {srcGroupId, type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySG_T;
			finderArgs = new Object[] {
				srcGroupId, type, start, end, orderByComparator
			};
		}

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (!srcGroupId.equals(journalMap.getSrcGroupId()) ||
						!type.equals(journalMap.getType())) {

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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_T_SRCGROUPID_2);
			}

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SG_T_TYPE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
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

				if (bindType) {
					queryPos.add(type);
				}

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySG_T_First(
			String srcGroupId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySG_T_First(
			srcGroupId, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySG_T_First(
		String srcGroupId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBySG_T(
			srcGroupId, type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBySG_T_Last(
			String srcGroupId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBySG_T_Last(
			srcGroupId, type, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append(", type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBySG_T_Last(
		String srcGroupId, String type,
		OrderByComparator<JournalMap> orderByComparator) {

		int count = countBySG_T(srcGroupId, type);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBySG_T(
			srcGroupId, type, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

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
	@Override
	public JournalMap[] findBySG_T_PrevAndNext(
			long journalMapId, String srcGroupId, String type,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		srcGroupId = Objects.toString(srcGroupId, "");
		type = Objects.toString(type, "");

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBySG_T_PrevAndNext(
				session, journalMap, srcGroupId, type, orderByComparator, true);

			array[1] = journalMap;

			array[2] = getBySG_T_PrevAndNext(
				session, journalMap, srcGroupId, type, orderByComparator,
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

	protected JournalMap getBySG_T_PrevAndNext(
		Session session, JournalMap journalMap, String srcGroupId, String type,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

		boolean bindSrcGroupId = false;

		if (srcGroupId.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_T_SRCGROUPID_3);
		}
		else {
			bindSrcGroupId = true;

			sb.append(_FINDER_COLUMN_SG_T_SRCGROUPID_2);
		}

		boolean bindType = false;

		if (type.isEmpty()) {
			sb.append(_FINDER_COLUMN_SG_T_TYPE_3);
		}
		else {
			bindType = true;

			sb.append(_FINDER_COLUMN_SG_T_TYPE_2);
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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindSrcGroupId) {
			queryPos.add(srcGroupId);
		}

		if (bindType) {
			queryPos.add(type);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where srcGroupId = &#63; and type = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 */
	@Override
	public void removeBySG_T(String srcGroupId, String type) {
		for (JournalMap journalMap :
				findBySG_T(
					srcGroupId, type, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where srcGroupId = &#63; and type = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param type the type
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBySG_T(String srcGroupId, String type) {
		srcGroupId = Objects.toString(srcGroupId, "");
		type = Objects.toString(type, "");

		FinderPath finderPath = _finderPathCountBySG_T;

		Object[] finderArgs = new Object[] {srcGroupId, type};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_T_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_T_SRCGROUPID_2);
			}

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_T_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_SG_T_TYPE_2);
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

				if (bindType) {
					queryPos.add(type);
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

	private static final String _FINDER_COLUMN_SG_T_SRCGROUPID_2 =
		"journalMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_T_SRCGROUPID_3 =
		"(journalMap.srcGroupId IS NULL OR journalMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_T_TYPE_2 =
		"journalMap.type = ?";

	private static final String _FINDER_COLUMN_SG_T_TYPE_3 =
		"(journalMap.type IS NULL OR journalMap.type = '')";

	private FinderPath _finderPathWithPaginationFindBystatus;
	private FinderPath _finderPathWithoutPaginationFindBystatus;
	private FinderPath _finderPathCountBystatus;

	/**
	 * Returns all the journal maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the matching journal maps
	 */
	@Override
	public List<JournalMap> findBystatus(int status) {
		return findBystatus(status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findBystatus(int status, int start, int end) {
		return findBystatus(status, start, end, null);
	}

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
	@Override
	public List<JournalMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator) {

		return findBystatus(status, start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findBystatus(
		int status, int start, int end,
		OrderByComparator<JournalMap> orderByComparator,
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

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (JournalMap journalMap : list) {
					if (status != journalMap.getStatus()) {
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

			sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

			sb.append(_FINDER_COLUMN_STATUS_STATUS_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(status);

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Returns the first journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBystatus_First(
			int status, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBystatus_First(status, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the first journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBystatus_First(
		int status, OrderByComparator<JournalMap> orderByComparator) {

		List<JournalMap> list = findBystatus(status, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map
	 * @throws NoSuchJournalMapException if a matching journal map could not be found
	 */
	@Override
	public JournalMap findBystatus_Last(
			int status, OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchBystatus_Last(status, orderByComparator);

		if (journalMap != null) {
			return journalMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("status=");
		sb.append(status);

		sb.append("}");

		throw new NoSuchJournalMapException(sb.toString());
	}

	/**
	 * Returns the last journal map in the ordered set where status = &#63;.
	 *
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching journal map, or <code>null</code> if a matching journal map could not be found
	 */
	@Override
	public JournalMap fetchBystatus_Last(
		int status, OrderByComparator<JournalMap> orderByComparator) {

		int count = countBystatus(status);

		if (count == 0) {
			return null;
		}

		List<JournalMap> list = findBystatus(
			status, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the journal maps before and after the current journal map in the ordered set where status = &#63;.
	 *
	 * @param journalMapId the primary key of the current journal map
	 * @param status the status
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap[] findBystatus_PrevAndNext(
			long journalMapId, int status,
			OrderByComparator<JournalMap> orderByComparator)
		throws NoSuchJournalMapException {

		JournalMap journalMap = findByPrimaryKey(journalMapId);

		Session session = null;

		try {
			session = openSession();

			JournalMap[] array = new JournalMapImpl[3];

			array[0] = getBystatus_PrevAndNext(
				session, journalMap, status, orderByComparator, true);

			array[1] = journalMap;

			array[2] = getBystatus_PrevAndNext(
				session, journalMap, status, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected JournalMap getBystatus_PrevAndNext(
		Session session, JournalMap journalMap, int status,
		OrderByComparator<JournalMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_JOURNALMAP_WHERE);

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
			sb.append(JournalMapModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		queryPos.add(status);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(journalMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<JournalMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the journal maps where status = &#63; from the database.
	 *
	 * @param status the status
	 */
	@Override
	public void removeBystatus(int status) {
		for (JournalMap journalMap :
				findBystatus(
					status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps where status = &#63;.
	 *
	 * @param status the status
	 * @return the number of matching journal maps
	 */
	@Override
	public int countBystatus(int status) {
		FinderPath finderPath = _finderPathCountBystatus;

		Object[] finderArgs = new Object[] {status};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_JOURNALMAP_WHERE);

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
		"journalMap.status = ?";

	public JournalMapPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");
		dbColumnNames.put("type", "type_");

		setDBColumnNames(dbColumnNames);

		setModelClass(JournalMap.class);

		setModelImplClass(JournalMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the journal map in the entity cache if it is enabled.
	 *
	 * @param journalMap the journal map
	 */
	@Override
	public void cacheResult(JournalMap journalMap) {
		entityCache.putResult(
			JournalMapImpl.class, journalMap.getPrimaryKey(), journalMap);

		journalMap.resetOriginalValues();
	}

	/**
	 * Caches the journal maps in the entity cache if it is enabled.
	 *
	 * @param journalMaps the journal maps
	 */
	@Override
	public void cacheResult(List<JournalMap> journalMaps) {
		for (JournalMap journalMap : journalMaps) {
			if (entityCache.getResult(
					JournalMapImpl.class, journalMap.getPrimaryKey()) == null) {

				cacheResult(journalMap);
			}
			else {
				journalMap.resetOriginalValues();
			}
		}
	}

	/**
	 * Clears the cache for all journal maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(JournalMapImpl.class);

		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the journal map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(JournalMap journalMap) {
		entityCache.removeResult(
			JournalMapImpl.class, journalMap.getPrimaryKey());

		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	@Override
	public void clearCache(List<JournalMap> journalMaps) {
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (JournalMap journalMap : journalMaps) {
			entityCache.removeResult(
				JournalMapImpl.class, journalMap.getPrimaryKey());
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(JournalMapImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new journal map with the primary key. Does not add the journal map to the database.
	 *
	 * @param journalMapId the primary key for the new journal map
	 * @return the new journal map
	 */
	@Override
	public JournalMap create(long journalMapId) {
		JournalMap journalMap = new JournalMapImpl();

		journalMap.setNew(true);
		journalMap.setPrimaryKey(journalMapId);

		String uuid = PortalUUIDUtil.generate();

		journalMap.setUuid(uuid);

		return journalMap;
	}

	/**
	 * Removes the journal map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map that was removed
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap remove(long journalMapId)
		throws NoSuchJournalMapException {

		return remove((Serializable)journalMapId);
	}

	/**
	 * Removes the journal map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the journal map
	 * @return the journal map that was removed
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap remove(Serializable primaryKey)
		throws NoSuchJournalMapException {

		Session session = null;

		try {
			session = openSession();

			JournalMap journalMap = (JournalMap)session.get(
				JournalMapImpl.class, primaryKey);

			if (journalMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchJournalMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(journalMap);
		}
		catch (NoSuchJournalMapException noSuchEntityException) {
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
	protected JournalMap removeImpl(JournalMap journalMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(journalMap)) {
				journalMap = (JournalMap)session.get(
					JournalMapImpl.class, journalMap.getPrimaryKeyObj());
			}

			if (journalMap != null) {
				session.delete(journalMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (journalMap != null) {
			clearCache(journalMap);
		}

		return journalMap;
	}

	@Override
	public JournalMap updateImpl(JournalMap journalMap) {
		boolean isNew = journalMap.isNew();

		if (!(journalMap instanceof JournalMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(journalMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(journalMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in journalMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom JournalMap implementation " +
					journalMap.getClass());
		}

		JournalMapModelImpl journalMapModelImpl =
			(JournalMapModelImpl)journalMap;

		if (Validator.isNull(journalMap.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			journalMap.setUuid(uuid);
		}

		Session session = null;

		try {
			session = openSession();

			if (journalMap.isNew()) {
				session.save(journalMap);

				journalMap.setNew(false);
			}
			else {
				journalMap = (JournalMap)session.merge(journalMap);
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
			Object[] args = new Object[] {journalMapModelImpl.getUuid()};

			finderCache.removeResult(_finderPathCountByUuid, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindByUuid, args);

			args = new Object[] {journalMapModelImpl.getSrcGroupId()};

			finderCache.removeResult(_finderPathCountBysrcGroupId, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBysrcGroupId, args);

			args = new Object[] {journalMapModelImpl.getDesJournalId()};

			finderCache.removeResult(_finderPathCountBydesJournalId, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBydesJournalId, args);

			args = new Object[] {
				journalMapModelImpl.getSrcGroupId(),
				journalMapModelImpl.getStatus(), journalMapModelImpl.getType()
			};

			finderCache.removeResult(_finderPathCountBySG_S_T, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySG_S_T, args);

			args = new Object[] {
				journalMapModelImpl.getSrcJournalId(),
				journalMapModelImpl.getType()
			};

			finderCache.removeResult(_finderPathCountBySJ_T, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySJ_T, args);

			args = new Object[] {
				journalMapModelImpl.getSrcJournalId(),
				journalMapModelImpl.getStatus()
			};

			finderCache.removeResult(_finderPathCountBySJ_S, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySJ_S, args);

			args = new Object[] {
				journalMapModelImpl.getSrcGroupId(),
				journalMapModelImpl.getSrcJournalId(),
				journalMapModelImpl.getType()
			};

			finderCache.removeResult(_finderPathCountBySG_SJ_T, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySG_SJ_T, args);

			args = new Object[] {
				journalMapModelImpl.getSrcGroupId(),
				journalMapModelImpl.getType()
			};

			finderCache.removeResult(_finderPathCountBySG_T, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBySG_T, args);

			args = new Object[] {journalMapModelImpl.getStatus()};

			finderCache.removeResult(_finderPathCountBystatus, args);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindBystatus, args);

			finderCache.removeResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
			finderCache.removeResult(
				_finderPathWithoutPaginationFindAll, FINDER_ARGS_EMPTY);
		}
		else {
			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindByUuid.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalUuid()
				};

				finderCache.removeResult(_finderPathCountByUuid, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByUuid, args);

				args = new Object[] {journalMapModelImpl.getUuid()};

				finderCache.removeResult(_finderPathCountByUuid, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindByUuid, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBysrcGroupId.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalSrcGroupId()
				};

				finderCache.removeResult(_finderPathCountBysrcGroupId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBysrcGroupId, args);

				args = new Object[] {journalMapModelImpl.getSrcGroupId()};

				finderCache.removeResult(_finderPathCountBysrcGroupId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBysrcGroupId, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBydesJournalId.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalDesJournalId()
				};

				finderCache.removeResult(_finderPathCountBydesJournalId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBydesJournalId, args);

				args = new Object[] {journalMapModelImpl.getDesJournalId()};

				finderCache.removeResult(_finderPathCountBydesJournalId, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBydesJournalId, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySG_S_T.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalSrcGroupId(),
					journalMapModelImpl.getOriginalStatus(),
					journalMapModelImpl.getOriginalType()
				};

				finderCache.removeResult(_finderPathCountBySG_S_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_S_T, args);

				args = new Object[] {
					journalMapModelImpl.getSrcGroupId(),
					journalMapModelImpl.getStatus(),
					journalMapModelImpl.getType()
				};

				finderCache.removeResult(_finderPathCountBySG_S_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_S_T, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySJ_T.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalSrcJournalId(),
					journalMapModelImpl.getOriginalType()
				};

				finderCache.removeResult(_finderPathCountBySJ_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySJ_T, args);

				args = new Object[] {
					journalMapModelImpl.getSrcJournalId(),
					journalMapModelImpl.getType()
				};

				finderCache.removeResult(_finderPathCountBySJ_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySJ_T, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySJ_S.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalSrcJournalId(),
					journalMapModelImpl.getOriginalStatus()
				};

				finderCache.removeResult(_finderPathCountBySJ_S, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySJ_S, args);

				args = new Object[] {
					journalMapModelImpl.getSrcJournalId(),
					journalMapModelImpl.getStatus()
				};

				finderCache.removeResult(_finderPathCountBySJ_S, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySJ_S, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySG_SJ_T.
					 getColumnBitmask()) != 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalSrcGroupId(),
					journalMapModelImpl.getOriginalSrcJournalId(),
					journalMapModelImpl.getOriginalType()
				};

				finderCache.removeResult(_finderPathCountBySG_SJ_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_SJ_T, args);

				args = new Object[] {
					journalMapModelImpl.getSrcGroupId(),
					journalMapModelImpl.getSrcJournalId(),
					journalMapModelImpl.getType()
				};

				finderCache.removeResult(_finderPathCountBySG_SJ_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_SJ_T, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBySG_T.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalSrcGroupId(),
					journalMapModelImpl.getOriginalType()
				};

				finderCache.removeResult(_finderPathCountBySG_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_T, args);

				args = new Object[] {
					journalMapModelImpl.getSrcGroupId(),
					journalMapModelImpl.getType()
				};

				finderCache.removeResult(_finderPathCountBySG_T, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBySG_T, args);
			}

			if ((journalMapModelImpl.getColumnBitmask() &
				 _finderPathWithoutPaginationFindBystatus.getColumnBitmask()) !=
					 0) {

				Object[] args = new Object[] {
					journalMapModelImpl.getOriginalStatus()
				};

				finderCache.removeResult(_finderPathCountBystatus, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBystatus, args);

				args = new Object[] {journalMapModelImpl.getStatus()};

				finderCache.removeResult(_finderPathCountBystatus, args);
				finderCache.removeResult(
					_finderPathWithoutPaginationFindBystatus, args);
			}
		}

		entityCache.putResult(
			JournalMapImpl.class, journalMap.getPrimaryKey(), journalMap,
			false);

		journalMap.resetOriginalValues();

		return journalMap;
	}

	/**
	 * Returns the journal map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the journal map
	 * @return the journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchJournalMapException {

		JournalMap journalMap = fetchByPrimaryKey(primaryKey);

		if (journalMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchJournalMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return journalMap;
	}

	/**
	 * Returns the journal map with the primary key or throws a <code>NoSuchJournalMapException</code> if it could not be found.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map
	 * @throws NoSuchJournalMapException if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap findByPrimaryKey(long journalMapId)
		throws NoSuchJournalMapException {

		return findByPrimaryKey((Serializable)journalMapId);
	}

	/**
	 * Returns the journal map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param journalMapId the primary key of the journal map
	 * @return the journal map, or <code>null</code> if a journal map with the primary key could not be found
	 */
	@Override
	public JournalMap fetchByPrimaryKey(long journalMapId) {
		return fetchByPrimaryKey((Serializable)journalMapId);
	}

	/**
	 * Returns all the journal maps.
	 *
	 * @return the journal maps
	 */
	@Override
	public List<JournalMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<JournalMap> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<JournalMap> findAll(
		int start, int end, OrderByComparator<JournalMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<JournalMap> findAll(
		int start, int end, OrderByComparator<JournalMap> orderByComparator,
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

		List<JournalMap> list = null;

		if (useFinderCache) {
			list = (List<JournalMap>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_JOURNALMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_JOURNALMAP;

				sql = sql.concat(JournalMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<JournalMap>)QueryUtil.list(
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
	 * Removes all the journal maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (JournalMap journalMap : findAll()) {
			remove(journalMap);
		}
	}

	/**
	 * Returns the number of journal maps.
	 *
	 * @return the number of journal maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_JOURNALMAP);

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
		return "journalMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_JOURNALMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return JournalMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the journal map persistence.
	 */
	@Activate
	public void activate() {
		_finderPathWithPaginationFindAll = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findAll", new String[0]);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findAll", new String[0]);

		_finderPathCountAll = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0]);

		_finderPathWithPaginationFindByUuid = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findByUuid",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindByUuid = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findByUuid", new String[] {String.class.getName()},
			JournalMapModelImpl.UUID_COLUMN_BITMASK);

		_finderPathCountByUuid = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countByUuid", new String[] {String.class.getName()});

		_finderPathWithPaginationFindBysrcGroupId = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBysrcGroupId",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBysrcGroupId = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBysrcGroupId", new String[] {String.class.getName()},
			JournalMapModelImpl.SRCGROUPID_COLUMN_BITMASK);

		_finderPathCountBysrcGroupId = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBysrcGroupId", new String[] {String.class.getName()});

		_finderPathWithPaginationFindBydesJournalId = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBydesJournalId",
			new String[] {
				Long.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBydesJournalId = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBydesJournalId", new String[] {Long.class.getName()},
			JournalMapModelImpl.DESJOURNALID_COLUMN_BITMASK);

		_finderPathCountBydesJournalId = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBydesJournalId", new String[] {Long.class.getName()});

		_finderPathWithPaginationFindBySG_S_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySG_S_T",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySG_S_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySG_S_T",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				String.class.getName()
			},
			JournalMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			JournalMapModelImpl.STATUS_COLUMN_BITMASK |
			JournalMapModelImpl.TYPE_COLUMN_BITMASK);

		_finderPathCountBySG_S_T = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySG_S_T",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				String.class.getName()
			});

		_finderPathWithPaginationFindBySJ_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySJ_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySJ_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySJ_T",
			new String[] {String.class.getName(), String.class.getName()},
			JournalMapModelImpl.SRCJOURNALID_COLUMN_BITMASK |
			JournalMapModelImpl.TYPE_COLUMN_BITMASK);

		_finderPathCountBySJ_T = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySJ_T",
			new String[] {String.class.getName(), String.class.getName()});

		_finderPathWithPaginationFindBySJ_S = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySJ_S",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySJ_S = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySJ_S",
			new String[] {String.class.getName(), Integer.class.getName()},
			JournalMapModelImpl.SRCJOURNALID_COLUMN_BITMASK |
			JournalMapModelImpl.STATUS_COLUMN_BITMASK);

		_finderPathCountBySJ_S = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySJ_S",
			new String[] {String.class.getName(), Integer.class.getName()});

		_finderPathWithPaginationFindBySG_SJ_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySG_SJ_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySG_SJ_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySG_SJ_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				String.class.getName()
			},
			JournalMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			JournalMapModelImpl.SRCJOURNALID_COLUMN_BITMASK |
			JournalMapModelImpl.TYPE_COLUMN_BITMASK);

		_finderPathCountBySG_SJ_T = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySG_SJ_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				String.class.getName()
			});

		_finderPathWithPaginationFindBySG_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBySG_T",
			new String[] {
				String.class.getName(), String.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBySG_T = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBySG_T",
			new String[] {String.class.getName(), String.class.getName()},
			JournalMapModelImpl.SRCGROUPID_COLUMN_BITMASK |
			JournalMapModelImpl.TYPE_COLUMN_BITMASK);

		_finderPathCountBySG_T = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBySG_T",
			new String[] {String.class.getName(), String.class.getName()});

		_finderPathWithPaginationFindBystatus = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
			"findBystatus",
			new String[] {
				Integer.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			});

		_finderPathWithoutPaginationFindBystatus = new FinderPath(
			JournalMapImpl.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"findBystatus", new String[] {Integer.class.getName()},
			JournalMapModelImpl.STATUS_COLUMN_BITMASK);

		_finderPathCountBystatus = new FinderPath(
			Long.class, FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
			"countBystatus", new String[] {Integer.class.getName()});
	}

	@Deactivate
	public void deactivate() {
		entityCache.removeCache(JournalMapImpl.class.getName());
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

	private static final String _SQL_SELECT_JOURNALMAP =
		"SELECT journalMap FROM JournalMap journalMap";

	private static final String _SQL_SELECT_JOURNALMAP_WHERE =
		"SELECT journalMap FROM JournalMap journalMap WHERE ";

	private static final String _SQL_COUNT_JOURNALMAP =
		"SELECT COUNT(journalMap) FROM JournalMap journalMap";

	private static final String _SQL_COUNT_JOURNALMAP_WHERE =
		"SELECT COUNT(journalMap) FROM JournalMap journalMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "journalMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No JournalMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No JournalMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		JournalMapPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid", "type"});

	static {
		try {
			Class.forName(CIPersistenceConstants.class.getName());
		}
		catch (ClassNotFoundException classNotFoundException) {
			throw new ExceptionInInitializerError(classNotFoundException);
		}
	}

}