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
ConvertSetting newsSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.NEWS_SETTING);
String structureId = "";
String templateId = "";
String fieldName = "";
String fieldDataType = "";
String fieldIndexType = "";
String persianListId = "";
String englishListId = "";
String resourcePersianListId = "";
String resourceEnglishListId = "";
String vocabularyNewsName = "";
String vocabularyNewsResourceName = "";

if (newsSetting != null) {
	UnicodeProperties unicodeProperties = newsSetting.getSettingsProperties();

	structureId = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_STRUCTURE_ID, "");
	templateId = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_TEMPLATE_ID, "");
	fieldName = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_FIELD_NAME, "");
	fieldDataType = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_FIELD_DATA_TYPE, "");
	fieldIndexType = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_FIELD_INDEX_TYPE, "");
	persianListId = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_PERSIAN_LIST_ID, "");
	englishListId = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_ENGLISH_LIST_ID, "");
	resourcePersianListId = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_RESOURCE_PERSIAN_LIST_ID, "");
	resourceEnglishListId = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_RESOURCE_ENGLISH_LIST_ID, "");
	vocabularyNewsName = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_VOCABULARY_NAME, "");
	vocabularyNewsResourceName = unicodeProperties.getProperty(ConvertSettingConstants.NEWS_VOCABULARY_RESOURCE_NAME, "");
}
%>

<portlet:actionURL name="editNewsSetting" var="editNewsSettingURL" />

<aui:form action="<%= editNewsSettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (newsSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
	<aui:input name="convertSettingId" type="hidden" value="<%= (newsSetting == null) ? 0 : newsSetting.getConvertSettingId() %>" />
	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="news-setting">
			<aui:row>
				<aui:col width="50">
					<aui:input label="structure-id" name="<%= ConvertSettingConstants.NEWS_STRUCTURE_ID %>" required="true" type="text" value="<%= structureId %>" />
				</aui:col>

				<aui:col width="50">
					<aui:input label="persian-list-id" name="<%= ConvertSettingConstants.NEWS_PERSIAN_LIST_ID %>" required="true" type="text" value="<%= persianListId %>" />
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="template-id" name="<%= ConvertSettingConstants.NEWS_TEMPLATE_ID %>" required="true" value="<%= templateId %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="english-list-id" name="<%= ConvertSettingConstants.NEWS_ENGLISH_LIST_ID %>" required="true" value="<%= englishListId %>"></aui:input>
				</aui:col>
			</aui:row>

			<hr />

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-name" name="<%= ConvertSettingConstants.NEWS_FIELD_NAME %>" required="true" value="<%= fieldName %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="vocabulary-news-name" name="<%= ConvertSettingConstants.NEWS_VOCABULARY_NAME %>" required="true" value="<%= vocabularyNewsName %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-data-type" name="<%= ConvertSettingConstants.NEWS_FIELD_DATA_TYPE %>" required="true" value="<%= fieldDataType %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="vocabulary-news-resource-name" name="<%= ConvertSettingConstants.NEWS_VOCABULARY_RESOURCE_NAME %>" required="true" value="<%= vocabularyNewsResourceName %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-index-type" name="<%= ConvertSettingConstants.NEWS_FIELD_INDEX_TYPE %>" required="true" value="<%= fieldIndexType %>"></aui:input>
				</aui:col>

				<aui:col width="50">
					<aui:input label="news-resource-persian-list-id" name="<%= ConvertSettingConstants.NEWS_RESOURCE_PERSIAN_LIST_ID %>" required="true" value="<%= resourcePersianListId %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
				</aui:col>

				<aui:col width="50">
					<aui:input label="news-resource-english-list-id" name="<%= ConvertSettingConstants.NEWS_RESOURCE_ENGLISH_LIST_ID %>" required="true" value="<%= resourceEnglishListId %>"></aui:input>
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>