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
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.MapUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;

import ir.sain.cmsimporter.exception.NoSuchLayoutMapException;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.impl.LayoutMapImpl;
import ir.sain.cmsimporter.model.impl.LayoutMapModelImpl;
import ir.sain.cmsimporter.service.persistence.LayoutMapPersistence;
import ir.sain.cmsimporter.service.persistence.impl.constants.CIPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the layout map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = LayoutMapPersistence.class)
public class LayoutMapPersistenceImpl
	extends BasePersistenceImpl<LayoutMap> implements LayoutMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>LayoutMapUtil</code> to access the layout map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		LayoutMapImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathFetchBySG_SL;
	private FinderPath _finderPathCountBySG_SL;

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	@Override
	public LayoutMap findBySG_SL(String srcGroupId, long srcLayoutId)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = fetchBySG_SL(srcGroupId, srcLayoutId);

		if (layoutMap == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("srcGroupId=");
			sb.append(srcGroupId);

			sb.append(", srcLayoutId=");
			sb.append(srcLayoutId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchLayoutMapException(sb.toString());
		}

		return layoutMap;
	}

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	@Override
	public LayoutMap fetchBySG_SL(String srcGroupId, long srcLayoutId) {
		return fetchBySG_SL(srcGroupId, srcLayoutId, true);
	}

	/**
	 * Returns the layout map where srcGroupId = &#63; and srcLayoutId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	@Override
	public LayoutMap fetchBySG_SL(
		String srcGroupId, long srcLayoutId, boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {srcGroupId, srcLayoutId};
		}

		Object result = null;

		if (useFinderCache) {
			result = dummyFinderCache.getResult(
				_finderPathFetchBySG_SL, finderArgs, this);
		}

		if (result instanceof LayoutMap) {
			LayoutMap layoutMap = (LayoutMap)result;

			if (!Objects.equals(srcGroupId, layoutMap.getSrcGroupId()) ||
				(srcLayoutId != layoutMap.getSrcLayoutId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_LAYOUTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SL_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SL_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_SL_SRCLAYOUTID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(srcLayoutId);

				List<LayoutMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						dummyFinderCache.putResult(
							_finderPathFetchBySG_SL, finderArgs, list);
					}
				}
				else {
					LayoutMap layoutMap = list.get(0);

					result = layoutMap;

					cacheResult(layoutMap);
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
			return (LayoutMap)result;
		}
	}

	/**
	 * Removes the layout map where srcGroupId = &#63; and srcLayoutId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the layout map that was removed
	 */
	@Override
	public LayoutMap removeBySG_SL(String srcGroupId, long srcLayoutId)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = findBySG_SL(srcGroupId, srcLayoutId);

		return remove(layoutMap);
	}

	/**
	 * Returns the number of layout maps where srcGroupId = &#63; and srcLayoutId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param srcLayoutId the src layout ID
	 * @return the number of matching layout maps
	 */
	@Override
	public int countBySG_SL(String srcGroupId, long srcLayoutId) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySG_SL;

		Object[] finderArgs = new Object[] {srcGroupId, srcLayoutId};

		Long count = (Long)dummyFinderCache.getResult(
			finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_LAYOUTMAP_WHERE);

			boolean bindSrcGroupId = false;

			if (srcGroupId.isEmpty()) {
				sb.append(_FINDER_COLUMN_SG_SL_SRCGROUPID_3);
			}
			else {
				bindSrcGroupId = true;

				sb.append(_FINDER_COLUMN_SG_SL_SRCGROUPID_2);
			}

			sb.append(_FINDER_COLUMN_SG_SL_SRCLAYOUTID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindSrcGroupId) {
					queryPos.add(srcGroupId);
				}

				queryPos.add(srcLayoutId);

				count = (Long)query.uniqueResult();

				dummyFinderCache.putResult(finderPath, finderArgs, count);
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

	private static final String _FINDER_COLUMN_SG_SL_SRCGROUPID_2 =
		"layoutMap.srcGroupId = ? AND ";

	private static final String _FINDER_COLUMN_SG_SL_SRCGROUPID_3 =
		"(layoutMap.srcGroupId IS NULL OR layoutMap.srcGroupId = '') AND ";

	private static final String _FINDER_COLUMN_SG_SL_SRCLAYOUTID_2 =
		"layoutMap.srcLayoutId = ?";

	private FinderPath _finderPathFetchByDG_DL;
	private FinderPath _finderPathCountByDG_DL;

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	@Override
	public LayoutMap findByDG_DL(long desGroupId, long desLayoutId)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = fetchByDG_DL(desGroupId, desLayoutId);

		if (layoutMap == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("desGroupId=");
			sb.append(desGroupId);

			sb.append(", desLayoutId=");
			sb.append(desLayoutId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchLayoutMapException(sb.toString());
		}

		return layoutMap;
	}

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	@Override
	public LayoutMap fetchByDG_DL(long desGroupId, long desLayoutId) {
		return fetchByDG_DL(desGroupId, desLayoutId, true);
	}

	/**
	 * Returns the layout map where desGroupId = &#63; and desLayoutId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	@Override
	public LayoutMap fetchByDG_DL(
		long desGroupId, long desLayoutId, boolean useFinderCache) {

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {desGroupId, desLayoutId};
		}

		Object result = null;

		if (useFinderCache) {
			result = dummyFinderCache.getResult(
				_finderPathFetchByDG_DL, finderArgs, this);
		}

		if (result instanceof LayoutMap) {
			LayoutMap layoutMap = (LayoutMap)result;

			if ((desGroupId != layoutMap.getDesGroupId()) ||
				(desLayoutId != layoutMap.getDesLayoutId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_LAYOUTMAP_WHERE);

			sb.append(_FINDER_COLUMN_DG_DL_DESGROUPID_2);

			sb.append(_FINDER_COLUMN_DG_DL_DESLAYOUTID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desGroupId);

				queryPos.add(desLayoutId);

				List<LayoutMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						dummyFinderCache.putResult(
							_finderPathFetchByDG_DL, finderArgs, list);
					}
				}
				else {
					LayoutMap layoutMap = list.get(0);

					result = layoutMap;

					cacheResult(layoutMap);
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
			return (LayoutMap)result;
		}
	}

	/**
	 * Removes the layout map where desGroupId = &#63; and desLayoutId = &#63; from the database.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the layout map that was removed
	 */
	@Override
	public LayoutMap removeByDG_DL(long desGroupId, long desLayoutId)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = findByDG_DL(desGroupId, desLayoutId);

		return remove(layoutMap);
	}

	/**
	 * Returns the number of layout maps where desGroupId = &#63; and desLayoutId = &#63;.
	 *
	 * @param desGroupId the des group ID
	 * @param desLayoutId the des layout ID
	 * @return the number of matching layout maps
	 */
	@Override
	public int countByDG_DL(long desGroupId, long desLayoutId) {
		FinderPath finderPath = _finderPathCountByDG_DL;

		Object[] finderArgs = new Object[] {desGroupId, desLayoutId};

		Long count = (Long)dummyFinderCache.getResult(
			finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_LAYOUTMAP_WHERE);

			sb.append(_FINDER_COLUMN_DG_DL_DESGROUPID_2);

			sb.append(_FINDER_COLUMN_DG_DL_DESLAYOUTID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(desGroupId);

				queryPos.add(desLayoutId);

				count = (Long)query.uniqueResult();

				dummyFinderCache.putResult(finderPath, finderArgs, count);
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

	private static final String _FINDER_COLUMN_DG_DL_DESGROUPID_2 =
		"layoutMap.desGroupId = ? AND ";

	private static final String _FINDER_COLUMN_DG_DL_DESLAYOUTID_2 =
		"layoutMap.desLayoutId = ?";

	private FinderPath _finderPathWithPaginationFindBySRCGroupId;
	private FinderPath _finderPathWithoutPaginationFindBySRCGroupId;
	private FinderPath _finderPathCountBySRCGroupId;

	/**
	 * Returns all the layout maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the matching layout maps
	 */
	@Override
	public List<LayoutMap> findBySRCGroupId(String srcGroupId) {
		return findBySRCGroupId(
			srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end) {

		return findBySRCGroupId(srcGroupId, start, end, null);
	}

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
	@Override
	public List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<LayoutMap> orderByComparator) {

		return findBySRCGroupId(
			srcGroupId, start, end, orderByComparator, true);
	}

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
	@Override
	public List<LayoutMap> findBySRCGroupId(
		String srcGroupId, int start, int end,
		OrderByComparator<LayoutMap> orderByComparator,
		boolean useFinderCache) {

		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindBySRCGroupId;
				finderArgs = new Object[] {srcGroupId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindBySRCGroupId;
			finderArgs = new Object[] {
				srcGroupId, start, end, orderByComparator
			};
		}

		List<LayoutMap> list = null;

		if (useFinderCache) {
			list = (List<LayoutMap>)dummyFinderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (LayoutMap layoutMap : list) {
					if (!srcGroupId.equals(layoutMap.getSrcGroupId())) {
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

			sb.append(_SQL_SELECT_LAYOUTMAP_WHERE);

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
				sb.append(LayoutMapModelImpl.ORDER_BY_JPQL);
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

				list = (List<LayoutMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					dummyFinderCache.putResult(finderPath, finderArgs, list);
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
	 * Returns the first layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	@Override
	public LayoutMap findBySRCGroupId_First(
			String srcGroupId, OrderByComparator<LayoutMap> orderByComparator)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = fetchBySRCGroupId_First(
			srcGroupId, orderByComparator);

		if (layoutMap != null) {
			return layoutMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchLayoutMapException(sb.toString());
	}

	/**
	 * Returns the first layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	@Override
	public LayoutMap fetchBySRCGroupId_First(
		String srcGroupId, OrderByComparator<LayoutMap> orderByComparator) {

		List<LayoutMap> list = findBySRCGroupId(
			srcGroupId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching layout map
	 * @throws NoSuchLayoutMapException if a matching layout map could not be found
	 */
	@Override
	public LayoutMap findBySRCGroupId_Last(
			String srcGroupId, OrderByComparator<LayoutMap> orderByComparator)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = fetchBySRCGroupId_Last(
			srcGroupId, orderByComparator);

		if (layoutMap != null) {
			return layoutMap;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("srcGroupId=");
		sb.append(srcGroupId);

		sb.append("}");

		throw new NoSuchLayoutMapException(sb.toString());
	}

	/**
	 * Returns the last layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching layout map, or <code>null</code> if a matching layout map could not be found
	 */
	@Override
	public LayoutMap fetchBySRCGroupId_Last(
		String srcGroupId, OrderByComparator<LayoutMap> orderByComparator) {

		int count = countBySRCGroupId(srcGroupId);

		if (count == 0) {
			return null;
		}

		List<LayoutMap> list = findBySRCGroupId(
			srcGroupId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the layout maps before and after the current layout map in the ordered set where srcGroupId = &#63;.
	 *
	 * @param layoutMapId the primary key of the current layout map
	 * @param srcGroupId the src group ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	@Override
	public LayoutMap[] findBySRCGroupId_PrevAndNext(
			long layoutMapId, String srcGroupId,
			OrderByComparator<LayoutMap> orderByComparator)
		throws NoSuchLayoutMapException {

		srcGroupId = Objects.toString(srcGroupId, "");

		LayoutMap layoutMap = findByPrimaryKey(layoutMapId);

		Session session = null;

		try {
			session = openSession();

			LayoutMap[] array = new LayoutMapImpl[3];

			array[0] = getBySRCGroupId_PrevAndNext(
				session, layoutMap, srcGroupId, orderByComparator, true);

			array[1] = layoutMap;

			array[2] = getBySRCGroupId_PrevAndNext(
				session, layoutMap, srcGroupId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected LayoutMap getBySRCGroupId_PrevAndNext(
		Session session, LayoutMap layoutMap, String srcGroupId,
		OrderByComparator<LayoutMap> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_LAYOUTMAP_WHERE);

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
			sb.append(LayoutMapModelImpl.ORDER_BY_JPQL);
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
					orderByComparator.getOrderByConditionValues(layoutMap)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<LayoutMap> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the layout maps where srcGroupId = &#63; from the database.
	 *
	 * @param srcGroupId the src group ID
	 */
	@Override
	public void removeBySRCGroupId(String srcGroupId) {
		for (LayoutMap layoutMap :
				findBySRCGroupId(
					srcGroupId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(layoutMap);
		}
	}

	/**
	 * Returns the number of layout maps where srcGroupId = &#63;.
	 *
	 * @param srcGroupId the src group ID
	 * @return the number of matching layout maps
	 */
	@Override
	public int countBySRCGroupId(String srcGroupId) {
		srcGroupId = Objects.toString(srcGroupId, "");

		FinderPath finderPath = _finderPathCountBySRCGroupId;

		Object[] finderArgs = new Object[] {srcGroupId};

		Long count = (Long)dummyFinderCache.getResult(
			finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_LAYOUTMAP_WHERE);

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

				dummyFinderCache.putResult(finderPath, finderArgs, count);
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
		"layoutMap.srcGroupId = ?";

	private static final String _FINDER_COLUMN_SRCGROUPID_SRCGROUPID_3 =
		"(layoutMap.srcGroupId IS NULL OR layoutMap.srcGroupId = '')";

	public LayoutMapPersistenceImpl() {
		setModelClass(LayoutMap.class);

		setModelImplClass(LayoutMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the layout map in the entity cache if it is enabled.
	 *
	 * @param layoutMap the layout map
	 */
	@Override
	public void cacheResult(LayoutMap layoutMap) {
		dummyEntityCache.putResult(
			LayoutMapImpl.class, layoutMap.getPrimaryKey(), layoutMap);

		dummyFinderCache.putResult(
			_finderPathFetchBySG_SL,
			new Object[] {
				layoutMap.getSrcGroupId(), layoutMap.getSrcLayoutId()
			},
			layoutMap);

		dummyFinderCache.putResult(
			_finderPathFetchByDG_DL,
			new Object[] {
				layoutMap.getDesGroupId(), layoutMap.getDesLayoutId()
			},
			layoutMap);
	}

	/**
	 * Caches the layout maps in the entity cache if it is enabled.
	 *
	 * @param layoutMaps the layout maps
	 */
	@Override
	public void cacheResult(List<LayoutMap> layoutMaps) {
		for (LayoutMap layoutMap : layoutMaps) {
			if (dummyEntityCache.getResult(
					LayoutMapImpl.class, layoutMap.getPrimaryKey()) == null) {

				cacheResult(layoutMap);
			}
		}
	}

	/**
	 * Clears the cache for all layout maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>com.liferay.portal.kernel.dao.orm.FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(LayoutMapImpl.class);

		dummyFinderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the layout map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>com.liferay.portal.kernel.dao.orm.FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(LayoutMap layoutMap) {
		dummyEntityCache.removeResult(LayoutMapImpl.class, layoutMap);
	}

	@Override
	public void clearCache(List<LayoutMap> layoutMaps) {
		for (LayoutMap layoutMap : layoutMaps) {
			dummyEntityCache.removeResult(LayoutMapImpl.class, layoutMap);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(LayoutMapImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		LayoutMapModelImpl layoutMapModelImpl) {

		Object[] args = new Object[] {
			layoutMapModelImpl.getSrcGroupId(),
			layoutMapModelImpl.getSrcLayoutId()
		};

		dummyFinderCache.putResult(
			_finderPathCountBySG_SL, args, Long.valueOf(1), false);
		dummyFinderCache.putResult(
			_finderPathFetchBySG_SL, args, layoutMapModelImpl, false);

		args = new Object[] {
			layoutMapModelImpl.getDesGroupId(),
			layoutMapModelImpl.getDesLayoutId()
		};

		dummyFinderCache.putResult(
			_finderPathCountByDG_DL, args, Long.valueOf(1), false);
		dummyFinderCache.putResult(
			_finderPathFetchByDG_DL, args, layoutMapModelImpl, false);
	}

	/**
	 * Creates a new layout map with the primary key. Does not add the layout map to the database.
	 *
	 * @param layoutMapId the primary key for the new layout map
	 * @return the new layout map
	 */
	@Override
	public LayoutMap create(long layoutMapId) {
		LayoutMap layoutMap = new LayoutMapImpl();

		layoutMap.setNew(true);
		layoutMap.setPrimaryKey(layoutMapId);

		return layoutMap;
	}

	/**
	 * Removes the layout map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map that was removed
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	@Override
	public LayoutMap remove(long layoutMapId) throws NoSuchLayoutMapException {
		return remove((Serializable)layoutMapId);
	}

	/**
	 * Removes the layout map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the layout map
	 * @return the layout map that was removed
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	@Override
	public LayoutMap remove(Serializable primaryKey)
		throws NoSuchLayoutMapException {

		Session session = null;

		try {
			session = openSession();

			LayoutMap layoutMap = (LayoutMap)session.get(
				LayoutMapImpl.class, primaryKey);

			if (layoutMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchLayoutMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(layoutMap);
		}
		catch (NoSuchLayoutMapException noSuchEntityException) {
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
	protected LayoutMap removeImpl(LayoutMap layoutMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(layoutMap)) {
				layoutMap = (LayoutMap)session.get(
					LayoutMapImpl.class, layoutMap.getPrimaryKeyObj());
			}

			if (layoutMap != null) {
				session.delete(layoutMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (layoutMap != null) {
			clearCache(layoutMap);
		}

		return layoutMap;
	}

	@Override
	public LayoutMap updateImpl(LayoutMap layoutMap) {
		boolean isNew = layoutMap.isNew();

		if (!(layoutMap instanceof LayoutMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(layoutMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(layoutMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in layoutMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom LayoutMap implementation " +
					layoutMap.getClass());
		}

		LayoutMapModelImpl layoutMapModelImpl = (LayoutMapModelImpl)layoutMap;

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(layoutMap);
			}
			else {
				layoutMap = (LayoutMap)session.merge(layoutMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(
			LayoutMapImpl.class, layoutMapModelImpl, false, true);

		cacheUniqueFindersCache(layoutMapModelImpl);

		if (isNew) {
			layoutMap.setNew(false);
		}

		layoutMap.resetOriginalValues();

		return layoutMap;
	}

	/**
	 * Returns the layout map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the layout map
	 * @return the layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	@Override
	public LayoutMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchLayoutMapException {

		LayoutMap layoutMap = fetchByPrimaryKey(primaryKey);

		if (layoutMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchLayoutMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return layoutMap;
	}

	/**
	 * Returns the layout map with the primary key or throws a <code>NoSuchLayoutMapException</code> if it could not be found.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map
	 * @throws NoSuchLayoutMapException if a layout map with the primary key could not be found
	 */
	@Override
	public LayoutMap findByPrimaryKey(long layoutMapId)
		throws NoSuchLayoutMapException {

		return findByPrimaryKey((Serializable)layoutMapId);
	}

	/**
	 * Returns the layout map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map, or <code>null</code> if a layout map with the primary key could not be found
	 */
	@Override
	public LayoutMap fetchByPrimaryKey(long layoutMapId) {
		return fetchByPrimaryKey((Serializable)layoutMapId);
	}

	/**
	 * Returns all the layout maps.
	 *
	 * @return the layout maps
	 */
	@Override
	public List<LayoutMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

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
	@Override
	public List<LayoutMap> findAll(int start, int end) {
		return findAll(start, end, null);
	}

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
	@Override
	public List<LayoutMap> findAll(
		int start, int end, OrderByComparator<LayoutMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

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
	@Override
	public List<LayoutMap> findAll(
		int start, int end, OrderByComparator<LayoutMap> orderByComparator,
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

		List<LayoutMap> list = null;

		if (useFinderCache) {
			list = (List<LayoutMap>)dummyFinderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_LAYOUTMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_LAYOUTMAP;

				sql = sql.concat(LayoutMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<LayoutMap>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					dummyFinderCache.putResult(finderPath, finderArgs, list);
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
	 * Removes all the layout maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (LayoutMap layoutMap : findAll()) {
			remove(layoutMap);
		}
	}

	/**
	 * Returns the number of layout maps.
	 *
	 * @return the number of layout maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)dummyFinderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_LAYOUTMAP);

				count = (Long)query.uniqueResult();

				dummyFinderCache.putResult(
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
	protected EntityCache getEntityCache() {
		return dummyEntityCache;
	}

	@Override
	protected String getPKDBName() {
		return "layoutMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_LAYOUTMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return LayoutMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the layout map persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new LayoutMapModelArgumentsResolver(),
			MapUtil.singletonDictionary(
				"model.class.name", LayoutMap.class.getName()));

		_finderPathWithPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathFetchBySG_SL = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBySG_SL",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"srcGroupId", "srcLayoutId"}, true);

		_finderPathCountBySG_SL = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySG_SL",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"srcGroupId", "srcLayoutId"}, false);

		_finderPathFetchByDG_DL = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByDG_DL",
			new String[] {Long.class.getName(), Long.class.getName()},
			new String[] {"desGroupId", "desLayoutId"}, true);

		_finderPathCountByDG_DL = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByDG_DL",
			new String[] {Long.class.getName(), Long.class.getName()},
			new String[] {"desGroupId", "desLayoutId"}, false);

		_finderPathWithPaginationFindBySRCGroupId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySRCGroupId",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"srcGroupId"}, true);

		_finderPathWithoutPaginationFindBySRCGroupId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySRCGroupId",
			new String[] {String.class.getName()}, new String[] {"srcGroupId"},
			true);

		_finderPathCountBySRCGroupId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySRCGroupId",
			new String[] {String.class.getName()}, new String[] {"srcGroupId"},
			false);
	}

	@Deactivate
	public void deactivate() {
		dummyEntityCache.removeCache(LayoutMapImpl.class.getName());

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

	private static final String _SQL_SELECT_LAYOUTMAP =
		"SELECT layoutMap FROM LayoutMap layoutMap";

	private static final String _SQL_SELECT_LAYOUTMAP_WHERE =
		"SELECT layoutMap FROM LayoutMap layoutMap WHERE ";

	private static final String _SQL_COUNT_LAYOUTMAP =
		"SELECT COUNT(layoutMap) FROM LayoutMap layoutMap";

	private static final String _SQL_COUNT_LAYOUTMAP_WHERE =
		"SELECT COUNT(layoutMap) FROM LayoutMap layoutMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "layoutMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No LayoutMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No LayoutMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		LayoutMapPersistenceImpl.class);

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

	private static class LayoutMapModelArgumentsResolver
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

			LayoutMapModelImpl layoutMapModelImpl =
				(LayoutMapModelImpl)baseModel;

			long columnBitmask = layoutMapModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(layoutMapModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						layoutMapModelImpl.getColumnBitmask(columnName);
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
				return _getValue(layoutMapModelImpl, columnNames, original);
			}

			return null;
		}

		private static Object[] _getValue(
			LayoutMapModelImpl layoutMapModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] = layoutMapModelImpl.getColumnOriginalValue(
						columnName);
				}
				else {
					arguments[i] = layoutMapModelImpl.getColumnValue(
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

			orderByColumnsBitmask |= LayoutMapModelImpl.getColumnBitmask(
				"srcLayoutId");

			_ORDER_BY_COLUMNS_BITMASK = orderByColumnsBitmask;
		}

	}

}
