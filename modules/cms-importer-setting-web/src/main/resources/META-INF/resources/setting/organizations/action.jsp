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

<%@ page import="com.liferay.petra.string.StringPool" %><%@
page import="com.liferay.taglib.search.ResultRow" %>

<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %>

<%@ include file="/init.jsp" %>

<%
ResultRow row = (ResultRow)request.getAttribute("SEARCH_CONTAINER_RESULT_ROW");

OrganizationMap organizationMap = (OrganizationMap)row.getObject();
%>

<liferay-ui:icon-menu
	direction="left-side"
	icon="<%= StringPool.BLANK %>"
	markupView="lexicon"
	message="<%= StringPool.BLANK %>"
>
	<portlet:actionURL name="rewriteWebPart" var="rewriteWebPart">
		<portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
	</portlet:actionURL>

	<liferay-ui:icon message="part rewrite web" url="${rewriteWebPart}" />

	<portlet:actionURL name="deleteDocumentsMap" var="deleteDocumentsMap">
		<portlet:param
			name="organizationMapId"
			value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>"
		/>
	</portlet:actionURL>

	<liferay-ui:icon message="delete documents map" url="${deleteDocumentsMap}" />

	<portlet:actionURL name="deleteJournalsMap" var="deleteJournalsMap">
		<portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
		<portlet:param name="type" value="all" />
	</portlet:actionURL>

	<liferay-ui:icon message="all delete journal maps" url="${deleteJournalsMap}" />

	<portlet:actionURL name="deleteJournalsMap" var="deleteJournalsMap">
		<portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
		<portlet:param name="type" value="news" />
	</portlet:actionURL>

	<liferay-ui:icon message="delete news" url="${deleteJournalsMap}" />

	<portlet:actionURL name="deleteJournalsMap" var="deleteJournalsMap">
		<portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
		<portlet:param name="type" value="image-gallery" />
	</portlet:actionURL>

	<liferay-ui:icon message="delete gallery images" url="${deleteJournalsMap}" />

	<portlet:actionURL name="deleteOrganizationMap" var="deleteOrganizationMap">
		<portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
	</portlet:actionURL>

	<liferay-ui:icon message="delete organization" url="${deleteOrganizationMap}" />
</liferay-ui:icon-menu>