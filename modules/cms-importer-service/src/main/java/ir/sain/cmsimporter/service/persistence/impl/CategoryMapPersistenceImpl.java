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

import ir.sain.cmsimporter.exception.NoSuchCategoryMapException;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.impl.CategoryMapImpl;
import ir.sain.cmsimporter.model.impl.CategoryMapModelImpl;
import ir.sain.cmsimporter.service.persistence.CategoryMapPersistence;
import ir.sain.cmsimporter.service.persistence.impl.constants.CIPersistenceConstants;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
 * The persistence implementation for the category map service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @generated
 */
@Component(service = CategoryMapPersistence.class)
public class CategoryMapPersistenceImpl
	extends BasePersistenceImpl<CategoryMap> implements CategoryMapPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>CategoryMapUtil</code> to access the category map persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		CategoryMapImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathFetchBysrcCategoryId;
	private FinderPath _finderPathCountBysrcCategoryId;

	/**
	 * Returns the category map where srcCategoryId = &#63; or throws a <code>NoSuchCategoryMapException</code> if it could not be found.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the matching category map
	 * @throws NoSuchCategoryMapException if a matching category map could not be found
	 */
	@Override
	public CategoryMap findBysrcCategoryId(long srcCategoryId)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchBysrcCategoryId(srcCategoryId);

		if (categoryMap == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("srcCategoryId=");
			sb.append(srcCategoryId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchCategoryMapException(sb.toString());
		}

		return categoryMap;
	}

	/**
	 * Returns the category map where srcCategoryId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBysrcCategoryId(long srcCategoryId) {
		return fetchBysrcCategoryId(srcCategoryId, true);
	}

	/**
	 * Returns the category map where srcCategoryId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param srcCategoryId the src category ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching category map, or <code>null</code> if a matching category map could not be found
	 */
	@Override
	public CategoryMap fetchBysrcCategoryId(
		long srcCategoryId, boolean useFinderCache) {

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {srcCategoryId};
		}

		Object result = null;

		if (useFinderCache) {
			result = dummyFinderCache.getResult(
				_finderPathFetchBysrcCategoryId, finderArgs, this);
		}

		if (result instanceof CategoryMap) {
			CategoryMap categoryMap = (CategoryMap)result;

			if (srcCategoryId != categoryMap.getSrcCategoryId()) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_CATEGORYMAP_WHERE);

			sb.append(_FINDER_COLUMN_SRCCATEGORYID_SRCCATEGORYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(srcCategoryId);

				List<CategoryMap> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						dummyFinderCache.putResult(
							_finderPathFetchBysrcCategoryId, finderArgs, list);
					}
				}
				else {
					CategoryMap categoryMap = list.get(0);

					result = categoryMap;

					cacheResult(categoryMap);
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
			return (CategoryMap)result;
		}
	}

	/**
	 * Removes the category map where srcCategoryId = &#63; from the database.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the category map that was removed
	 */
	@Override
	public CategoryMap removeBysrcCategoryId(long srcCategoryId)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = findBysrcCategoryId(srcCategoryId);

		return remove(categoryMap);
	}

	/**
	 * Returns the number of category maps where srcCategoryId = &#63;.
	 *
	 * @param srcCategoryId the src category ID
	 * @return the number of matching category maps
	 */
	@Override
	public int countBysrcCategoryId(long srcCategoryId) {
		FinderPath finderPath = _finderPathCountBysrcCategoryId;

		Object[] finderArgs = new Object[] {srcCategoryId};

		Long count = (Long)dummyFinderCache.getResult(
			finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_CATEGORYMAP_WHERE);

			sb.append(_FINDER_COLUMN_SRCCATEGORYID_SRCCATEGORYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				queryPos.add(srcCategoryId);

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

	private static final String _FINDER_COLUMN_SRCCATEGORYID_SRCCATEGORYID_2 =
		"categoryMap.srcCategoryId = ?";

	public CategoryMapPersistenceImpl() {
		setModelClass(CategoryMap.class);

		setModelImplClass(CategoryMapImpl.class);
		setModelPKClass(long.class);
	}

	/**
	 * Caches the category map in the entity cache if it is enabled.
	 *
	 * @param categoryMap the category map
	 */
	@Override
	public void cacheResult(CategoryMap categoryMap) {
		dummyEntityCache.putResult(
			CategoryMapImpl.class, categoryMap.getPrimaryKey(), categoryMap);

		dummyFinderCache.putResult(
			_finderPathFetchBysrcCategoryId,
			new Object[] {categoryMap.getSrcCategoryId()}, categoryMap);
	}

	/**
	 * Caches the category maps in the entity cache if it is enabled.
	 *
	 * @param categoryMaps the category maps
	 */
	@Override
	public void cacheResult(List<CategoryMap> categoryMaps) {
		for (CategoryMap categoryMap : categoryMaps) {
			if (dummyEntityCache.getResult(
					CategoryMapImpl.class, categoryMap.getPrimaryKey()) ==
						null) {

				cacheResult(categoryMap);
			}
		}
	}

	/**
	 * Clears the cache for all category maps.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>com.liferay.portal.kernel.dao.orm.FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(CategoryMapImpl.class);

		dummyFinderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);
	}

	/**
	 * Clears the cache for the category map.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>com.liferay.portal.kernel.dao.orm.FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(CategoryMap categoryMap) {
		dummyEntityCache.removeResult(CategoryMapImpl.class, categoryMap);
	}

	@Override
	public void clearCache(List<CategoryMap> categoryMaps) {
		for (CategoryMap categoryMap : categoryMaps) {
			dummyEntityCache.removeResult(CategoryMapImpl.class, categoryMap);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_ENTITY);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITH_PAGINATION);
		dummyFinderCache.clearCache(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(CategoryMapImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		CategoryMapModelImpl categoryMapModelImpl) {

		Object[] args = new Object[] {categoryMapModelImpl.getSrcCategoryId()};

		dummyFinderCache.putResult(
			_finderPathCountBysrcCategoryId, args, Long.valueOf(1), false);
		dummyFinderCache.putResult(
			_finderPathFetchBysrcCategoryId, args, categoryMapModelImpl, false);
	}

	/**
	 * Creates a new category map with the primary key. Does not add the category map to the database.
	 *
	 * @param categoryMapId the primary key for the new category map
	 * @return the new category map
	 */
	@Override
	public CategoryMap create(long categoryMapId) {
		CategoryMap categoryMap = new CategoryMapImpl();

		categoryMap.setNew(true);
		categoryMap.setPrimaryKey(categoryMapId);

		return categoryMap;
	}

	/**
	 * Removes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map that was removed
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap remove(long categoryMapId)
		throws NoSuchCategoryMapException {

		return remove((Serializable)categoryMapId);
	}

	/**
	 * Removes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the category map
	 * @return the category map that was removed
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap remove(Serializable primaryKey)
		throws NoSuchCategoryMapException {

		Session session = null;

		try {
			session = openSession();

			CategoryMap categoryMap = (CategoryMap)session.get(
				CategoryMapImpl.class, primaryKey);

			if (categoryMap == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchCategoryMapException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(categoryMap);
		}
		catch (NoSuchCategoryMapException noSuchEntityException) {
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
	protected CategoryMap removeImpl(CategoryMap categoryMap) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(categoryMap)) {
				categoryMap = (CategoryMap)session.get(
					CategoryMapImpl.class, categoryMap.getPrimaryKeyObj());
			}

			if (categoryMap != null) {
				session.delete(categoryMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (categoryMap != null) {
			clearCache(categoryMap);
		}

		return categoryMap;
	}

	@Override
	public CategoryMap updateImpl(CategoryMap categoryMap) {
		boolean isNew = categoryMap.isNew();

		if (!(categoryMap instanceof CategoryMapModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(categoryMap.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(categoryMap);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in categoryMap proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom CategoryMap implementation " +
					categoryMap.getClass());
		}

		CategoryMapModelImpl categoryMapModelImpl =
			(CategoryMapModelImpl)categoryMap;

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(categoryMap);
			}
			else {
				categoryMap = (CategoryMap)session.merge(categoryMap);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(
			CategoryMapImpl.class, categoryMapModelImpl, false, true);

		cacheUniqueFindersCache(categoryMapModelImpl);

		if (isNew) {
			categoryMap.setNew(false);
		}

		categoryMap.resetOriginalValues();

		return categoryMap;
	}

	/**
	 * Returns the category map with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the category map
	 * @return the category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap findByPrimaryKey(Serializable primaryKey)
		throws NoSuchCategoryMapException {

		CategoryMap categoryMap = fetchByPrimaryKey(primaryKey);

		if (categoryMap == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchCategoryMapException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return categoryMap;
	}

	/**
	 * Returns the category map with the primary key or throws a <code>NoSuchCategoryMapException</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map
	 * @throws NoSuchCategoryMapException if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap findByPrimaryKey(long categoryMapId)
		throws NoSuchCategoryMapException {

		return findByPrimaryKey((Serializable)categoryMapId);
	}

	/**
	 * Returns the category map with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map, or <code>null</code> if a category map with the primary key could not be found
	 */
	@Override
	public CategoryMap fetchByPrimaryKey(long categoryMapId) {
		return fetchByPrimaryKey((Serializable)categoryMapId);
	}

	/**
	 * Returns all the category maps.
	 *
	 * @return the category maps
	 */
	@Override
	public List<CategoryMap> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of category maps
	 */
	@Override
	public List<CategoryMap> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of category maps
	 */
	@Override
	public List<CategoryMap> findAll(
		int start, int end, OrderByComparator<CategoryMap> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of category maps
	 */
	@Override
	public List<CategoryMap> findAll(
		int start, int end, OrderByComparator<CategoryMap> orderByComparator,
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

		List<CategoryMap> list = null;

		if (useFinderCache) {
			list = (List<CategoryMap>)dummyFinderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_CATEGORYMAP);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_CATEGORYMAP;

				sql = sql.concat(CategoryMapModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<CategoryMap>)QueryUtil.list(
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
	 * Removes all the category maps from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (CategoryMap categoryMap : findAll()) {
			remove(categoryMap);
		}
	}

	/**
	 * Returns the number of category maps.
	 *
	 * @return the number of category maps
	 */
	@Override
	public int countAll() {
		Long count = (Long)dummyFinderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_CATEGORYMAP);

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
		return "categoryMapId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_CATEGORYMAP;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return CategoryMapModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the category map persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new CategoryMapModelArgumentsResolver(),
			MapUtil.singletonDictionary(
				"model.class.name", CategoryMap.class.getName()));

		_finderPathWithPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathFetchBysrcCategoryId = _createFinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBysrcCategoryId",
			new String[] {Long.class.getName()}, new String[] {"srcCategoryId"},
			true);

		_finderPathCountBysrcCategoryId = _createFinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBysrcCategoryId",
			new String[] {Long.class.getName()}, new String[] {"srcCategoryId"},
			false);
	}

	@Deactivate
	public void deactivate() {
		dummyEntityCache.removeCache(CategoryMapImpl.class.getName());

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

	private static final String _SQL_SELECT_CATEGORYMAP =
		"SELECT categoryMap FROM CategoryMap categoryMap";

	private static final String _SQL_SELECT_CATEGORYMAP_WHERE =
		"SELECT categoryMap FROM CategoryMap categoryMap WHERE ";

	private static final String _SQL_COUNT_CATEGORYMAP =
		"SELECT COUNT(categoryMap) FROM CategoryMap categoryMap";

	private static final String _SQL_COUNT_CATEGORYMAP_WHERE =
		"SELECT COUNT(categoryMap) FROM CategoryMap categoryMap WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "categoryMap.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No CategoryMap exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No CategoryMap exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		CategoryMapPersistenceImpl.class);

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

	private static class CategoryMapModelArgumentsResolver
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

			CategoryMapModelImpl categoryMapModelImpl =
				(CategoryMapModelImpl)baseModel;

			long columnBitmask = categoryMapModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(categoryMapModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						categoryMapModelImpl.getColumnBitmask(columnName);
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
				return _getValue(categoryMapModelImpl, columnNames, original);
			}

			return null;
		}

		private static Object[] _getValue(
			CategoryMapModelImpl categoryMapModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] = categoryMapModelImpl.getColumnOriginalValue(
						columnName);
				}
				else {
					arguments[i] = categoryMapModelImpl.getColumnValue(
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

			orderByColumnsBitmask |= CategoryMapModelImpl.getColumnBitmask(
				"srcCategoryId");

			_ORDER_BY_COLUMNS_BITMASK = orderByColumnsBitmask;
		}

	}

}