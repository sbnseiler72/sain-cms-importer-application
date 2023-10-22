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
ConvertSetting currentDatabaseSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.CURRENT_DATABASE_SETTING);
String currentDatabase = "";
boolean persianSelected = false;
boolean englishSelected = false;

String databaseEngine = StringPool.BLANK;

if (currentDatabaseSetting != null) {
	UnicodeProperties unicodeProperties = currentDatabaseSetting.getSettingsProperties();

	currentDatabase = unicodeProperties.getProperty(ConvertSettingConstants.CURRENT_DATABASE, "persian");

	databaseEngine = unicodeProperties.getProperty(ConvertSettingConstants.DATABASE_ENGINE, "postgres");

	if (currentDatabase.equals("persian")) {
		persianSelected = true;
	}
	else {
		englishSelected = true;
	}
}
%>

<portlet:actionURL name="editCurrentDatabaseSetting" var="editCurrentDatabaseSettingURL" />

<aui:form action="<%= editCurrentDatabaseSettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (currentDatabaseSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
	<aui:input name="convertSettingId" type="hidden" value="<%= (currentDatabaseSetting == null) ? 0 : currentDatabaseSetting.getConvertSettingId() %>" />
	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="database-engine">
			<aui:row>
				<aui:col width="50">
					<aui:col width="50">
						<aui:select label="database-engine" name="<%= ConvertSettingConstants.DATABASE_ENGINE %>">
							<aui:option selected='<%= databaseEngine.equals("oracle") %>' value="oracle"><liferay-ui:message key="oracle" /></aui:option>
							<aui:option selected='<%= databaseEngine.equals("postgres") %>' value="postgres"><liferay-ui:message key="postgres" /></aui:option>
						</aui:select>
					</aui:col>
				</aui:col>
			</aui:row>
		</aui:fieldset>

		<aui:fieldset label="database-setting">
			<aui:row>
				<aui:col width="50">
					<aui:col width="50">
						<aui:select label="current-database" name="<%= ConvertSettingConstants.CURRENT_DATABASE %>">
							<aui:option selected="<%= persianSelected %>" value="persian"><liferay-ui:message key="persian" /></aui:option>
							<aui:option selected="<%= englishSelected %>" value="english"><liferay-ui:message key="english" /></aui:option>
						</aui:select>
					</aui:col>
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>