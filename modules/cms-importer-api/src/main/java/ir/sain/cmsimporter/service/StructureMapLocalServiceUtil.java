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

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import ir.sain.cmsimporter.model.StructureMap;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for StructureMap. This utility wraps
 * <code>ir.sain.cmsimporter.service.impl.StructureMapLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Nader Jafari
 * @see StructureMapLocalService
 * @generated
 */
public class StructureMapLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>ir.sain.cmsimporter.service.impl.StructureMapLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static StructureMap addStructureMap(
			String srcStructureId, String srcGroupId, long desStructureId,
			long desGroupId, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws PortalException {

		return getService().addStructureMap(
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
	public static StructureMap addStructureMap(StructureMap structureMap) {
		return getService().addStructureMap(structureMap);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel createPersistedModel(
			Serializable primaryKeyObj)
		throws PortalException {

		return getService().createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new structure map with the primary key. Does not add the structure map to the database.
	 *
	 * @param structureMapId the primary key for the new structure map
	 * @return the new structure map
	 */
	public static StructureMap createStructureMap(long structureMapId) {
		return getService().createStructureMap(structureMapId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel deletePersistedModel(
			PersistedModel persistedModel)
		throws PortalException {

		return getService().deletePersistedModel(persistedModel);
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
	public static StructureMap deleteStructureMap(long structureMapId)
		throws PortalException {

		return getService().deleteStructureMap(structureMapId);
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
	public static StructureMap deleteStructureMap(StructureMap structureMap) {
		return getService().deleteStructureMap(structureMap);
	}

	public static DynamicQuery dynamicQuery() {
		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery) {
		return getService().dynamicQuery(dynamicQuery);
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
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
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
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(DynamicQuery dynamicQuery) {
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
		DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static StructureMap fetchStructureMap(long structureMapId) {
		return getService().fetchStructureMap(structureMapId);
	}

	/**
	 * Returns the structure map with the matching UUID and company.
	 *
	 * @param uuid the structure map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching structure map, or <code>null</code> if a matching structure map could not be found
	 */
	public static StructureMap fetchStructureMapByUuidAndCompanyId(
		String uuid, long companyId) {

		return getService().fetchStructureMapByUuidAndCompanyId(
			uuid, companyId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	public static com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return getService().getExportActionableDynamicQuery(portletDataContext);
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
	public static PersistedModel getPersistedModel(Serializable primaryKeyObj)
		throws PortalException {

		return getService().getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the structure map with the primary key.
	 *
	 * @param structureMapId the primary key of the structure map
	 * @return the structure map
	 * @throws PortalException if a structure map with the primary key could not be found
	 */
	public static StructureMap getStructureMap(long structureMapId)
		throws PortalException {

		return getService().getStructureMap(structureMapId);
	}

	public static StructureMap getStructureMapByDG_DS(
			long desGroupId, long desStructureId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getService().getStructureMapByDG_DS(desGroupId, desStructureId);
	}

	public static StructureMap getStructureMapBySG_SS(
			String srcGroupId, String srcStructureId)
		throws ir.sain.cmsimporter.exception.NoSuchStructureMapException {

		return getService().getStructureMapBySG_SS(srcGroupId, srcStructureId);
	}

	/**
	 * Returns the structure map with the matching UUID and company.
	 *
	 * @param uuid the structure map's UUID
	 * @param companyId the primary key of the company
	 * @return the matching structure map
	 * @throws PortalException if a matching structure map could not be found
	 */
	public static StructureMap getStructureMapByUuidAndCompanyId(
			String uuid, long companyId)
		throws PortalException {

		return getService().getStructureMapByUuidAndCompanyId(uuid, companyId);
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
	public static List<StructureMap> getStructureMaps(int start, int end) {
		return getService().getStructureMaps(start, end);
	}

	/**
	 * Returns the number of structure maps.
	 *
	 * @return the number of structure maps
	 */
	public static int getStructureMapsCount() {
		return getService().getStructureMapsCount();
	}

	public static void removeAll() {
		getService().removeAll();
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
	public static StructureMap updateStructureMap(StructureMap structureMap) {
		return getService().updateStructureMap(structureMap);
	}

	public static StructureMapLocalService getService() {
		return _service;
	}

	private static volatile StructureMapLocalService _service;

}