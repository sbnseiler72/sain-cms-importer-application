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
ConvertSetting documentSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.DOCUMENT_SETTING);
String currentDatabase = "";
String featureIds = "";
String fileExtensions = "";

if (documentSetting != null) {
	UnicodeProperties unicodeProperties = documentSetting.getSettingsProperties();

	featureIds = unicodeProperties.getProperty(ConvertSettingConstants.DOCUMENT_FEATURE_IDS, "");
	fileExtensions = unicodeProperties.getProperty(ConvertSettingConstants.DOCUMENT_FILE_EXTENSIONS, "");
}
%>

<portlet:actionURL name="editDocumentSetting" var="editDocumentSettingURL" />

<aui:form action="<%= editDocumentSettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (documentSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
	<aui:input name="convertSettingId" type="hidden" value="<%= (documentSetting == null) ? 0 : documentSetting.getConvertSettingId() %>" />
	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="english-database-setting">
			<aui:row>
				<aui:col width="100">
					<aui:input label="feature-ids" name="<%= ConvertSettingConstants.DOCUMENT_FEATURE_IDS %>" required="true" type="textarea" value="<%= featureIds %>" />
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>