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

package ir.sain.cmsimporter.web.internal.portlet.action.liferay6;

import com.liferay.asset.kernel.model.AssetCategory;
import com.liferay.asset.kernel.model.AssetVocabulary;
import com.liferay.asset.kernel.service.AssetVocabularyLocalService;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.StringUtil;

import ir.sain.cmsimporter.exception.NoSuchCategoryMapException;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
	immediate = true,
	property = {
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=editLiferay6CategoryMap"
	},
	service = MVCActionCommand.class
)
public class EditLiferay6CategoryMapMVCActionCommand
	extends BaseMVCActionCommand {

	public AssetVocabulary addOrFetchVocabulary(
			long groupId, String name, ServiceContext serviceContext)
		throws PortalException {

		AssetVocabulary assetVocabulary =
			_assetVocabularyLocalService.fetchGroupVocabulary(groupId, name);

		if (assetVocabulary == null) {
			assetVocabulary = _assetVocabularyLocalService.addVocabulary(
				serviceContext.getUserId(), groupId, name, serviceContext);
		}

		return assetVocabulary;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
	}

	protected void addCategory(
			String srcGroupId, long desGroupId, long desAssetVocabularyId,
			long desParentCategoryId, long srcVocabularyId,
			long srcParentCategoryId,
			ServiceContext assetCategoryServiceContext)
		throws ClassNotFoundException, PortalException, SQLException {

		List<HashMap<String, Object>> assetCategoriesHashMap =
			_finder.findAssetCategory(srcVocabularyId, srcParentCategoryId);

		for (HashMap<String, Object> assetCategoryHashMap :
				assetCategoriesHashMap) {

			long categoryId = (long)assetCategoryHashMap.get("categoryid");
			String name = (String)assetCategoryHashMap.get("name");
			CategoryMap categoryMap = null;

			_log.warn("Asset Category Name: " + name);

			try {
				categoryMap = _categoryMapLocalService.getCategoryMap(
					categoryId);
			}
			catch (NoSuchCategoryMapException noSuchCategoryMapException) {
			}

			if (categoryMap == null) {
				categoryMap = _categoryMapLocalService.addCategoryMap(
					srcGroupId, desGroupId, desParentCategoryId, categoryId,
					name, desAssetVocabularyId, assetCategoryServiceContext);
			}

			addCategory(
				srcGroupId, desGroupId, desAssetVocabularyId,
				categoryMap.getDesCategoryId(), srcVocabularyId, categoryId,
				assetCategoryServiceContext);
		}
	}

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws PortalException {

		_finder = _liferay6FinderUtils.getFinder();

		ServiceContext assetCategoryServiceContext = _getServiceContext(
			AssetCategory.class.getName(), actionRequest);

		ServiceContext assetVocabularyServiceContext = _getServiceContext(
			AssetVocabulary.class.getName(), actionRequest);

		try {
			List<OrganizationMap> organizationMaps =
				_organizationMapLocalService.getOrganizationMaps(-1, -1);

			for (OrganizationMap organizationMap : organizationMaps) {
				_log.warn("Organization Title: " + organizationMap.getTitle());

				Group group = GroupLocalServiceUtil.fetchGroup(
					organizationMap.getDesGroupId());

				if (group == null) {
					_log.error(
						"group does not exist, group id:" +
							organizationMap.getDesGroupId());

					continue;
				}

				List<HashMap<String, Object>> assetVocabulariesHashMap =
					_finder.findAssetVocabulary(
						liferay6Configuration.sourceCompanyId(),
						organizationMap.getSrcGroupId());

				for (HashMap<String, Object> assetVocabularyHashMap :
						assetVocabulariesHashMap) {

					long vocabularyId = (long)assetVocabularyHashMap.get(
						"vocabularyid");

					String name = (String)assetVocabularyHashMap.get("name");

					name = StringUtil.toLowerCase(name);

					AssetVocabulary assetVocabulary = addOrFetchVocabulary(
						organizationMap.getDesGroupId(), name,
						assetVocabularyServiceContext);

					_log.warn(
						"Asset Vocabulary Name: " + assetVocabulary.getName());

					addCategory(
						organizationMap.getSrcGroupId(),
						organizationMap.getDesGroupId(),
						assetVocabulary.getVocabularyId(), 0, vocabularyId, 0,
						assetCategoryServiceContext);
				}
			}
		}
		catch (Exception exception) {
			_log.error(exception);

			throw new PortalException(exception);
		}
	}

	protected volatile Liferay6Configuration liferay6Configuration;

	private ServiceContext _getServiceContext(
			String className, ActionRequest actionRequest)
		throws PortalException {

		ServiceContext serviceContext = ServiceContextFactory.getInstance(
			className, actionRequest);

		serviceContext.setAddGroupPermissions(true);
		serviceContext.setAddGuestPermissions(true);

		return serviceContext;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		EditLiferay6CategoryMapMVCActionCommand.class);

	@Reference
	private AssetVocabularyLocalService _assetVocabularyLocalService;

	@Reference
	private CategoryMapLocalService _categoryMapLocalService;

	private Liferay6Finder _finder;

	@Reference
	private Liferay6FinderUtils _liferay6FinderUtils;

	@Reference
	private OrganizationMapLocalService _organizationMapLocalService;

}