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

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import ir.sain.cmsimporter.model.ConvertSetting;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the convert setting service. This utility wraps <code>ir.sain.cmsimporter.service.persistence.impl.ConvertSettingPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Nader Jafari
 * @see ConvertSettingPersistence
 * @generated
 */
public class ConvertSettingUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(ConvertSetting convertSetting) {
		getPersistence().clearCache(convertSetting);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, ConvertSetting> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<ConvertSetting> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<ConvertSetting> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<ConvertSetting> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static ConvertSetting update(ConvertSetting convertSetting) {
		return getPersistence().update(convertSetting);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static ConvertSetting update(
		ConvertSetting convertSetting, ServiceContext serviceContext) {

		return getPersistence().update(convertSetting, serviceContext);
	}

	/**
	 * Returns all the convert settings where type = &#63;.
	 *
	 * @param type the type
	 * @return the matching convert settings
	 */
	public static List<ConvertSetting> findByType(String type) {
		return getPersistence().findByType(type);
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
	public static List<ConvertSetting> findByType(
		String type, int start, int end) {

		return getPersistence().findByType(type, start, end);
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
	public static List<ConvertSetting> findByType(
		String type, int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator) {

		return getPersistence().findByType(type, start, end, orderByComparator);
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
	public static List<ConvertSetting> findByType(
		String type, int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByType(
			type, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching convert setting
	 * @throws NoSuchConvertSettingException if a matching convert setting could not be found
	 */
	public static ConvertSetting findByType_First(
			String type, OrderByComparator<ConvertSetting> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchConvertSettingException {

		return getPersistence().findByType_First(type, orderByComparator);
	}

	/**
	 * Returns the first convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching convert setting, or <code>null</code> if a matching convert setting could not be found
	 */
	public static ConvertSetting fetchByType_First(
		String type, OrderByComparator<ConvertSetting> orderByComparator) {

		return getPersistence().fetchByType_First(type, orderByComparator);
	}

	/**
	 * Returns the last convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching convert setting
	 * @throws NoSuchConvertSettingException if a matching convert setting could not be found
	 */
	public static ConvertSetting findByType_Last(
			String type, OrderByComparator<ConvertSetting> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchConvertSettingException {

		return getPersistence().findByType_Last(type, orderByComparator);
	}

	/**
	 * Returns the last convert setting in the ordered set where type = &#63;.
	 *
	 * @param type the type
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching convert setting, or <code>null</code> if a matching convert setting could not be found
	 */
	public static ConvertSetting fetchByType_Last(
		String type, OrderByComparator<ConvertSetting> orderByComparator) {

		return getPersistence().fetchByType_Last(type, orderByComparator);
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
	public static ConvertSetting[] findByType_PrevAndNext(
			long convertSettingId, String type,
			OrderByComparator<ConvertSetting> orderByComparator)
		throws ir.sain.cmsimporter.exception.NoSuchConvertSettingException {

		return getPersistence().findByType_PrevAndNext(
			convertSettingId, type, orderByComparator);
	}

	/**
	 * Removes all the convert settings where type = &#63; from the database.
	 *
	 * @param type the type
	 */
	public static void removeByType(String type) {
		getPersistence().removeByType(type);
	}

	/**
	 * Returns the number of convert settings where type = &#63;.
	 *
	 * @param type the type
	 * @return the number of matching convert settings
	 */
	public static int countByType(String type) {
		return getPersistence().countByType(type);
	}

	/**
	 * Caches the convert setting in the entity cache if it is enabled.
	 *
	 * @param convertSetting the convert setting
	 */
	public static void cacheResult(ConvertSetting convertSetting) {
		getPersistence().cacheResult(convertSetting);
	}

	/**
	 * Caches the convert settings in the entity cache if it is enabled.
	 *
	 * @param convertSettings the convert settings
	 */
	public static void cacheResult(List<ConvertSetting> convertSettings) {
		getPersistence().cacheResult(convertSettings);
	}

	/**
	 * Creates a new convert setting with the primary key. Does not add the convert setting to the database.
	 *
	 * @param convertSettingId the primary key for the new convert setting
	 * @return the new convert setting
	 */
	public static ConvertSetting create(long convertSettingId) {
		return getPersistence().create(convertSettingId);
	}

	/**
	 * Removes the convert setting with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting that was removed
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	public static ConvertSetting remove(long convertSettingId)
		throws ir.sain.cmsimporter.exception.NoSuchConvertSettingException {

		return getPersistence().remove(convertSettingId);
	}

	public static ConvertSetting updateImpl(ConvertSetting convertSetting) {
		return getPersistence().updateImpl(convertSetting);
	}

	/**
	 * Returns the convert setting with the primary key or throws a <code>NoSuchConvertSettingException</code> if it could not be found.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting
	 * @throws NoSuchConvertSettingException if a convert setting with the primary key could not be found
	 */
	public static ConvertSetting findByPrimaryKey(long convertSettingId)
		throws ir.sain.cmsimporter.exception.NoSuchConvertSettingException {

		return getPersistence().findByPrimaryKey(convertSettingId);
	}

	/**
	 * Returns the convert setting with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting, or <code>null</code> if a convert setting with the primary key could not be found
	 */
	public static ConvertSetting fetchByPrimaryKey(long convertSettingId) {
		return getPersistence().fetchByPrimaryKey(convertSettingId);
	}

	/**
	 * Returns all the convert settings.
	 *
	 * @return the convert settings
	 */
	public static List<ConvertSetting> findAll() {
		return getPersistence().findAll();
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
	public static List<ConvertSetting> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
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
	public static List<ConvertSetting> findAll(
		int start, int end,
		OrderByComparator<ConvertSetting> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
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
	public static List<ConvertSetting> findAll(
		int start, int end, OrderByComparator<ConvertSetting> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the convert settings from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of convert settings.
	 *
	 * @return the number of convert settings
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static ConvertSettingPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<ConvertSettingPersistence, ConvertSettingPersistence> _serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(
			ConvertSettingPersistence.class);

		ServiceTracker<ConvertSettingPersistence, ConvertSettingPersistence>
			serviceTracker =
				new ServiceTracker
					<ConvertSettingPersistence, ConvertSettingPersistence>(
						bundle.getBundleContext(),
						ConvertSettingPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}