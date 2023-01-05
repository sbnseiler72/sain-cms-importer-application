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

<%
ConvertSetting webPartSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.WEB_PART_SETTING);
String structureId = "";
String templateId = "";
String fieldName = "";
String fieldDataType = "";
String fieldIndexType = "";
String persianBaseURL = "";
String englishBaseURL = "";
String featureIds = "";
String username = "";
String password = "";

if (webPartSetting != null) {
	UnicodeProperties unicodeProperties = webPartSetting.getSettingsProperties();

	structureId = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_STRUCTURE_ID, "");
	templateId = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_TEMPLATE_ID, "");
	fieldName = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FIELD_NAME, "");
	fieldDataType = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE, "");
	fieldIndexType = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE, "");
	persianBaseURL = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL, "");
	englishBaseURL = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL, "");
	featureIds = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FEATURE_IDS, "");
	username = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_USER_NAME, "");
	password = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_PASSWORD, "");
}
%>

<%@ include file="/init.jsp" %>

<portlet:actionURL name="editWebPartSetting" var="editWebPartSettingURL" />

<aui:form action="<%= editWebPartSettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (webPartSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
	<aui:input name="convertSettingId" type="hidden" value="<%= (webPartSetting == null) ? 0 : webPartSetting.getConvertSettingId() %>" />
	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="web-part-setting">
			<aui:row>
				<aui:col width="50">
					<aui:input label="structure-id" name="<%= ConvertSettingConstants.WEB_PART_STRUCTURE_ID %>" required="true" type="text" value="<%= structureId %>" />
				</aui:col>

				<aui:col width="50">
					<aui:input label="persian-base-url" name="<%= ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL %>" required="true" type="text" value="<%= persianBaseURL %>" />
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="template-id" name="<%= ConvertSettingConstants.WEB_PART_TEMPLATE_ID %>" required="true" value="<%= templateId %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="english-base-URL" name="<%= ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL %>" required="true" value="<%= englishBaseURL %>"></aui:input>
				</aui:col>
			</aui:row>

			<hr />

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-name" name="<%= ConvertSettingConstants.WEB_PART_FIELD_NAME %>" required="true" value="<%= fieldName %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="feature-ids" name="<%= ConvertSettingConstants.WEB_PART_FEATURE_IDS %>" required="true" type="textarea" value="<%= featureIds %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-data-type" name="<%= ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE %>" required="true" value="<%= fieldDataType %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="username" name="<%= ConvertSettingConstants.WEB_PART_USER_NAME %>" required="true" value="<%= username %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-index-type" name="<%= ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE %>" required="true" value="<%= fieldIndexType %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="password" name="<%= ConvertSettingConstants.WEB_PART_PASSWORD %>" required="true" value="<%= password %>"></aui:input>
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>