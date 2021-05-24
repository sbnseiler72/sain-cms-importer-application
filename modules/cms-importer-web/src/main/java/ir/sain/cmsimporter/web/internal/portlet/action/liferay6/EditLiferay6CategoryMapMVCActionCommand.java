/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 * <p>
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 * <p>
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
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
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
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
        immediate = true,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration"},
        property = {
                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "mvc.command.name=editLiferay6CategoryMap"
        },
        service = MVCActionCommand.class
)
public class EditLiferay6CategoryMapMVCActionCommand extends BaseMVCActionCommand {


    @Override
    protected void doProcessAction(
            ActionRequest actionRequest, ActionResponse actionResponse)
            throws Exception {

        _finder = liferay6FinderUtils.getFinder();

        ServiceContext assetCategoryServiceContext = getServiceContext(
                AssetCategory.class.getName(), actionRequest);

        ServiceContext assetVocabularyServiceContext = getServiceContext(
                AssetVocabulary.class.getName(), actionRequest);

        try {
            List<OrganizationMap> organizationMaps = _organizationMapLocalService.getOrganizationMaps(-1, -1);

            for (int i = 0; i < organizationMaps.size(); i++) {


                OrganizationMap organizationMap = organizationMaps.get(i);

                _log.warn("Organization Title: " + organizationMap.getTitle());

                List<HashMap> assetVocabulariesHashMap = _finder.findAssetVocabulary(_liferay6Configuration.sourceCompanyId(),
                        organizationMap.getSrcGroupId());

                for (int j = 0; j < assetVocabulariesHashMap.size(); j++) {

                    HashMap assetVocabularyHashMap = assetVocabulariesHashMap.get(j);

                    long vocabularyId = (long) assetVocabularyHashMap.get("vocabularyid");
                    String name = (String) assetVocabularyHashMap.get("name");
                    name = StringUtil.toLowerCase(name);

                    AssetVocabulary assetVocabulary = addOrFetchVocabulary(organizationMap.getDesGroupId(), name, assetVocabularyServiceContext);

                    _log.warn("Asset Vocabulary Name: " + assetVocabulary.getName());

                    addCategory(organizationMap.getSrcGroupId(), organizationMap.getDesGroupId(),
                            assetVocabulary.getVocabularyId(), 0, vocabularyId, 0
                            , assetCategoryServiceContext);
                }
            }
        } catch (Exception e) {
            _log.error(e);
            throw new Exception(e);
        }

    }


    protected void addCategory(String srcGroupId, long desGroupId, long desAssetVocabularyId, long desParentCategoryId, long srcVocabularyId,
                               long srcParentCategoryId, ServiceContext assetCategoryServiceContext) throws SQLException, ClassNotFoundException, PortalException {

        List<HashMap> assetCategoriesHashMap = _finder.findAssetCategory(srcVocabularyId, srcParentCategoryId);

        for (int k = 0; k < assetCategoriesHashMap.size(); k++) {

            HashMap assetCategoryHashMap = assetCategoriesHashMap.get(k);
            long categoryId = (long) assetCategoryHashMap.get("categoryid");
            String name = (String) assetCategoryHashMap.get("name");
            CategoryMap categoryMap = null;

            _log.warn("Asset Category Name: " + name);

            try {
                categoryMap = _categoryMapLocalService.getCategoryMap(categoryId);
            } catch (NoSuchCategoryMapException nscme) {
            }

            if (categoryMap == null) {
                categoryMap = _categoryMapLocalService.addCategoryMap(srcGroupId, desGroupId, desParentCategoryId,
                        categoryId, name, desAssetVocabularyId, assetCategoryServiceContext);
            }

            addCategory(srcGroupId, desGroupId, desAssetVocabularyId, categoryMap.getDesCategoryId(),
                    srcVocabularyId, categoryId, assetCategoryServiceContext);
        }

    }

    public AssetVocabulary addOrFetchVocabulary(long groupId, String name, ServiceContext serviceContext) throws PortalException {

        AssetVocabulary assetVocabulary = _assetVocabularyLocalService.fetchGroupVocabulary(groupId, name);

        if (assetVocabulary == null) {
            assetVocabulary = _assetVocabularyLocalService.addVocabulary(serviceContext.getUserId(), groupId, name, serviceContext);
        }

        return assetVocabulary;
    }


    private ServiceContext getServiceContext(String className, ActionRequest actionRequest) throws PortalException {

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                className, actionRequest);

        serviceContext.setAddGuestPermissions(true);
        serviceContext.setAddGroupPermissions(true);

        return serviceContext;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _liferay6Configuration =
                ConfigurableUtil.createConfigurable(
                        Liferay6Configuration.class,
                        properties);
    }

    private Liferay6Finder _finder;

    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private CategoryMapLocalService _categoryMapLocalService;

    @Reference
    private AssetVocabularyLocalService _assetVocabularyLocalService;

    @Reference
    Liferay6FinderUtils liferay6FinderUtils;

    protected volatile Liferay6Configuration
            _liferay6Configuration;

    private static final Log _log = LogFactoryUtil.getLog(
            EditLiferay6CategoryMapMVCActionCommand.class);

}