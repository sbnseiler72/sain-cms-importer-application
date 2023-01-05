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

import ir.sain.cmsimporter.exception.NoSuchConvertSettingException;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.model.impl.ConvertSettingImpl;
import ir.sain.cmsimporter.model.impl.ConvertSettingModelImpl;
import ir.sain.cmsimporter.service.persistence.ConvertSettingPersistence;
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
 * The persistence implementation for the convert setting service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = ConvertSettingPersistence.class)
public class ConvertSettingPersistenceImpl
	extends BasePersistenceImpl<ConvertSetting>
	implements ConvertSettingPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>ConvertSettingUtil</code> to access the convert setting persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		ConvertSettingImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindByType;
	private FinderPath _finderPathWithoutPaginationFindByType;
	private FinderPath _finderPathCountByType;

	/**
	 * Returns all the convert settings where type = &#63;.
	 *
	 * @param type the type
	 * @return the matching convert settings
	 */
	@Override
	public List<ConvertSetting> findByType(String type) {
		return findByType(type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the convert settings where type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param type the type
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @return the range of matching convert settings
	 */
	@Override
	public List<ConvertSetting> findByType(String type, int start, int end) {
		return findByType(type, start, end, null);
	}

	/**
	 * Returns an ordered range of all the convert settings where type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param type the type
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching convert settings
	 */
	@Override
	public List<ConvertSetting> findByType(
		String type, int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator) {

		return findByType(type, start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the convert settings where type = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param type the type
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching convert settings
	 */
	@Override
	public List<ConvertSetting> findByType(
		String type, int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator,
		boolean useFinderCache) {

		type = Objects.toString(type, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByType;
				finderArgs = new Object[] {type};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByType;
			finderArgs = new Object[] {type, start, end, orderByComparator};
		}

		List<ConvertSetting> list = null;

		if (useFinderCache) {
			list = (List<ConvertSetting>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (ConvertSetting convertSetting : list) {
					if (!type.equals(convertSetting.getType())) {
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

			sb.append(_SQL_SELECT_CONVERTSETTING_WHERE);

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_TYPE_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_TYPE_TYPE_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(ConvertSettingModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindType) {
					queryPos.add(type);
				}

				list = (List<ConvertSetting>)QueryUtil.list(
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
	 * Returns the first convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching convert setting
	 * @throws NoSuchConvertSettingException if a matching convert setting could not be found
	 */
	@Override
	public ConvertSetting findByType_First(
			String type, OrderByComparator<ConvertSetting> orderByComparator)
		throws NoSuchConvertSettingException {

		ConvertSetting convertSetting = fetchByType_First(
			type, orderByComparator);

		if (convertSetting != null) {
			return convertSetting;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchConvertSettingException(sb.toString());
	}

	/**
	 * Returns the first convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching convert setting, or <code>null</code> if a matching convert setting could not be found
	 */
	@Override
	public ConvertSetting fetchByType_First(
		String type, OrderByComparator<ConvertSetting> orderByComparator) {

		List<ConvertSetting> list = findByType(type, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching convert setting
	 * @throws NoSuchConvertSettingException if a matching convert setting could not be found
	 */
	@Override
	public ConvertSetting findByType_Last(
			String type, OrderByComparator<ConvertSetting> orderByComparator)
		throws NoSuchConvertSettingException {

		ConvertSetting convertSetting = fetchByType_Last(
			type, orderByComparator);

		if (convertSetting != null) {
			return convertSetting;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("type=");
		sb.append(type);

		sb.append("}");

		throw new NoSuchConvertSettingException(sb.toString());
	}

	/**
	 * Returns the last convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching convert setting, or <code>null</code> if a matching convert setting could not be found
	 */
	@Override
	public ConvertSetting fetchByType_Last(
		String type, OrderByComparator<ConvertSetting> orderByComparator) {

		int count = countByType(type);

		if (count == 0) {
			return null;
		}

		List<ConvertSetting> list = findByType(
			type, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the convert settings before and after the current convert setting in the ordered set where type = &#63;.
	 *
	 * @param convertSettingId the primary key of the current convert setting
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next convert setting
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	@Override
	public ConvertSetting[] findByType_PrevAndNext(
			long convertSettingId, String type,
			OrderByComparator<ConvertSetting> orderByComparator)
		throws NoSuchConvertSettingException {

		type = Objects.toString(type, "");

		ConvertSetting convertSetting = findByPrimaryKey(convertSettingId);

		Session session = null;

		try {
			session = openSession();

			ConvertSetting[] array = new ConvertSettingImpl[3];

			array[0] = getByType_PrevAndNext(
				session, convertSetting, type, orderByComparator, true);

			array[1] = convertSetting;

			array[2] = getByType_PrevAndNext(
				session, convertSetting, type, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected ConvertSetting getByType_PrevAndNext(
		Session session, ConvertSetting convertSetting, String type,
		OrderByComparator<ConvertSetting> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_CONVERTSETTING_WHERE);

		boolean bindType = false;

		if (type.isEmpty()) {
			sb.append(_FINDER_COLUMN_TYPE_TYPE_3);
		}
		else {
			bindType = true;

			sb.append(_FINDER_COLUMN_TYPE_TYPE_2);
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
			sb.append(ConvertSettingModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindType) {
			queryPos.add(type);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(
						convertSetting)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<ConvertSetting> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the convert settings where type = &#63; from the database.
	 *
	 * @param type the type
	 */
	@Override
	public void removeByType(String type) {
		for (ConvertSetting convertSetting :
				findByType(type, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(convertSetting);
		}
	}

	/**
	 * Returns the number of convert settings where type = &#63;.
	 *
	 * @param type the type
	 * @return the number of matching convert settings
	 */
	@Override
	public int countByType(String type) {
		type = Objects.toString(type, "");

		FinderPath finderPath = _finderPathCountByType;

		Object[] finderArgs = new Object[] {type};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_CONVERTSETTING_WHERE);

			boolean bindType = false;

			if (type.isEmpty()) {
				sb.append(_FINDER_COLUMN_TYPE_TYPE_3);
			}
			else {
				bindType = true;

				sb.append(_FINDER_COLUMN_TYPE_TYPE_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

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

	private static final String _FINDER_COLUMN_TYPE_TYPE_2 =
		"convertSetting.type = ?";

	private static final String _FINDER_COLUMN_TYPE_TYPE_3 =
		"(convertSetting.type IS NULL OR convertSetting.type = '')";

	public ConvertSettingPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("type", "type_");

		setDBColumnNames(dbColumnNames);

		setModelClass(ConvertSetting.class);

		setModelImplClass(ConvertSettingImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the convert setting in the entity cache if it is enabled.
	 *
	 * @param convertSetting the convert setting
	 */
	@Override
	public void cacheResult(ConvertSetting convertSetting) {
		entityCache.putResult(
			ConvertSettingImpl.class, convertSetting.getPrimaryKey(),
			convertSetting);
	}

	/**
	 * Caches the convert settings in the entity cache if it is enabled.
	 *
	 * @param convertSettings the convert settings
	 */
	@Override
	public void cacheResult(List<ConvertSetting> convertSettings) {
		for (ConvertSetting convertSetting : convertSettings) {
			if (entityCache.getResult(
					ConvertSettingImpl.class, convertSetting.getPrimaryKey()) ==
						null) {

				cacheResult(convertSetting);
			}
		}
	}

	/**
	 * Clears the cache for all convert settings.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(ConvertSettingImpl.class);

		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the convert setting.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(ConvertSetting convertSetting) {
		entityCache.removeResult(ConvertSettingImpl.class, convertSetting);
	}

	@Override
	public void clearCache(List<ConvertSetting> convertSettings) {
		for (ConvertSetting convertSetting : convertSettings) {
			entityCache.removeResult(ConvertSettingImpl.class, convertSetting);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		finderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(ConvertSettingImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new convert setting with the primary key. Does not add the convert setting to the database.
	 *
	 * @param convertSettingId the primary key for the new convert setting
	 * @return the new convert setting
	 */
	@Override
	public ConvertSetting create(long convertSettingId) {
		ConvertSetting convertSetting = new ConvertSettingImpl();

		convertSetting.setNew(true);
		convertSetting.setPrimaryKey(convertSettingId);

		convertSetting.setCompanyId(CompanyThreadLocal.getCompanyId());

		return convertSetting;
	}

	/**
	 * Removes the convert setting with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting that was removed
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	@Override
	public ConvertSetting remove(long convertSettingId)
		throws NoSuchConvertSettingException {

		return remove((Serializable)convertSettingId);
	}

	/**
	 * Removes the convert setting with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the convert setting
	 * @return the convert setting that was removed
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	@Override
	public ConvertSetting remove(Serializable primaryKey)
		throws NoSuchConvertSettingException {

		Session session = null;

		try {
			session = openSession();

			ConvertSetting convertSetting = (ConvertSetting)session.get(
				ConvertSettingImpl.class, primaryKey);

			if (convertSetting == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchConvertSettingException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(convertSetting);
		}
		catch (NoSuchConvertSettingException noSuchEntityException) {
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
	protected ConvertSetting removeImpl(ConvertSetting convertSetting) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(convertSetting)) {
				convertSetting = (ConvertSetting)session.get(
					ConvertSettingImpl.class,
					convertSetting.getPrimaryKeyObj());
			}

			if (convertSetting != null) {
				session.delete(convertSetting);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (convertSetting != null) {
			clearCache(convertSetting);
		}

		return convertSetting;
	}

	@Override
	public ConvertSetting updateImpl(ConvertSetting convertSetting) {
		boolean isNew = convertSetting.isNew();

		if (!(convertSetting instanceof ConvertSettingModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(convertSetting.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					convertSetting);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in convertSetting proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom ConvertSetting implementation " +
					convertSetting.getClass());
		}

		ConvertSettingModelImpl convertSettingModelImpl =
			(ConvertSettingModelImpl)convertSetting;

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (convertSetting.getCreateDate() == null)) {
			if (serviceContext == null) {
				convertSetting.setCreateDate(date);
			}
			else {
				convertSetting.setCreateDate(
					serviceContext.getCreateDate(date));
			}
		}

		if (!convertSettingModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				convertSetting.setModifiedDate(date);
			}
			else {
				convertSetting.setModifiedDate(
					serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(convertSetting);
			}
			else {
				convertSetting = (ConvertSetting)session.merge(convertSetting);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			ConvertSettingImpl.class, convertSettingModelImpl, false, true);

		if (isNew) {
			convertSetting.setNew(false);
		}

		convertSetting.resetOriginalValues();

		return convertSetting;
	}

	/**
	 * Returns the convert setting with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the convert setting
	 * @return the convert setting
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	@Override
	public ConvertSetting findByPrimaryKey(Serializable primaryKey)
		throws NoSuchConvertSettingException {

		ConvertSetting convertSetting = fetchByPrimaryKey(primaryKey);

		if (convertSetting == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchConvertSettingException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return convertSetting;
	}

	/**
	 * Returns the convert setting with the primary key or throws a <code>NoSuchConvertSettingException</code> if it could not be found.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	@Override
	public ConvertSetting findByPrimaryKey(long convertSettingId)
		throws NoSuchConvertSettingException {

		return findByPrimaryKey((Serializable)convertSettingId);
	}

	/**
	 * Returns the convert setting with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting, or <code>null</code> if a convert setting with the primary key could not be found
	 */
	@Override
	public ConvertSetting fetchByPrimaryKey(long convertSettingId) {
		return fetchByPrimaryKey((Serializable)convertSettingId);
	}

	/**
	 * Returns all the convert settings.
	 *
	 * @return the convert settings
	 */
	@Override
	public List<ConvertSetting> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @return the range of convert settings
	 */
	@Override
	public List<ConvertSetting> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of convert settings
	 */
	@Override
	public List<ConvertSetting> findAll(
		int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of convert settings
	 */
	@Override
	public List<ConvertSetting> findAll(
		int start, int end, OrderByComparator<ConvertSetting> orderByComparator,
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

		List<ConvertSetting> list = null;

		if (useFinderCache) {
			list = (List<ConvertSetting>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_CONVERTSETTING);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_CONVERTSETTING;

				sql = sql.concat(ConvertSettingModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<ConvertSetting>)QueryUtil.list(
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
	 * Removes all the convert settings from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (ConvertSetting convertSetting : findAll()) {
			remove(convertSetting);
		}
	}

	/**
	 * Returns the number of convert settings.
	 *
	 * @return the number of convert settings
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_CONVERTSETTING);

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
		return "convertSettingId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_CONVERTSETTING;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return ConvertSettingModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the convert setting persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new ConvertSettingModelArgumentsResolver(),
			MapUtil.singletonDictionary(
				"model.class.name", ConvertSetting.class.getName()));

		_finderPathWithPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindByType = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByType",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"type_"}, true);

		_finderPathWithoutPaginationFindByType = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByType",
			new String[] {String.class.getName()}, new String[] {"type_"},
			true);

		_finderPathCountByType = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByType",
			new String[] {String.class.getName()}, new String[] {"type_"},
			false);
	}

	@Deactivate
	public void deactivate() {
		entityCache.removeCache(ConvertSettingImpl.class.getName());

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

	private static final String _SQL_SELECT_CONVERTSETTING =
		"SELECT convertSetting FROM ConvertSetting convertSetting";

	private static final String _SQL_SELECT_CONVERTSETTING_WHERE =
		"SELECT convertSetting FROM ConvertSetting convertSetting WHERE ";

	private static final String _SQL_COUNT_CONVERTSETTING =
		"SELECT COUNT(convertSetting) FROM ConvertSetting convertSetting";

	private static final String _SQL_COUNT_CONVERTSETTING_WHERE =
		"SELECT COUNT(convertSetting) FROM ConvertSetting convertSetting WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "convertSetting.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No ConvertSetting exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No ConvertSetting exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		ConvertSettingPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"type"});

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

	private static class ConvertSettingModelArgumentsResolver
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

			ConvertSettingModelImpl convertSettingModelImpl =
				(ConvertSettingModelImpl)baseModel;

			long columnBitmask = convertSettingModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(
					convertSettingModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						convertSettingModelImpl.getColumnBitmask(columnName);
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
				return _getValue(
					convertSettingModelImpl, columnNames, original);
			}

			return null;
		}

		private static Object[] _getValue(
			ConvertSettingModelImpl convertSettingModelImpl,
			String[] columnNames, boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] =
						convertSettingModelImpl.getColumnOriginalValue(
							columnName);
				}
				else {
					arguments[i] = convertSettingModelImpl.getColumnValue(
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

			orderByColumnsBitmask |= ConvertSettingModelImpl.getColumnBitmask(
				"createDate");

			_ORDER_BY_COLUMNS_BITMASK = orderByColumnsBitmask;
		}

	}

}