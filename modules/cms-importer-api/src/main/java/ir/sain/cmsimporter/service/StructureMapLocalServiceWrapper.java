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
 * Provides a wrapper for {@link StructureMapLocalService}.
 *
 * @author Nader Jafari
 * @see StructureMapLocalService
 * @generated
 */
public class StructureMapLocalServiceWrapper
	implements ServiceWrapper<StructureMapLocalService>,
			   StructureMapLocalService {

	public StructureMapLocalServiceWrapper(
		StructureMapLocalService structureMapLocalService) {

		_structureMapLocalService = structureMapLocalService;
	}

	@Override
	public ir.sain.cmsimporter.model.StructureMap addStructureMap(
			String srcStructureId, String srcGroupId, long desStructureId,
			long desGroupId, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.addStructureMap(
			srcStructureId, srcGroupId, desStructureId, desGroupId, title,
			serviceContext);
	}

	/**
	 * Adds the structure map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect StructureMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param structureMap the structure map
	 * @return the structure map that was added
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap addStructureMap(
		ir.sain.cmsimporter.model.StructureMap structureMap) {

		return _structureMapLocalService.addStructureMap(structureMap);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new structure map with the primary key. Does not add the structure map to the database.
	 *
	 * @param structureMapId the primary key for the new structure map
	 * @return the new structure map
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap createStructureMap(
		long structureMapId) {

		return _structureMapLocalService.createStructureMap(structureMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.deletePersistedModel(persistedModel);
	}

	/**
	 * Deletes the structure map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect StructureMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map that was removed
	 * @throws PortalException if a structure map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap deleteStructureMap(
			long structureMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.deleteStructureMap(structureMapId);
	}

	/**
	 * Deletes the structure map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect StructureMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param structureMap the structure map
	 * @return the structure map that was removed
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap deleteStructureMap(
		ir.sain.cmsimporter.model.StructureMap structureMap) {

		return _structureMapLocalService.deleteStructureMap(structureMap);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _structureMapLocalService.dynamicQuery();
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

		return _structureMapLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.StructureMapModelImpl</code>.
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

		return _structureMapLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.StructureMapModelImpl</code>.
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

		return _structureMapLocalService.dynamicQuery(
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

		return _structureMapLocalService.dynamicQueryCount(dynamicQuery);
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

		return _structureMapLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.StructureMap fetchStructureMap(
		long structureMapId) {

		return _structureMapLocalService.fetchStructureMap(structureMapId);
	}

	/**
	 * Returns the structure map with the matching UUID and company.
	 *
	 * @param uuid the structure map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap
		fetchStructureMapByUuidAndCompanyId(String uuid, long companyId) {

		return _structureMapLocalService.fetchStructureMapByUuidAndCompanyId(
			uuid, companyId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _structureMapLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return _structureMapLocalService.getExportActionableDynamicQuery(
			portletDataContext);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _structureMapLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _structureMapLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the structure map with the primary key.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map
	 * @throws PortalException if a structure map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap getStructureMap(
			long structureMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.getStructureMap(structureMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.StructureMap getStructureMapByDG_DS(
			long desGroupId, long desStructureId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return _structureMapLocalService.getStructureMapByDG_DS(
			desGroupId, desStructureId);
	}

	@Override
	public ir.sain.cmsimporter.model.StructureMap getStructureMapBySG_SS(
			String srcGroupId, String srcStructureId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return _structureMapLocalService.getStructureMapBySG_SS(
			srcGroupId, srcStructureId);
	}

	/**
	 * Returns the structure map with the matching UUID and company.
	 *
	 * @param uuid the structure map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching structure map
	 * @throws PortalException if a matching structure map could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap
			getStructureMapByUuidAndCompanyId(String uuid, long companyId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _structureMapLocalService.getStructureMapByUuidAndCompanyId(
			uuid, companyId);
	}

	/**
	 * Returns a range of all the structure maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.StructureMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of structure maps
	 * @param end the upper bound of the range of structure maps (not inclusive)
	 * @return the range of structure maps
	 */
	@Override
	public java.util.List<ir.sain.cmsimporter.model.StructureMap>
		getStructureMaps(int start, int end) {

		return _structureMapLocalService.getStructureMaps(start, end);
	}

	/**
	 * Returns the number of structure maps.
	 *
	 * @return the number of structure maps
	 */
	@Override
	public int getStructureMapsCount() {
		return _structureMapLocalService.getStructureMapsCount();
	}

	@Override
	public void removeAll() {
		_structureMapLocalService.removeAll();
	}

	/**
	 * Updates the structure map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect StructureMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param structureMap the structure map
	 * @return the structure map that was updated
	 */
	@Override
	public ir.sain.cmsimporter.model.StructureMap updateStructureMap(
		ir.sain.cmsimporter.model.StructureMap structureMap) {

		return _structureMapLocalService.updateStructureMap(structureMap);
	}

	@Override
	public StructureMapLocalService getWrappedService() {
		return _structureMapLocalService;
	}

	@Override
	public void setWrappedService(
		StructureMapLocalService structureMapLocalService) {

		_structureMapLocalService = structureMapLocalService;
	}

	private StructureMapLocalService _structureMapLocalService;

}