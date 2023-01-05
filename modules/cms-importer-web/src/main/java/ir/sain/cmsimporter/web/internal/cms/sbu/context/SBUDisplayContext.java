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

package ir.sain.cmsimporter.web.internal.cms.sbu.context;

import com.liferay.portal.kernel.portlet.PortalPreferences;
import com.liferay.portal.kernel.portlet.PortletPreferencesFactoryUtil;

import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.web.internal.context.util.CMSImporterRequestHelper;

import javax.servlet.http.HttpServletRequest;

/**
 * @author Nader Jafari
 */
public class SBUDisplayContext {

	public SBUDisplayContext(
		OrganizationMap organizationMap, HttpServletRequest httpServletRequest,
		SBUFinderUtils sbuFinderUtils) {

		_organizationMap = organizationMap;

		_sbuFinderUtils = sbuFinderUtils;

		_sbuFinder = _sbuFinderUtils.getFinder();

		_cmsImporterRequestHelper = new CMSImporterRequestHelper(
			httpServletRequest);
		_portalPreferences = PortletPreferencesFactoryUtil.getPortalPreferences(
			httpServletRequest);
	}

	private final CMSImporterRequestHelper _cmsImporterRequestHelper;
	private final OrganizationMap _organizationMap;
	private final PortalPreferences _portalPreferences;
	private final SBUFinder _sbuFinder;
	private final SBUFinderUtils _sbuFinderUtils;

}