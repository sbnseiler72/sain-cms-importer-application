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

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.*;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.*;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.portlet.PortletPreferences;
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
                "mvc.command.name=editLiferay6OrganizationMap"
        },
        service = MVCActionCommand.class
)
public class EditLiferay6OrganizationMapMVCActionCommand extends BaseMVCActionCommand {


    @Override
    protected void doProcessAction(
            ActionRequest actionRequest, ActionResponse actionResponse)
            throws Exception {

        String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

        System.out.println("cmd = " + cmd);
//        Todo : remove this and correct

        updateOrganizationMaps(actionRequest);

//        try {
//            if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
//                updateOrganizationMaps(actionRequest);
//            }
//        } catch (Exception e) {
//                throw e;
//        }

    }


    protected void updateOrganizationMaps(ActionRequest actionRequest)
            throws PortalException, SQLException, ClassNotFoundException {


        System.out.println("HEREEEEEEEEEEEEEEEEEEEE OYYYYYYYYYYY");

        _finder = liferay6FinderUtils.getFinder();

        addOrganization(0, 0, actionRequest);

//        Add global site

        addGlobalSite(154, actionRequest);


    }

    private void addGlobalSite(long companyId,ActionRequest actionRequest) throws SQLException, ClassNotFoundException, PortalException {

        HashMap srcGlobalGroup = _finder.findGlobalGroup(154);
        long srcGroupId = (long) srcGlobalGroup.get("groupid");

        ServiceContext organizationMapServiceContext = ServiceContextFactory.getInstance(OrganizationMap.class.getName(), actionRequest);

        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
        Group globalGroup = _groupLocalService.getCompanyGroup(themeDisplay.getCompanyId());

        _organizationMapLocalService.addOrganizationMap(themeDisplay.getCompanyId(), "",
                String.valueOf(srcGroupId),"", "", "fa_IR",
                0, globalGroup.getGroupId(), "fa_IR", "", "Global",
                organizationMapServiceContext);
    }

    private void addOrganization(long srcParentOrganizationId, long desParentOrganizationId, ActionRequest actionRequest) throws SQLException, ClassNotFoundException, PortalException {

        ServiceContext organizationServiceContext = ServiceContextFactory.getInstance(Organization.class.getName(), actionRequest);
        organizationServiceContext.setAddGroupPermissions(true);

        ServiceContext organizationMapServiceContext = ServiceContextFactory.getInstance(OrganizationMap.class.getName(), actionRequest);

        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);

//        Todo: replace companyId with configuration

        List<HashMap> srcOrganizations = _finder.findOrganizations(154, srcParentOrganizationId);

        for (int i = 0; i < srcOrganizations.size(); i++) {

            HashMap srcGroup = null;
            long srcGroupId = 0;
            String srcFriendlyURL = "";
            Organization organization = null;

            HashMap hashMap = srcOrganizations.get(i);
            long srcOrganizationId = (long) hashMap.get("organizationid");
            String name = (String) hashMap.get("name");
            String type = (String) hashMap.get("type_");

            System.out.println("OID :: " + srcParentOrganizationId + " name = " + name);

            List<HashMap> srcGroups = _finder.findGroup(154, srcOrganizationId);


            if (srcGroups != null) {
                srcGroup = srcGroups.get(0);
                srcFriendlyURL = (String) srcGroup.get("friendlyurl");
                srcGroupId = (long) srcGroup.get("groupid");

                System.out.println("srcGroup.get(\"friendlyurl\") = " + srcGroup.get("friendlyurl"));
            }


            organization = _organizationService.addOrganization(desParentOrganizationId,
                    name, OrganizationConstants.TYPE_ORGANIZATION,
                    0, 0, ListTypeConstants.ORGANIZATION_STATUS_DEFAULT, "", true, organizationServiceContext);

            _organizationMapLocalService.addOrganizationMap(themeDisplay.getCompanyId(), String.valueOf(srcOrganizationId),
                    String.valueOf(srcGroupId),"", srcFriendlyURL, "fa_IR",
                    organization.getOrganizationId(), organization.getGroupId(), "fa_IR", "", name,
                    organizationMapServiceContext);

            addOrganization(srcOrganizationId, organization.getOrganizationId(), actionRequest);
        }

    }

    private String ROOT_PR = "root_PR";
    private String ROOT_EN = "root_EN";
    private Liferay6Finder _finder;


    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private OrganizationService _organizationService;

    @Reference
    private SourceOrganizationUtils _sourceOrganizationUtils;

    @Reference
    private Portal _portal;

    @Reference
    private GroupLocalService _groupLocalService;

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;

    @Reference
    Liferay6FinderUtils liferay6FinderUtils;

}