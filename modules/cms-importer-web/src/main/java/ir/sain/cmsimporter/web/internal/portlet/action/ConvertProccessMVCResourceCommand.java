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


import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactory;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCResourceCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.servlet.ServletResponseUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.*;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author Marco Leo
 */
@Component(
        immediate = true,
        property = {

                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "mvc.command.name=convertProcess"
        },
        service = MVCResourceCommand.class
)
public class ConvertProccessMVCResourceCommand
        extends BaseMVCResourceCommand {

    @Override
    protected void doServeResource(
            ResourceRequest resourceRequest, ResourceResponse resourceResponse)
            throws Exception {

        System.out.println("ConverProccessMVCResourceCommand.doServeResource");

        String cmsType = _convertSettingLocalService.getSetting(ConvertSettingConstants.CMS_SETTING,
                ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

        ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(
                WebKeys.THEME_DISPLAY);

        HttpServletRequest httpServletRequest = _portal.getHttpServletRequest(
                resourceRequest);

        String key = ParamUtil.getString(
                resourceRequest, "key");

        long organizationMapId = ParamUtil.getLong(
                resourceRequest, "organizationMapId");

        OrganizationMap organizationMap = _organizationMapLocalService.getOrganizationMap(organizationMapId);

        System.out.println("organizationMapId = " + organizationMapId);
        System.out.println("key = " + key);

        if (Validator.isNotNull(key)) {
            ConvertProcess convertProcess = _convertProcessUtils.getConvertProcess(cmsType, key);
            convertProcess.convert(organizationMap, httpServletRequest);
        }

        JSONArray jsonArray = _jsonFactory.createJSONArray();


        JSONObject jsonObject = _jsonFactory.createJSONObject();

        jsonObject.put(
                "key",
                key);


        jsonArray.put(jsonObject);


        HttpServletResponse httpServletResponse =
                _portal.getHttpServletResponse(resourceResponse);

        httpServletResponse.setContentType(ContentTypes.APPLICATION_JSON);

        ServletResponseUtil.write(httpServletResponse, jsonArray.toString());
    }

    @Reference
    private JSONFactory _jsonFactory;

    @Reference
    private ConvertProcessUtils _convertProcessUtils;

    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private Portal _portal;

    @Reference
    ConvertSettingLocalService _convertSettingLocalService;

}