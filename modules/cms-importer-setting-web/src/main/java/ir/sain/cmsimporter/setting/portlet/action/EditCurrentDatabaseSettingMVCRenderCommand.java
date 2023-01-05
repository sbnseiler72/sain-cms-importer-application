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

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCRenderCommand;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.setting.context.SettingDisplayContext;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
		"mvc.command.name=editCurrentDatabaseSetting"
	},
	service = MVCRenderCommand.class
)
public class EditCurrentDatabaseSettingMVCRenderCommand
	implements MVCRenderCommand {

	@Override
	public String render(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws PortletException {

		SettingDisplayContext settingDisplayContext = new SettingDisplayContext(
			renderResponse, renderRequest, null, "current-database");

		renderRequest.setAttribute(
			"currentPage", "/setting/currentDatabase.jsp");

		renderRequest.setAttribute(
			WebKeys.PORTLET_DISPLAY_CONTEXT, settingDisplayContext);

		return "/view.jsp";
	}

	@Reference(unbind = "-")
	protected void setConvertSettingLocalService(
		ConvertSettingLocalService convertSettingLocalService) {

		_convertSettingLocalService = convertSettingLocalService;
	}

	private ConvertSettingLocalService _convertSettingLocalService;

}