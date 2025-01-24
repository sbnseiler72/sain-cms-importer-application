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

<%@ page import="ir.sain.cmsimporter.model.StructureMap" %>

<%@ include file="/init.jsp" %>

<%
CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext)request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);

ResultRow row = (ResultRow)request.getAttribute(WebKeys.SEARCH_CONTAINER_RESULT_ROW);

StructureMap structureMap = (StructureMap)row.getObject();
%>

<liferay-ui:icon-menu
	direction="left-side"
	icon="<%= StringPool.BLANK %>"
	markupView="lexicon"
	message="actions"
	showWhenSingleIcon="<%= true %>"
>
	<portlet:actionURL name="/structure_map/edit" var="deleteStructureMap">
		<portlet:param name="<%= Constants.CMD %>" value="<%= Constants.DELETE %>" />
		<portlet:param name="redirect" value="<%= currentURL %>" />
		<portlet:param name="structureMapId" value="<%= String.valueOf(structureMap.getStructureMapId()) %>" />
	</portlet:actionURL>

	<portlet:actionURL name="/structure_map/edit" var="deleteAllJournals">
		<portlet:param name="<%= Constants.CMD %>" value="delete-all-journals" />
		<portlet:param name="redirect" value="<%= currentURL %>" />
		<portlet:param name="structureMapId" value="<%= String.valueOf(structureMap.getStructureMapId()) %>" />
	</portlet:actionURL>

	<liferay-ui:icon
		message="delete"
		url="<%= deleteStructureMap %>"
	/>

	<liferay-ui:icon
		message="delete-all-journals"
		url="<%= deleteAllJournals %>"
	/>
</liferay-ui:icon-menu>