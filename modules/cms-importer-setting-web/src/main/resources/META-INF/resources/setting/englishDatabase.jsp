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
ConvertSetting englishDatabaseSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.ENGLISH_DATABASE_SETTING);
String name = "";
String address = "";
String username = "";
String password = "";

if (englishDatabaseSetting != null) {
	UnicodeProperties unicodeProperties = englishDatabaseSetting.getSettingsProperties();

	name = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_NAME, "");
	address = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_ADDRESS, "");
	username = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_USER_NAME, "");
	password = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_PASSWORD, "");
}
%>

<portlet:actionURL name="editEnglishDatabaseSetting" var="editEnglishDatabaseSettingURL" />

<aui:form action="<%= editEnglishDatabaseSettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (englishDatabaseSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
	<aui:input name="convertSettingId" type="hidden" value="<%= (englishDatabaseSetting == null) ? 0 : englishDatabaseSetting.getConvertSettingId() %>" />
	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="english-database-setting">
			<aui:row>
				<aui:col width="50">
					<aui:input label="username" name="<%= ConvertSettingConstants.ENGLISH_DATABASE_USER_NAME %>" required="true" type="text" value="<%= username %>" />
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="password" name="<%= ConvertSettingConstants.ENGLISH_DATABASE_PASSWORD %>" required="true" value="<%= password %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="address" name="<%= ConvertSettingConstants.ENGLISH_DATABASE_ADDRESS %>" required="true" value="<%= address %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="name" name="<%= ConvertSettingConstants.ENGLISH_DATABASE_NAME %>" required="true" value="<%= name %>"></aui:input>
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>