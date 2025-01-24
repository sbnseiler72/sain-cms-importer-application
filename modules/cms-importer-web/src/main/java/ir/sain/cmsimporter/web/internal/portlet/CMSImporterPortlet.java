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

package ir.sain.cmsimporter.web.internal.portlet;

import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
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

import java.io.IOException;

import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author jafari
 */
@Component(
	immediate = true,
	property = {
		"com.liferay.portlet.display-category=category.sample",
		"com.liferay.portlet.header-portlet-css=/css/main.css",
		"com.liferay.portlet.preferences-owned-by-group=true",
		"com.liferay.portlet.instanceable=false",
		"javax.portlet.display-name=CMSImporter",
		"javax.portlet.init-param.template-path=/",
		"javax.portlet.init-param.view-template=/view.jsp",
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"javax.portlet.resource-bundle=content.Language",
		"javax.portlet.security-role-ref=power-user,user"
	},
	service = Portlet.class
)
public class CMSImporterPortlet extends MVCPortlet {

	@Override
	public void doView(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {

		super.doView(renderRequest, renderResponse);
	}

	@Override
	public void render(
			RenderRequest renderRequest, RenderResponse renderResponse)
		throws IOException, PortletException {

		HttpServletRequest httpServletRequest = portal.getHttpServletRequest(
			renderRequest);

		CMSImporterDisplayContext cmsImporterDisplayContext =
			new CMSImporterDisplayContext(
				convertProcessUtils, organizationService,
				sourceOrganizationServiceRegistry, organizationMapLocalService,
				dlAppLocalService, documentMapLocalService,
				_convertSettingLocalService, _sbuFinderUtils,
				httpServletRequest, renderRequest, renderResponse, "main");

		renderRequest.setAttribute(
			WebKeys.PORTLET_DISPLAY_CONTEXT, cmsImporterDisplayContext);

		super.render(renderRequest, renderResponse);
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