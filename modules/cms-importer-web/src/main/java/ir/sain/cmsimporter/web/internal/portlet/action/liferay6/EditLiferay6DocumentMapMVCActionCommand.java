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
import com.liferay.asset.kernel.service.AssetCategoryLocalService;
import com.liferay.asset.kernel.service.AssetVocabularyLocalService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.Constants;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.StringUtil;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.exception.NoSuchCategoryMapException;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "mvc.command.name=editLiferay6DocumentMap"
        },
        service = MVCActionCommand.class
)
public class EditLiferay6DocumentMapMVCActionCommand extends BaseMVCActionCommand {


    @Override
    protected void doProcessAction(
            ActionRequest actionRequest, ActionResponse actionResponse)
            throws Exception {

        System.out.println("EditLiferay6DocumentMapMVCActionCommand.doProcessAction");

        try {
            List<OrganizationMap> organizationMaps = _organizationMapLocalService.getOrganizationMaps(-1,-1);

            for (int i = 0; i < organizationMaps.size(); i++) {


                OrganizationMap organizationMap =  organizationMaps.get(i);
                _log.warn("organizationMap.getTitle() = " + organizationMap.getTitle());

                ConvertProcess convertProcess = _convertProcessUtils.getConvertProcess("sbu",
                        "liferay6-document");
                convertProcess.convert(organizationMap, _portal.getHttpServletRequest(actionRequest));

            }
        }catch (Exception e){
            _log.error(e);
            throw new Exception(e);
        }

    }

    private Liferay6Finder _finder;

    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private CategoryMapLocalService _categoryMapLocalService;

    @Reference
    private SourceOrganizationUtils _sourceOrganizationUtils;

    @Reference
    private Portal _portal;

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;
    
    @Reference
    private AssetVocabularyLocalService _assetVocabularyLocalService;

    @Reference
    private AssetCategoryLocalService _assetCategoryLocalService;

    @Reference
    Liferay6FinderUtils liferay6FinderUtils;

    @Reference
    private ConvertProcessUtils _convertProcessUtils;

    private static final Log _log = LogFactoryUtil.getLog(
            EditLiferay6DocumentMapMVCActionCommand.class);

}