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
 * Provides a wrapper for {@link CategoryMapLocalService}.
 *
 * @author Nader Jafari
 * @see CategoryMapLocalService
 * @generated
 */
public class CategoryMapLocalServiceWrapper
	implements CategoryMapLocalService,
			   ServiceWrapper<CategoryMapLocalService> {

	public CategoryMapLocalServiceWrapper(
		CategoryMapLocalService categoryMapLocalService) {

		_categoryMapLocalService = categoryMapLocalService;
	}

	/**
	 * Adds the category map to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CategoryMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param categoryMap the category map
	 * @return the category map that was added
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap addCategoryMap(
		ir.sain.cmsimporter.model.CategoryMap categoryMap) {

		return _categoryMapLocalService.addCategoryMap(categoryMap);
	}

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.CategoryMapLocalService</code>
	 * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
	 *  <code>ir.sain.cmsimporter.service.CategoryMapLocalServiceUtil</code>.
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap addCategoryMap(
			String srcGroupId, long desGroupId, long desParentCategoryId,
			long srcCategoryId, String name, long desVocabularyId,
			com.liferay.portal.kernel.service.ServiceContext
				categoryServiceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.addCategoryMap(
			srcGroupId, desGroupId, desParentCategoryId, srcCategoryId, name,
			desVocabularyId, categoryServiceContext);
	}

	@Override
	public com.liferay.asset.kernel.model.AssetCategory addOrFetchAssetCategory(
			long groupId, long vocabularyId, long parentCategoryId,
			String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.addOrFetchAssetCategory(
			groupId, vocabularyId, parentCategoryId, title, serviceContext);
	}

	@Override
	public com.liferay.asset.kernel.model.AssetVocabulary addOrFetchVocabulary(
			long groupId, String title,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.addOrFetchVocabulary(
			groupId, title, serviceContext);
	}

	/**
	 * Creates a new category map with the primary key. Does not add the category map to the database.
	 *
	 * @param categoryMapId the primary key for the new category map
	 * @return the new category map
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap createCategoryMap(
		long categoryMapId) {

		return _categoryMapLocalService.createCategoryMap(categoryMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the category map from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CategoryMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param categoryMap the category map
	 * @return the category map that was removed
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap deleteCategoryMap(
		ir.sain.cmsimporter.model.CategoryMap categoryMap) {

		return _categoryMapLocalService.deleteCategoryMap(categoryMap);
	}

	/**
	 * Deletes the category map with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CategoryMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map that was removed
	 * @throws PortalException if a category map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap deleteCategoryMap(
			long categoryMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.deleteCategoryMap(categoryMapId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _categoryMapLocalService.dynamicQuery();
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

		return _categoryMapLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.CategoryMapModelImpl</code>.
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

		return _categoryMapLocalService.dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.CategoryMapModelImpl</code>.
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

		return _categoryMapLocalService.dynamicQuery(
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

		return _categoryMapLocalService.dynamicQueryCount(dynamicQuery);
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

		return _categoryMapLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public ir.sain.cmsimporter.model.CategoryMap fetchCategoryMap(
		long categoryMapId) {

		return _categoryMapLocalService.fetchCategoryMap(categoryMapId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _categoryMapLocalService.getActionableDynamicQuery();
	}

	/**
	 * Returns the category map with the primary key.
	 *
	 * @param categoryMapId the primary key of the category map
	 * @return the category map
	 * @throws PortalException if a category map with the primary key could not be found
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap getCategoryMap(
			long categoryMapId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.getCategoryMap(categoryMapId);
	}

	@Override
	public ir.sain.cmsimporter.model.CategoryMap getCategoryMapBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		return _categoryMapLocalService.getCategoryMapBySG_STP_V(
			srcGroupId, srcTpID, vocabulary);
	}

	@Override
	public ir.sain.cmsimporter.model.CategoryMap getCategoryMapBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		return _categoryMapLocalService.getCategoryMapBySG_V_T(
			srcGroupId, vocabulary, title);
	}

	/**
	 * Returns a range of all the category maps.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>ir.sain.cmsimporter.model.impl.CategoryMapModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of category maps
	 * @param end the upper bound of the range of category maps (not inclusive)
	 * @return the range of category maps
	 */
	@Override
	public java.util.List<ir.sain.cmsimporter.model.CategoryMap>
		getCategoryMaps(int start, int end) {

		return _categoryMapLocalService.getCategoryMaps(start, end);
	}

	/**
	 * Returns the number of category maps.
	 *
	 * @return the number of category maps
	 */
	@Override
	public int getCategoryMapsCount() {
		return _categoryMapLocalService.getCategoryMapsCount();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _categoryMapLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _categoryMapLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _categoryMapLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the category map in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect CategoryMapLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param categoryMap the category map
	 * @return the category map that was updated
	 */
	@Override
	public ir.sain.cmsimporter.model.CategoryMap updateCategoryMap(
		ir.sain.cmsimporter.model.CategoryMap categoryMap) {

		return _categoryMapLocalService.updateCategoryMap(categoryMap);
	}

	@Override
	public CategoryMapLocalService getWrappedService() {
		return _categoryMapLocalService;
	}

	@Override
	public void setWrappedService(
		CategoryMapLocalService categoryMapLocalService) {

		_categoryMapLocalService = categoryMapLocalService;
	}

	private CategoryMapLocalService _categoryMapLocalService;

}