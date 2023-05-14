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
 * Provides a wrapper for {@link LayoutMapLocalService}.
 *
 * @author Nader Jafari
 * @see LayoutMapLocalService
 * @generated
 */
public class LayoutMapLocalServiceWrapper
	implements LayoutMapLocalService, ServiceWrapper<LayoutMapLocalService> {

	public LayoutMapLocalServiceWrapper(
		LayoutMapLocalService layoutMapLocalService) {

		_layoutMapLocalService = layoutMapLocalService;
	}

	/**
	 * Adds the layout map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMap the layout map
	 * @return the layout map that was added
	 */
	@Override
	public ir.sain.cmsimporter.model.LayoutMap addLayoutMap(
		ir.sain.cmsimporter.model.LayoutMap layoutMap) {

		return _layoutMapLocalService.addLayoutMap(layoutMap);
	}

	@Override
	public ir.sain.cmsimporter.model.LayoutMap addLayoutMap(
			String srcGroupId, long desGroupId, long srcLayoutId,
			long desLayoutId,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _layoutMapLocalService.addLayoutMap(
			srcGroupId, desGroupId, srcLayoutId, desLayoutId, serviceContext);
	}

	/**
	 * Creates a new layout map with the primary key. Does not add the layout map to the database.
	 *
	 * @param layoutMapId the primary key for the new layout map
	 * @return the new layout map
	 */
	@Override
	public ir.sain.cmsimporter.model.LayoutMap createLayoutMap(
		long layoutMapId) {

		return _layoutMapLocalService.createLayoutMap(layoutMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _layoutMapLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the layout map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMap the layout map
	 * @return the layout map that was removed
	 */
	@Override
	public ir.sain.cmsimporter.model.LayoutMap deleteLayoutMap(
		ir.sain.cmsimporter.model.LayoutMap layoutMap) {

		return _layoutMapLocalService.deleteLayoutMap(layoutMap);
	}

	/**
	 * Deletes the layout map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map that was removed
	 * @throws PortalException if a layout map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.LayoutMap deleteLayoutMap(long layoutMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _layoutMapLocalService.deleteLayoutMap(layoutMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _layoutMapLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _layoutMapLocalService.dynamicQuery();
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

		return _layoutMapLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.LayoutMapModelImpl</code>.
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

		return _layoutMapLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.LayoutMapModelImpl</code>.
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

		return _layoutMapLocalService.dynamicQuery(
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

		return _layoutMapLocalService.dynamicQueryCount(dynamicQuery);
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

		return _layoutMapLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.LayoutMap fetchLayoutMap(
		long layoutMapId) {

		return _layoutMapLocalService.fetchLayoutMap(layoutMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.LayoutMap fetchLayoutMap(
		String srcGroupId, long srcLayoutId) {

		return _layoutMapLocalService.fetchLayoutMap(srcGroupId, srcLayoutId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _layoutMapLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _layoutMapLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the layout map with the primary key.
	 *
	 * @param layoutMapId the primary key of the layout map
	 * @return the layout map
	 * @throws PortalException if a layout map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.LayoutMap getLayoutMap(long layoutMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _layoutMapLocalService.getLayoutMap(layoutMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.LayoutMap getLayoutMap(
			long desGroupId, long desLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return _layoutMapLocalService.getLayoutMap(desGroupId, desLayoutId);
	}

	@Override
	public ir.sain.cmsimporter.model.LayoutMap getLayoutMap(
			String srcGroupId, long srcLayoutId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return _layoutMapLocalService.getLayoutMap(srcGroupId, srcLayoutId);
	}

	/**
	 * Returns a range of all the layout maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.LayoutMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of layout maps
	 * @param end the upper bound of the range of layout maps (not inclusive)
	 * @return the range of layout maps
	 */
	@Override
	public java.util.List<ir.sain.cmsimporter.model.LayoutMap> getLayoutMaps(
		int start, int end) {

		return _layoutMapLocalService.getLayoutMaps(start, end);
	}

	@Override
	public java.util.List<ir.sain.cmsimporter.model.LayoutMap> getLayoutMaps(
			String srcGroupId)
		throws ir.sain.cmsimporter.exception.NoSuchLayoutMapException {

		return _layoutMapLocalService.getLayoutMaps(srcGroupId);
	}

	/**
	 * Returns the number of layout maps.
	 *
	 * @return the number of layout maps
	 */
	@Override
	public int getLayoutMapsCount() {
		return _layoutMapLocalService.getLayoutMapsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _layoutMapLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _layoutMapLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the layout map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect LayoutMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param layoutMap the layout map
	 * @return the layout map that was updated
	 */
	@Override
	public ir.sain.cmsimporter.model.LayoutMap updateLayoutMap(
		ir.sain.cmsimporter.model.LayoutMap layoutMap) {

		return _layoutMapLocalService.updateLayoutMap(layoutMap);
	}

	@Override
	public LayoutMapLocalService getWrappedService() {
		return _layoutMapLocalService;
	}

	@Override
	public void setWrappedService(LayoutMapLocalService layoutMapLocalService) {
		_layoutMapLocalService = layoutMapLocalService;
	}

	private LayoutMapLocalService _layoutMapLocalService;

}
