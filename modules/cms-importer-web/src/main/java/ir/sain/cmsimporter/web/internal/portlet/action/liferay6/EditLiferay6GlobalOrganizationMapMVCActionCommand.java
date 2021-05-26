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

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.model.OrganizationMap;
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
import java.util.Map;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
        immediate = true,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration"},
        property = {
                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "mvc.command.name=editLiferay6GlobalOrganizationMap"
        },
        service = MVCActionCommand.class
)
public class EditLiferay6GlobalOrganizationMapMVCActionCommand extends BaseMVCActionCommand {


    @Override
    protected void doProcessAction(
            ActionRequest actionRequest, ActionResponse actionResponse)
            throws Exception {

        updateOrganizationMaps(actionRequest);

    }


    protected void updateOrganizationMaps(ActionRequest actionRequest)
            throws PortalException, SQLException, ClassNotFoundException {

        _finder = liferay6FinderUtils.getFinder();
        addGlobalSite(_liferay6Configuration.sourceCompanyId(), actionRequest);

    }

    private void addGlobalSite(long companyId, ActionRequest actionRequest) throws SQLException, ClassNotFoundException, PortalException {

        HashMap srcGlobalGroup = _finder.findGlobalGroup(companyId);
        long srcGroupId = (long) srcGlobalGroup.get("groupid");

        ServiceContext organizationMapServiceContext = ServiceContextFactory.getInstance(OrganizationMap.class.getName(), actionRequest);

        ThemeDisplay themeDisplay = (ThemeDisplay) actionRequest.getAttribute(WebKeys.THEME_DISPLAY);
        Group globalGroup = _groupLocalService.getCompanyGroup(themeDisplay.getCompanyId());

        _organizationMapLocalService.addOrganizationMap(themeDisplay.getCompanyId(), "",
                String.valueOf(srcGroupId), "", "", "fa_IR",
                0, globalGroup.getGroupId(), "fa_IR", "", "Global",
                organizationMapServiceContext);
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _liferay6Configuration =
                ConfigurableUtil.createConfigurable(
                        Liferay6Configuration.class,
                        properties);
    }


    protected volatile Liferay6Configuration
            _liferay6Configuration;

    private String ROOT_PR = "root_PR";
    private String ROOT_EN = "root_EN";
    private Liferay6Finder _finder;


    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private GroupLocalService _groupLocalService;

    @Reference
    Liferay6FinderUtils liferay6FinderUtils;

}