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

package ir.sain.cmsimporter.service.impl;

import com.liferay.asset.kernel.model.AssetCategory;
import com.liferay.asset.kernel.model.AssetVocabulary;
import com.liferay.asset.kernel.service.AssetCategoryLocalService;
import com.liferay.asset.kernel.service.AssetVocabularyLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.LocaleUtil;

import ir.sain.cmsimporter.constants.CategoryMapConstants;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.service.base.CategoryMapLocalServiceBaseImpl;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * The implementation of the category map local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>ir.sain.cmsimporter.service.CategoryMapLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Nader Jafari
 * @see CategoryMapLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=ir.sain.cmsimporter.model.CategoryMap",
	service = AopService.class
)
public class CategoryMapLocalServiceImpl
	extends CategoryMapLocalServiceBaseImpl {

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.CategoryMapLocalService</code>
	 * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
	 *  <code>ir.sain.cmsimporter.service.CategoryMapLocalServiceUtil</code>.
	 */
	public CategoryMap addCategoryMap(
			String srcGroupId, long desGroupId, long desParentCategoryId,
			long srcCategoryId, String name, long desVocabularyId,
			ServiceContext categoryServiceContext)
		throws PortalException {

		long categoryMapId = counterLocalService.increment();

		CategoryMap categoryMap = categoryMapPersistence.create(categoryMapId);

		categoryMap.setSrcGroupId(srcGroupId);
		categoryMap.setSrcCategoryId(srcCategoryId);

		categoryMap.setDesGroupId(desGroupId);
		categoryMap.setTitle(name);
		categoryMap.setDesVocabularyId(desVocabularyId);

		AssetCategory assetCategory = addOrFetchAssetCategory(
			desGroupId, desVocabularyId, desParentCategoryId, name,
			categoryServiceContext);

		if (assetCategory != null) {
			categoryMap.setStatus(CategoryMapConstants.STATUS_CONVERTED);
			categoryMap.setDesCategoryId(assetCategory.getCategoryId());
		}
		else {
			categoryMap.setStatus(
				CategoryMapConstants.STATUS_FAILED_TO_CONVERT);
		}

		return categoryMapPersistence.update(categoryMap);
	}

	public AssetCategory addOrFetchAssetCategory(
			long groupId, long vocabularyId, long parentCategoryId,
			String title, ServiceContext serviceContext)
		throws PortalException {

		AssetCategory assetCategory = _assetCategoryLocalService.fetchCategory(
			groupId, parentCategoryId, title, vocabularyId);

		Map<Locale, String> titleMap = new HashMap<>();

		titleMap.put(LocaleUtil.getDefault(), title);

		if (assetCategory == null) {
			assetCategory = _assetCategoryLocalService.addCategory(
				serviceContext.getUserId(), groupId, parentCategoryId, titleMap,
				null, vocabularyId, null, serviceContext);
		}

		return assetCategory;
	}

	public AssetVocabulary addOrFetchVocabulary(
			long groupId, String title, ServiceContext serviceContext)
		throws PortalException {

		AssetVocabulary assetVocabulary =
			AssetVocabularyLocalServiceUtil.fetchGroupVocabulary(
				groupId, title);

		if (assetVocabulary == null) {
			assetVocabulary = AssetVocabularyLocalServiceUtil.addVocabulary(
				serviceContext.getUserId(), groupId, title, serviceContext);
		}

		return assetVocabulary;
	}

	public CategoryMap getCategoryMap(long srcCategoryId)
		throws PortalException {

		return categoryMapPersistence.fetchBysrcCategoryId(srcCategoryId);
	}

	public CategoryMap getCategoryMapBySG_STP_V(
		String srcGroupId, long srcTpID, String vocabulary) {

		return null;
	}

	public CategoryMap getCategoryMapBySG_V_T(
		String srcGroupId, String vocabulary, String title) {

		return null;
	}

	@Reference
	private AssetCategoryLocalService _assetCategoryLocalService;

}