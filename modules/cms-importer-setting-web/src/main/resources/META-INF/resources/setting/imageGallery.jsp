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
ConvertSetting imageGallerySetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.IMAGE_GALLERY_SETTING);
String structureId = "";
String templateId = "";
String fieldName = "";
String fieldDataType = "";
String fieldIndexType = "";

if (imageGallerySetting != null) {
	UnicodeProperties unicodeProperties = imageGallerySetting.getSettingsProperties();

	structureId = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID, "");
	templateId = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID, "");
	fieldName = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME, "");
	fieldDataType = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE, "");
	fieldIndexType = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE, "");
}
%>

<portlet:actionURL name="editImageGallerySetting" var="editImageGallerySettingURL" />

<aui:form action="<%= editImageGallerySettingURL %>" cssClass="container-fluid-1280" name="fm">
	<aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (imageGallerySetting == null) ? Constants.ADD : Constants.UPDATE %>" />
	<aui:input name="convertSettingId" type="hidden" value="<%= (imageGallerySetting == null) ? 0 : imageGallerySetting.getConvertSettingId() %>" />
	<liferay-ui:error key="completeTheRequiredFields" message="complete-the-required-fields" />

	<aui:fieldset-group markupView="lexicon">
		<aui:fieldset label="image-gallery-setting">
			<aui:row>
				<aui:col width="50">
					<aui:input label="structure-id" name="<%= ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID %>" required="true" type="text" value="<%= structureId %>" />
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="template-id" name="<%= ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID %>" required="true" value="<%= templateId %>"></aui:input>
				</aui:col>
			</aui:row>

			<hr />

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-name" name="<%= ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME %>" required="true" value="<%= fieldName %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-data-type" name="<%= ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE %>" required="true" value="<%= fieldDataType %>"></aui:input>
				</aui:col>
			</aui:row>

			<aui:row>
				<aui:col width="50">
					<aui:input label="field-index-type" name="<%= ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE %>" required="true" value="<%= fieldIndexType %>"></aui:input>
				</aui:col>
			</aui:row>
		</aui:fieldset>
	</aui:fieldset-group>

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value='<%= LanguageUtil.get(request, "submit") %>' />
		<aui:button type="cancel" />
	</aui:button-row>
</aui:form>