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

<%@ page import="com.liferay.dynamic.data.mapping.model.DDMStructure" %><%@
page import="com.liferay.dynamic.data.mapping.service.DDMStructureLocalServiceUtil" %><%@
page import="com.liferay.portal.kernel.model.Group" %><%@
page import="com.liferay.portal.kernel.service.GroupLocalServiceUtil" %>

<%@ include file="/init.jsp" %>

<%
CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext)request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);
%>

<liferay-frontend:management-bar
	searchContainerId="commerceWishLists"
>
	<liferay-frontend:management-bar-buttons>
		<portlet:actionURL name="/structure_map/edit" var="deleteAllStructureMap">
			<portlet:param name="<%= Constants.CMD %>" value="delete-all-structure-maps" />
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</portlet:actionURL>

		<liferay-frontend:management-bar-button
			href="<%= deleteAllStructureMap %>"
			label="delete-all-structure-maps"
		/>
	</liferay-frontend:management-bar-buttons>
</liferay-frontend:management-bar>

<div class="container-fluid-1280">
	<liferay-ui:search-container
		id="commerceWishLists"
		searchContainer="<%= cmsImporterDisplayContext.getStructureMapSearchContainer() %>"
	>
		<liferay-ui:search-container-row
			className="ir.sain.cmsimporter.model.StructureMap"
			keyProperty="structureMapId"
			modelVar="structureMap"
		>

			<%
			DDMStructure ddmStructure = null;
			Group structureGroup = null;

			try {
				ddmStructure = DDMStructureLocalServiceUtil.getDDMStructure(structureMap.getDesStructureId());

				structureGroup = GroupLocalServiceUtil.getGroup(ddmStructure.getGroupId());
			}
			catch (Exception exception) {
			}
			%>

			<liferay-ui:search-container-column-text
				cssClass="important table-cell-content"
				name="id"
				property="structureMapId"
			/>

			<liferay-ui:search-container-column-text
				cssClass="important table-cell-content"
				name="desStructureId"
				property="desStructureId"
			/>

			<liferay-ui:search-container-column-text
				cssClass="important table-cell-content"
				name="name"
			>
				<%= (ddmStructure != null) ? ddmStructure.getName(LocaleUtil.getSiteDefault()) : "" %>
			</liferay-ui:search-container-column-text>

			<liferay-ui:search-container-column-text
				cssClass="important table-cell-content"
				name="site"
			>
				<%= (structureGroup != null) ? structureGroup.getName(LocaleUtil.getSiteDefault()) : "" %>
			</liferay-ui:search-container-column-text>

			<liferay-ui:search-container-column-jsp
				cssClass="entry-action-column"
				path="/structure_map_action.jsp"
			/>
		</liferay-ui:search-container-row>

		<liferay-ui:search-iterator
			markupView="lexicon"
		/>
	</liferay-ui:search-container>
</div>