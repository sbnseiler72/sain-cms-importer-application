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

package ir.sain.cmsimporter.web.internal.portlet.action;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ListTypeConstants;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.model.OrganizationConstants;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.*;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.exception.NullCurrentDatabaseSettingException;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletPreferences;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "mvc.command.name=editOrganizationMap"
        },
        service = MVCActionCommand.class
)
public class EditOrganizationMapMVCActionCommand extends BaseMVCActionCommand {


    @Override
    protected void doProcessAction(
            ActionRequest actionRequest, ActionResponse actionResponse)
            throws Exception {

        String cmd = ParamUtil.getString(actionRequest, Constants.CMD);


        try {
            if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
                updateOrganizationMaps(actionRequest);
            }
        } catch (Exception e) {
//            if (e instanceof NoSuchWishListException ||
//                    e instanceof PrincipalException) {
//
//                SessionErrors.add(actionRequest, e.getClass());
//            } else if (e instanceof CommerceWishListNameException) {
//                hideDefaultErrorMessage(actionRequest);
//                hideDefaultSuccessMessage(actionRequest);
//
//                SessionErrors.add(actionRequest, e.getClass());
//
//                actionResponse.setRenderParameter(
//                        "mvcRenderCommandName", "editCommerceWishList");
//            } else {
                throw e;
//            }
        }
    }



    protected void updateOrganizationMaps(ActionRequest actionRequest)
            throws PortalException, SQLException, ClassNotFoundException {
        ServiceContext organizationServiceContext = ServiceContextFactory.getInstance(Organization.class.getName(), actionRequest);
        organizationServiceContext.setAddGroupPermissions(true);
        ServiceContext organizationMapServiceContext = ServiceContextFactory.getInstance(OrganizationMap.class.getName(), actionRequest);

        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
        Company company = themeDisplay.getCompany();
        PortletPreferences preferences = actionRequest.getPreferences();

        long commerceWishListId = ParamUtil.getLong(
                actionRequest, "commerceWishListId");

        String name = ParamUtil.getString(actionRequest, "name");

		System.out.println(" **** EditOrganizationMapMVCActionCommand.updateCommerceWishList");




		SourceOrganizationService sourceOrganizationService = _sourceOrganizationUtils.getSourceOrganizationService("sbu");

        List<SourceOrganization> sourceOrganizationList =  sourceOrganizationService.getAllSrcOrganizations();
        for (int i = 0; i < sourceOrganizationList.size(); i++) {
            SourceOrganization sourceOrganization =  sourceOrganizationList.get(i);
            boolean createNewOrganization = ParamUtil.getBoolean(actionRequest, "createNewOrganization"+sourceOrganization.getOrganizationId());
            long desOrganization = ParamUtil.getLong(actionRequest, "desOrganization"+sourceOrganization.getOrganizationId());

            if(createNewOrganization){

                Organization organization;
                if (desOrganization <= 0) {
                    organization = _organizationService.addOrganization(OrganizationConstants.DEFAULT_PARENT_ORGANIZATION_ID, sourceOrganization.getName(), OrganizationConstants.TYPE_ORGANIZATION,
                            0, 0, ListTypeConstants.ORGANIZATION_STATUS_DEFAULT, "", true, organizationServiceContext);
                }else {
                    organization = _organizationService.fetchOrganization(desOrganization);
                    /*organization = _organizationService.addOrganization(desOrganization, sourceOrganization.getName(), OrganizationConstants.TYPE_ORGANIZATION,
                            0, 0, ListTypeConstants.ORGANIZATION_STATUS_DEFAULT, "", true, organizationServiceContext);*/
                }

                String srcURL = sourceOrganization.getURL();
                if (Validator.isNull(srcURL) || srcURL.length() == 0){

                    String currentDatabase = _convertSettingLocalService.getSetting(ConvertSettingConstants.CURRENT_DATABASE_SETTING, ConvertSettingConstants.CURRENT_DATABASE, "persian");

                    if (currentDatabase.equals("persian")){
                        srcURL = ROOT_PR;
                    }else {
                        srcURL = ROOT_EN;
                    }
                }

                srcURL = srcURL.replace('/', '_');

                _organizationMapLocalService.addOrganizationMap(themeDisplay.getCompanyId(), sourceOrganization.getOrganizationId(), sourceOrganization.getOrganizationId(),
                        sourceOrganization.getDomain(), srcURL, sourceOrganization.getLanguageId(), organization.getOrganizationId(),
                        organization.getGroupId(), "", "", sourceOrganization.getName(), organizationMapServiceContext);

            }
        }

//        ServiceContext serviceContext = ServiceContextFactory.getInstance(
//                CommerceWishList.class.getName(), actionRequest);
//
//        if (commerceWishListId > 0) {
//            _commerceWishListService.updateCommerceWishList(
//                    commerceWishListId, name, defaultWishList);
//        } else {
//            _commerceWishListService.addCommerceWishList(
//                    name, defaultWishList, serviceContext);
//        }
    }

    private String ROOT_PR = "root_PR";
    private String ROOT_EN = "root_EN";

    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private OrganizationService _organizationService;

    @Reference
    private SourceOrganizationUtils _sourceOrganizationUtils;

    @Reference
    private Portal _portal;

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;

}