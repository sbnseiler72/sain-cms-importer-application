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

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link ConvertSettingLocalService}.
 *
 * @author Nader Jafari
 * @see ConvertSettingLocalService
 * @generated
 */
public class ConvertSettingLocalServiceWrapper
	implements ConvertSettingLocalService,
			   ServiceWrapper<ConvertSettingLocalService> {

	public ConvertSettingLocalServiceWrapper(
		ConvertSettingLocalService convertSettingLocalService) {

		_convertSettingLocalService = convertSettingLocalService;
	}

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
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting addConvertSetting(
		ir.sain.cmsimporter.model.ConvertSetting convertSetting) {

		return _convertSettingLocalService.addConvertSetting(convertSetting);
	}

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.ConvertSettingLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.ConvertSettingLocalServiceUtil</code>.
	 */
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting addConvertSetting(
			String type,
			com.liferay.portal.kernel.util.UnicodeProperties unicodeProperties,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.addConvertSetting(
			type, unicodeProperties, serviceContext);
	}

	/**
	 * Creates a new convert setting with the primary key. Does not add the convert setting to the database.
	 *
	 * @param convertSettingId the primary key for the new convert setting
	 * @return the new convert setting
	 */
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting createConvertSetting(
		long convertSettingId) {

		return _convertSettingLocalService.createConvertSetting(
			convertSettingId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.createPersistedModel(primaryKeyObj);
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
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting deleteConvertSetting(
		ir.sain.cmsimporter.model.ConvertSetting convertSetting) {

		return _convertSettingLocalService.deleteConvertSetting(convertSetting);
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
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting deleteConvertSetting(
			long convertSettingId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.deleteConvertSetting(
			convertSettingId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _convertSettingLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _convertSettingLocalService.dynamicQuery(dynamicQuery);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _convertSettingLocalService.dynamicQuery(
			dynamicQuery, start, end);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _convertSettingLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _convertSettingLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _convertSettingLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.ConvertSetting fetchConvertSetting(
		long convertSettingId) {

		return _convertSettingLocalService.fetchConvertSetting(
			convertSettingId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _convertSettingLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the convert setting with the primary key.
	 *
	 * @param convertSettingId the primary key of the convert setting
	 * @return the convert setting
	 * @throws PortalException if a convert setting with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting getConvertSetting(
			long convertSettingId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.getConvertSetting(convertSettingId);
	}

	@Override
	public ir.sain.cmsimporter.model.ConvertSetting getConvertSettingByType(
		String type) {

		return _convertSettingLocalService.getConvertSettingByType(type);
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
	@Override
	public java.util.List<ir.sain.cmsimporter.model.ConvertSetting>
		getConvertSettings(int start, int end) {

		return _convertSettingLocalService.getConvertSettings(start, end);
	}

	/**
	 * Returns the number of convert settings.
	 *
	 * @return the number of convert settings
	 */
	@Override
	public int getConvertSettingsCount() {
		return _convertSettingLocalService.getConvertSettingsCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _convertSettingLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _convertSettingLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.getPersistedModel(primaryKeyObj);
	}

	@Override
	public String getSetting(
		String settingName, String propertyName, String defaultValue) {

		return _convertSettingLocalService.getSetting(
			settingName, propertyName, defaultValue);
	}

	@Override
	public void test() {
		_convertSettingLocalService.test();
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
	@Override
	public ir.sain.cmsimporter.model.ConvertSetting updateConvertSetting(
		ir.sain.cmsimporter.model.ConvertSetting convertSetting) {

		return _convertSettingLocalService.updateConvertSetting(convertSetting);
	}

	@Override
	public ir.sain.cmsimporter.model.ConvertSetting updateConvertSetting(
			long convertSettingId, String type,
			com.liferay.portal.kernel.util.UnicodeProperties unicodeProperties)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _convertSettingLocalService.updateConvertSetting(
			convertSettingId, type, unicodeProperties);
	}

	@Override
	public ConvertSettingLocalService getWrappedService() {
		return _convertSettingLocalService;
	}

	@Override
	public void setWrappedService(
		ConvertSettingLocalService convertSettingLocalService) {

		_convertSettingLocalService = convertSettingLocalService;
	}

	private ConvertSettingLocalService _convertSettingLocalService;

}