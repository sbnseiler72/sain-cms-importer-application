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

ResultRow row = (ResultRow)request.getAttribute(WebKeys.SEARCH_CONTAINER_RESULT_ROW);

OrganizationMap organizationMap = (OrganizationMap)row.getObject();
%>

<liferay-ui:icon-menu
	direction="left-side"
	icon="<%= StringPool.BLANK %>"
	markupView="lexicon"
	message="<%= StringPool.BLANK %>"
	showWhenSingleIcon="<%= true %>"
>

	<%
	for (String key : cmsImporterDisplayContext.getAllConvertProcessesKey()) {
		ConvertProcess convertProcess = cmsImporterDisplayContext.getConvertProcessesKey(key);

		String configurationMVCRenderCommand = convertProcess.getConfigurationMVCRenderCommand();
	%>

		<c:if test="<%= Validator.isNotNull(configurationMVCRenderCommand) %>">
			<liferay-portlet:renderURL var="configurationURL">
				<portlet:param name="mvcRenderCommandName" value="<%= configurationMVCRenderCommand %>" />
				<portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
				<portlet:param name="redirect" value="<%= currentURL %>" />
			</liferay-portlet:renderURL>

			<liferay-ui:icon
				message='<%= key+"-configuration" %>'
				url="<%= configurationURL %>"
			/>
		</c:if>

		<liferay-ui:icon
			message='<%= "Run "+key %>'
			onClick='<%=
				liferayPortletResponse.getNamespace() + "doConvert('" + key + "','" + organizationMap.getOrganizationMapId() + "', '" + ConvertProcess.CMD_RUN + "');"
			%>'
			url="javascript:;"
		/>

		<liferay-ui:icon
			message='<%= "Revert "+key %>'
			onClick='<%=
				liferayPortletResponse.getNamespace() + "doConvert('" + key + "','" + organizationMap.getOrganizationMapId() + "', '" + ConvertProcess.CMD_REVERT + "');"
			%>'
			url="javascript:;"
		/>

	<%
	}
	%>

</liferay-ui:icon-menu>