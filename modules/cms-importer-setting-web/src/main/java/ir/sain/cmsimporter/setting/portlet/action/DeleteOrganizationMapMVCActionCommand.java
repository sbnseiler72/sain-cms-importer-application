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

package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.ParamUtil;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
		"mvc.command.name=deleteOrganizationMap"
	},
	service = MVCActionCommand.class
)
public class DeleteOrganizationMapMVCActionCommand
	extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		long organizationMapId = ParamUtil.getLong(
			actionRequest, "organizationMapId");

		_organizationMapLocalService.deleteOrganizationMap(organizationMapId);
	}

	@Reference(unbind = "-")
	protected void setOrganizationMapLocalService(
		OrganizationMapLocalService organizationMapLocalService) {

		_organizationMapLocalService = organizationMapLocalService;
	}

	private OrganizationMapLocalService _organizationMapLocalService;

}