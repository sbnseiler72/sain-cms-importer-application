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

<%@ page import="com.liferay.portal.kernel.util.*" %>

<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %><%@
page import="ir.sain.cmsimporter.service.OrganizationMapLocalServiceUtil" %>

<%@ page import="java.util.ArrayList" %><%@
page import="java.util.List" %>

<%@ include file="../init.jsp" %>

<%
ConvertSetting structureConvertSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.STRUCTURE_SETTING);

List<KeyValuePair> rightList = new ArrayList<>();
List<KeyValuePair> leftList = new ArrayList<>();

String exceptionStructure = "";
String[] exceptionStructures = new String[0];

if (structureConvertSetting != null) {
	UnicodeProperties unicodeProperties = structureConvertSetting.getSettingsProperties();

	exceptionStructure = unicodeProperties.getProperty(ConvertSettingConstants.STRUCTURE_SETTING, "");

	exceptionStructures = exceptionStructure.split(",");

    // Pre-populate the rightList with saved exception structures
    for (String structureKey : exceptionStructures) {
        if (Validator.isNotNull(structureKey)) {
            rightList.add(new KeyValuePair(structureKey, structureKey));
        }
    }
}

    System.out.println("exceptionStructure = " + exceptionStructure);

List<OrganizationMap> organizations = OrganizationMapLocalServiceUtil.getOrganizationMaps(-1, -1);

OrganizationMap organization = organizations.get(0);

long defaultGroupId = GetterUtil.getLong(organization.getSrcGroupId());

for (OrganizationMap organizationMap : organizations) {
	String organizationTitle = organizationMap.getTitle();

	if (organizationTitle.equals("Global")) {
		defaultGroupId = GetterUtil.getLong(organizationMap.getSrcGroupId());
	}
}
%>

<portlet:actionURL name="selectStructureSetting" var="selectStructureSettingURL" />
<portlet:resourceURL id="getStructures" var="getStructuresURL" />

<aui:form
	action="<%= selectStructureSettingURL %>"
	cssClass="container-fluid-1280"
	name="fm"
	onSubmit='<%= "event.preventDefault(); " + liferayPortletResponse.getNamespace() + "saveConfiguration();" %>'
>
	<aui:input
		name="<%= Constants.CMD %>"
		type="hidden"
		value="<%= (structureConvertSetting == null) ? Constants.ADD : Constants.UPDATE %>"
	/>

	<aui:input
		name="convertSettingId"
		type="hidden"
		value="<%= (structureConvertSetting == null) ? 0 : structureConvertSetting.getConvertSettingId() %>"
	/>

	<aui:input
		id="exceptionStructures"
		name="preferences--exceptionStructures--"
		type="hidden"
		value='<%= (structureConvertSetting == null) ? "" : exceptionStructure %>'
	/>

	<liferay-frontend:fieldset>
		<aui:field-wrapper label="select-the-structure-so-that-it-does-not-convert">
			<aui:select label="select_organization" name="selectOrganization" required="true">

				<%
				for (OrganizationMap organizationMap : organizations) {
				%>

					<aui:option
						selected="<%= defaultGroupId == Long.parseLong(organizationMap.getSrcGroupId()) %>"
						value="<%= organizationMap.getSrcGroupId() %>"
					>
						<%= organizationMap.getTitle() + " - " + organizationMap.getDesOrganizationId() %>
					</aui:option>

				<%
				}
				%>

			</aui:select>

			<div id="<portlet:namespace />structureListsContainer">
				<liferay-ui:input-move-boxes
					leftBoxName="currentStructureColumns"
					leftList="<%= leftList %>"
					leftReorder="true"
					leftTitle="converts"
					rightBoxName="exceptionStructuresColumns"
					rightList="<%= rightList %>"
					rightReorder="true"
					rightTitle="wont-convert"
				/>
			</div>
		</aui:field-wrapper>
	</liferay-frontend:fieldset>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
	</aui:button-row>
</aui:form>

<aui:script>
	function <portlet:namespace />showError(message) {
	Liferay.Util.openToast({
	message: message,
	type: 'danger',
	title: '<liferay-ui:message key="error" />',
	toastProps: {
	autoClose: 5000
	}
	});
	}

	function <portlet:namespace />updateStructureLists(groupId) {
	AUI().use('aui-io-request', 'json', function(A) {
	A.io.request('${getStructuresURL}', {
	method: 'POST',
	data: {
	<portlet:namespace />groupId: groupId
	},
	dataType: 'json',
	on: {
	success: function(event, id, obj) {
	var response = this.get('responseData');

	if (response.status === 'error') {
	<portlet:namespace />showError(response.details);
	return;
	}

	var leftSelect = document.getElementsByName('<portlet:namespace />currentStructureColumns')[0];
	var rightSelect = document.getElementsByName('<portlet:namespace />exceptionStructuresColumns')[0];

    // Get current selections before clearing
    var currentExceptions = Array.from(rightSelect.options).map(opt => opt.value);


    leftSelect.innerHTML = '';
	rightSelect.innerHTML = '';

	response.regular.forEach(function(structure) {
    if (currentExceptions.includes(structure.value)) {
    var option = new Option(structure.label, structure.value);
    rightSelect.add(option);
    } else {
    var option = new Option(structure.label, structure.value);
    leftSelect.add(option);
    }
	});

	response.exceptions.forEach(function(structure) {
	if (!currentExceptions.includes(structure.value)) {
                            var option = new Option(structure.label, structure.value);
                            rightSelect.add(option);
                        }
	});
	},
	error: function(event, id, obj) {
	<portlet:namespace />showError('<liferay-ui:message key="an-error-occurred-while-fetching-structures" />');
	}
	}
	});
	});
	}

	AUI().ready(
	'aui-base',
	function(A) {
	A.one('#<portlet:namespace />selectOrganization').on(
	'change',
	function(event) {
	var selectedGroupId = this.val();
	<portlet:namespace />updateStructureLists(selectedGroupId);
	}
	);

	var initialGroupId = '<%= defaultGroupId %>';
	<portlet:namespace />updateStructureLists(initialGroupId);
	}
	);

	Liferay.provide(
	window,
	'<portlet:namespace />saveConfiguration',
	function() {
	document.getElementById("<portlet:namespace />exceptionStructures").value =
	Liferay.Util.listSelect(document.<portlet:namespace />fm.<portlet:namespace />exceptionStructuresColumns);
	submitForm(document.<portlet:namespace />fm);
	},
	['liferay-util-list-fields']
	);
</aui:script>
