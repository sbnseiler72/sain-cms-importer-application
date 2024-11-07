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

SearchContainer<OrganizationMap> commerceWishListSearchContainer = cmsImporterDisplayContext.getSearchContainer();

//    cmsImporterDisplayContext.getAllSourceOrganizations();

%>

<liferay-frontend:management-bar
	includeCheckBox="<%= true %>"
	searchContainerId="commerceWishLists"
>
	<liferay-frontend:management-bar-buttons>
		<liferay-frontend:management-bar-display-buttons
			disabled="<%= true %>"
			displayViews='<%= new String[] {"list"} %>'
			portletURL="<%= cmsImporterDisplayContext.getPortletURL() %>"
			selectedDisplayStyle="list"
		/>

		<liferay-portlet:renderURL var="generateAllOrganizationmapsURL">
			<portlet:param name="mvcRenderCommandName" value="editOrganizationMap" />
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</liferay-portlet:renderURL>

		<%--Todo just test--%>
		<liferay-portlet:actionURL name="editLiferay6JournalMap" var="generateAllLiferay6JournalMap">
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</liferay-portlet:actionURL>

		<liferay-portlet:actionURL name="verifyOrganizationFriendlyURL" var="verifyOrganizationFriendlyURLActionURL">
			<portlet:param name="redirect" value="<%= currentURL %>" />
			<portlet:param name="cmd" value="<%= Constants.UPDATE %>" />
		</liferay-portlet:actionURL>

		<liferay-portlet:actionURL name="editLiferay6DocumentMap" var="generateAllLiferay6DocumentMap">
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</liferay-portlet:actionURL>

		<liferay-portlet:actionURL name="editLiferay6GlobalOrganizationMap" var="addLiferay6GlobalOrganizaionMap">
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</liferay-portlet:actionURL>

		<liferay-portlet:actionURL name="editLiferay6CategoryMap" var="generateAllLiferay6CategoryMap">
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</liferay-portlet:actionURL>

        <liferay-portlet:actionURL name="editLiferay6AutomatedConverter" var="automatedConverter">
			<portlet:param name="redirect" value="<%= currentURL %>" />
		</liferay-portlet:actionURL>

		<liferay-frontend:add-menu
			inline="<%= true %>"
		>
			<liferay-frontend:add-menu-item
				title='<%= LanguageUtil.get(request, "generate-all-organization-maps") %>'
				url="<%= generateAllOrganizationmapsURL %>"
			/>
		</liferay-frontend:add-menu>

		<%--Todo just test--%>
		<liferay-frontend:management-bar-button href="<%= addLiferay6GlobalOrganizaionMap %>" label="add-liferay6-global-organization-map" />

		<liferay-frontend:management-bar-button href="<%= generateAllLiferay6CategoryMap %>" label="add-liferay6-categories" />

		<liferay-frontend:management-bar-button href="<%= generateAllLiferay6DocumentMap %>" label="add-liferay6-documnts" />

		<liferay-frontend:management-bar-button href="<%= verifyOrganizationFriendlyURLActionURL %>" label="verify-organization-friendly-url" />

		<liferay-frontend:management-bar-button href="<%= generateAllLiferay6JournalMap %>" label="add-liferay6-journals" />

		<liferay-frontend:management-bar-button href="<%= automatedConverter %>" label="automated-converter" />
	</liferay-frontend:management-bar-buttons>
</liferay-frontend:management-bar>

<div class="container-fluid-1280">
	<liferay-ui:search-container
		id="commerceWishLists"
		searchContainer="<%= commerceWishListSearchContainer %>"
	>
		<liferay-ui:search-container-row
			className="ir.sain.cmsimporter.model.OrganizationMap"
			keyProperty="organizationMapId"
			modelVar="organizationMap"
		>
		<%--	<liferay-ui:search-container-column-text
				cssClass="table-cell-content"
				name="id"
				property="organizationMapId"
			/>--%>

			<liferay-ui:search-container-column-text
				cssClass="important table-cell-content"
				name="name"
				property="title"
			/>

			<liferay-ui:search-container-column-text
					cssClass="important table-cell-content"
					name="Source Group"
					property="srcGroupId"
			/>

			<liferay-ui:search-container-column-text
					cssClass="important table-cell-content"
					name="Destination Group"
					property="desGroupId"
			/>

			<liferay-ui:search-container-column-text
					cssClass="important table-cell-content"
					name="Language ID"
					property="desLanguageId"
			/>

			<liferay-ui:search-container-column-text
					cssClass="important table-cell-content"
					name="Domain"
					property="srcDomain"
			/>



			<liferay-ui:search-container-column-jsp
				cssClass="entry-action-column"
				path="/organization_map_action.jsp"
			/>
		</liferay-ui:search-container-row>

		<liferay-ui:search-iterator
			markupView="lexicon"
		/>
	</liferay-ui:search-container>
</div>

<portlet:resourceURL id="convertProcess" var="convertProcessURL">
</portlet:resourceURL>

<script>
	<portlet:namespace />doConvert = function (key,organizationMapId,cmd) {
		let formData = new FormData();
		formData.append('<portlet:namespace />key', key);
		formData.append('<portlet:namespace />organizationMapId', organizationMapId);
		formData.append('<portlet:namespace />cmd', cmd);

		fetch(
			'<%= convertProcessURL %>',
			{
				body: formData,
				credentials: 'include',
				method: 'POST'
			}
		).then(
			function (response) {
				return response.ok ? response.json() : Promise.reject();
			}
		).then(
			function (response) {
				AUI().use(
					'liferay-notification',
					function() {
						new Liferay.Notification(
							{
								closeable: true,
								delay: {
									hide: 5000,
									show: 0
								},
								duration: 500,
								message: 'Ok Run '+ key,
								render: true,
								title: '',
								type: 'success'
							}
						);
					}
				);
			}
		);

	}
</script>
