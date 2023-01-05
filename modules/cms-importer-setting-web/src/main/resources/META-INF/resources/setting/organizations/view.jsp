<%--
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
--%>

<%@ page import="com.liferay.portal.kernel.dao.search.SearchContainer" %>

<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %><%@
page import="ir.sain.cmsimporter.setting.context.OrganizationsDisplayContext" %>

<%@ page import="javax.portlet.PortletURL" %>

<%@ include file="/init.jsp" %>

<%
OrganizationsDisplayContext organizationsDisplayContext = (OrganizationsDisplayContext)request.getAttribute("organizationsDisplayContext");

SearchContainer<OrganizationMap> organizationSearchContainer = organizationsDisplayContext.getSearchContainer();

PortletURL portletURL = organizationsDisplayContext.getPortletURL();
%>

<div id="<portlet:namespace />OrganizationsContainer">
	<div class="closed container-fluid-1280 sidenav-container sidenav-right">
		<div id="<portlet:namespace />searchContextBankProfile">
			<aui:form action="<%= portletURL.toString() %>" method="post" name="fm">
				<aui:input name="redirect" type="hidden" value="<%= portletURL.toString() %>" />
				<aui:input name="organizationMapIds" type="hidden" />

				<liferay-ui:search-container
					id="organizations"
					searchContainer="<%= organizationSearchContainer %>"
				>
					<liferay-ui:search-container-row
						className="ir.sain.cmsimporter.model.OrganizationMap"
						keyProperty="organizationMapId"
						modelVar="organization"
					>
						<liferay-ui:search-container-column-text cssClass="important table-cell" name="title" />

						<liferay-ui:search-container-column-jsp align="right" path="/setting/organizations/action.jsp" />
					</liferay-ui:search-container-row>

					<liferay-ui:search-iterator
						displayStyle="list"
						markupView="lexicon"
					/>
				</liferay-ui:search-container>
			</aui:form>
		</div>
	</div>
</div>