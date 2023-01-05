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

<%@ include file="/init.jsp" %>

<%
CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext)request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);

List<SourceOrganization> sourceOrganizations = cmsImporterDisplayContext.getAllSourceOrganizations();

List<Organization> organizations = OrganizationLocalServiceUtil.getOrganizations(-1, -1);
%>

<portlet:actionURL name="editOrganizationMap" var="editOrganizationMapActionURL" />

<aui:form action="<%= editOrganizationMapActionURL %>" cssClass="container-fluid-1280" method="post" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= Constants.UPDATE %>" />
	<aui:input name="redirect" type="hidden" value="<%= redirect %>" />

	<aui:fieldset-group markupView="lexicon">

		<%
		for (SourceOrganization sourceOrganization : sourceOrganizations) {
			OrganizationMap organizationMap = OrganizationMapLocalServiceUtil.getOrganizationMap(themeDisplay.getCompanyId(), sourceOrganization.getOrganizationId());
		%>

		<aui:fieldset label="<%= sourceOrganization.getName() %>">
			<c:if test="<%= organizationMap == null %>">
				<aui:input
					checked="<%= false %>"
					label="create-new-organization"
					name='<%= "createNewOrganization"+sourceOrganization.getOrganizationId() %>'
					type="toggle-switch"
				/>
			</c:if>

			<span><%= sourceOrganization.getURL() %></span>

			<aui:select
				disabled="<%= organizationMap!= null %>"
				label="destination-site"
				name='<%= "desOrganization"+sourceOrganization.getOrganizationId() %>'
			>
				<aui:option value="0"><liferay-ui:message key="new-site" /></aui:option>

				<%
				for (Organization organization : organizations) {
				%>

				<aui:option
						selected="<%= organizationMap!= null && (organizationMap.getDesOrganizationId() == organization.getOrganizationId()) %>"
						value="<%= organization.getOrganizationId() %>"><liferay-ui:message
						key="<%= organization.getName() %>"/></aui:option
				>

				<%
				}
				%>

			</aui:select>
		</aui:fieldset>

		<%
		}
		%>

	</aui:fieldset-group>

	<aui:button-row>
		<aui:button type="submit" />

		<aui:button href="<%= redirect %>" type="cancel" />
	</aui:button-row>
</aui:form>