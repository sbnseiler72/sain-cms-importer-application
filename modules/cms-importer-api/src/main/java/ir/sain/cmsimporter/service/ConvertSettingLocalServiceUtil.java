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

package ir.sain.cmsimporter.service;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * Provides the local service utility for ConvertSetting. This utility wraps
 * <code>ir.sain.cmsimporter.service.impl.ConvertSettingLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Nader Jafari
 * @see ConvertSettingLocalService
 * @generated
 */
public class ConvertSettingLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>ir.sain.cmsimporter.service.impl.ConvertSettingLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Adds the convert setting to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ConvertSettingLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param convertSetting the convert setting
	 * @return the convert setting that was added
	 */
	public static ir.sain.cmsimporter.model.ConvertSetting addConvertSetting(
		ir.sain.cmsimporter.model.ConvertSetting convertSetting) {

		return getService().addConvertSetting(convertSetting);
	}

	public static ir.sain.cmsimporter.model.ConvertSetting addConvertSetting(
			String type,
			com.liferay.portal.kernel.util.UnicodeProperties unicodeProperties,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().addConvertSetting(
			type, unicodeProperties, serviceContext);
	}

	/**
	 * Creates a new convert setting with the primary key. Does not add the convert setting to the database.
	 *
	 * @param convertSettingId the primary key for the new convert setting
	 * @return the new convert setting
	 */
	public static ir.sain.cmsimporter.model.ConvertSetting createConvertSetting(
		long convertSettingId) {

		return getService().createConvertSetting(convertSettingId);
	}

	/**
	 * @throws PortalException
	 */
	public static com.liferay.portal.kernel.model.PersistedModel
			createPersistedModel(java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the convert setting from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ConvertSettingLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param convertSetting the convert setting
	 * @return the convert setting that was removed
	 */
	public static ir.sain.cmsimporter.model.ConvertSetting deleteConvertSetting(
		ir.sain.cmsimporter.model.ConvertSetting convertSetting) {

		return getService().deleteConvertSetting(convertSetting);
	}

	/**
	 * Deletes the convert setting with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ConvertSettingLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting that was removed
	 * @throws PortalException if a convert setting with the primary key could not be found
	 */
	public static ir.sain.cmsimporter.model.ConvertSetting deleteConvertSetting(
			long convertSettingId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().deleteConvertSetting(convertSettingId);
	}

	/**
	 * @throws PortalException
	 */
	public static com.liferay.portal.kernel.model.PersistedModel
			deletePersistedModel(
				com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().deletePersistedModel(persistedModel);
	}

	public static com.liferay.portal.kernel.dao.orm.DynamicQuery
		dynamicQuery() {

		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return getService().dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	public static <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	public static <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return getService().dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static ir.sain.cmsimporter.model.ConvertSetting fetchConvertSetting(
		long convertSettingId) {

		return getService().fetchConvertSetting(convertSettingId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	/**
	 * Returns the convert setting with the primary key.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting
	 * @throws PortalException if a convert setting with the primary key could not be found
	 */
	public static ir.sain.cmsimporter.model.ConvertSetting getConvertSetting(
			long convertSettingId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().getConvertSetting(convertSettingId);
	}

	public static ir.sain.cmsimporter.model.ConvertSetting
		getConvertSettingByType(String type) {

		return getService().getConvertSettingByType(type);
	}

	/**
	 * Returns a range of all the convert settings.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.ConvertSettingModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of convert settings
	 * @param end the upper bound of the range of convert settings (not inclusive)
	 * @return the range of convert settings
	 */
	public static java.util.List<ir.sain.cmsimporter.model.ConvertSetting>
		getConvertSettings(int start, int end) {

		return getService().getConvertSettings(start, end);
	}

	/**
	 * Returns the number of convert settings.
	 *
	 * @return the number of convert settings
	 */
	public static int getConvertSettingsCount() {
		return getService().getConvertSettingsCount();
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	public static com.liferay.portal.kernel.model.PersistedModel
			getPersistedModel(java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().getPersistedModel(primaryKeyObj);
	}

	public static String getSetting(
		String settingName, String propertyName, String defaultValue) {

		return getService().getSetting(settingName, propertyName, defaultValue);
	}

	public static void test() {
		getService().test();
	}

	/**
	 * Updates the convert setting in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect ConvertSettingLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param convertSetting the convert setting
	 * @return the convert setting that was updated
	 */
	public static ir.sain.cmsimporter.model.ConvertSetting updateConvertSetting(
		ir.sain.cmsimporter.model.ConvertSetting convertSetting) {

		return getService().updateConvertSetting(convertSetting);
	}

	public static ir.sain.cmsimporter.model.ConvertSetting updateConvertSetting(
			long convertSettingId, String type,
			com.liferay.portal.kernel.util.UnicodeProperties unicodeProperties)
		throws com.liferay.portal.kernel.exception.PortalException {

		return getService().updateConvertSetting(
			convertSettingId, type, unicodeProperties);
	}

	public static ConvertSettingLocalService getService() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<ConvertSettingLocalService, ConvertSettingLocalService>
			_serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(
			ConvertSettingLocalService.class);

		ServiceTracker<ConvertSettingLocalService, ConvertSettingLocalService>
			serviceTracker =
				new ServiceTracker
					<ConvertSettingLocalService, ConvertSettingLocalService>(
						bundle.getBundleContext(),
						ConvertSettingLocalService.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}