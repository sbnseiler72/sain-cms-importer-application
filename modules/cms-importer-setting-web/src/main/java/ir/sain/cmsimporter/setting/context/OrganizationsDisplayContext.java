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

package ir.sain.cmsimporter.setting.context;

import com.liferay.portal.kernel.dao.search.SearchContainer;
import com.liferay.portal.kernel.exception.PortalException;

import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;

import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

/**
 * @author Nader Jafari
 */
public class OrganizationsDisplayContext {

	public OrganizationsDisplayContext(
		RenderResponse renderResponse, RenderRequest renderRequest,
		OrganizationMapLocalService organizationMapLocalService) {

		_renderResponse = renderResponse;
		_renderRequest = renderRequest;
		_organizationMapLocalService = organizationMapLocalService;
	}

	public PortletURL getPortletURL() {
		PortletURL portletURL = _renderResponse.createRenderURL();

		portletURL.setParameter("mvcRenderCommandName", "editOrganizations");

		return portletURL;
	}

	public SearchContainer<OrganizationMap> getSearchContainer()
		throws PortalException {

		if (_searchContainer != null) {
			return _searchContainer;
		}

		_searchContainer = new SearchContainer<>(
			_renderRequest, getPortletURL(), null, null);

		_searchContainer.setEmptyResultsMessage("no-items-were-found");
		_searchContainer.setOrderByCol(null);
		_searchContainer.setOrderByComparator(null);
		_searchContainer.setOrderByType(null);

		_searchContainer.setDeltaConfigurable(true);
		_searchContainer.setTotal(
			_organizationMapLocalService.getOrganizationMapsCount());
		_searchContainer.setResults(
			_organizationMapLocalService.getOrganizationMaps(-1, -1));

		return _searchContainer;
	}

	private final OrganizationMapLocalService _organizationMapLocalService;
	private final RenderRequest _renderRequest;
	private final RenderResponse _renderResponse;
	private SearchContainer<OrganizationMap> _searchContainer;

}