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

package ir.sain.cmsimporter.web.internal.portlet.action;

import com.liferay.portal.kernel.portlet.bridges.mvc.MVCRenderCommand;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import ir.sain.cmsimporter.web.internal.context.SettingDisplayContext;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import org.osgi.service.component.annotations.Component;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=editConvertSetting"
	},
	service = MVCRenderCommand.class
)
public class EditConvertSettingMVCRenderCommand implements MVCRenderCommand {

	@Override
	public String render(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws PortletException {

		SettingDisplayContext settingDisplayContext = new SettingDisplayContext(
			renderResponse, renderRequest, "current-database");

		renderRequest.setAttribute(
			"currentPage", "/setting/currentDatabase.jsp");

		renderRequest.setAttribute(
			WebKeys.PORTLET_DISPLAY_CONTEXT, settingDisplayContext);

		return "/setting.jsp";
	}

}