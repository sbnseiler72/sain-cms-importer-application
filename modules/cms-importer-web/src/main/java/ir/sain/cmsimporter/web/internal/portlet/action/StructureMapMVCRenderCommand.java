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

import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCRenderCommand;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import ir.sain.cmsimporter.web.internal.context.CMSImporterDisplayContext;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=/structure-map"
	},
	service = MVCRenderCommand.class
)
public class StructureMapMVCRenderCommand implements MVCRenderCommand {

	@Override
	public String render(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws PortletException {

		HttpServletRequest httpServletRequest = portal.getHttpServletRequest(
			renderRequest);

		CMSImporterDisplayContext cmsImporterDisplayContext =
			new CMSImporterDisplayContext(
				convertProcessUtils, organizationService,
				sourceOrganizationServiceRegistry, organizationMapLocalService,
				dlAppLocalService, documentMapLocalService,
				_convertSettingLocalService, _sbuFinderUtils,
				httpServletRequest, renderRequest, renderResponse,
				"structure-map");

		renderRequest.setAttribute("currentPage", "/view_structure_map.jsp");

		renderRequest.setAttribute(
			WebKeys.PORTLET_DISPLAY_CONTEXT, cmsImporterDisplayContext);

		return "/view.jsp";
	}

	@Reference
	protected ConvertProcessUtils convertProcessUtils;

	@Reference
	protected DLAppLocalService dlAppLocalService;

	@Reference
	protected DocumentMapLocalService documentMapLocalService;

	@Reference
	protected OrganizationMapLocalService organizationMapLocalService;

	@Reference
	protected OrganizationService organizationService;

	@Reference
	protected Portal portal;

	@Reference
	protected SourceOrganizationServiceRegistry
		sourceOrganizationServiceRegistry;

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private SBUFinderUtils _sbuFinderUtils;

}