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

package ir.sain.cmsimporter.setting.portlet;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;

import javax.portlet.Portlet;

import org.osgi.service.component.annotations.Component;

/**
 * @author Khoshniat Hossein
 */
@Component(
	enabled = false, immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.preferences-owned-by-group=true",
		"com.liferay.portlet.instanceable=false",
		"javax.portlet.display-name=CmsImporterRecovery",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/recovery.jsp",
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class CmsImporterRecoveryPortlet extends MVCPortlet {
}