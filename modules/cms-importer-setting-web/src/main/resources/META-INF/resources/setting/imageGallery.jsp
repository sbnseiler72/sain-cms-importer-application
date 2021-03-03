<%
    ConvertSetting imageGallerySetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.IMAGE_GALLERY_SETTING);
    String structureId = "";
    String templateId = "";
    String fieldName = "";
    String fieldDataType = "";
    String fieldIndexType = "";
    if (imageGallerySetting != null){
        UnicodeProperties unicodeProperties = imageGallerySetting.getSettingsProperties();
        structureId = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID, "");
        templateId = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID, "");
        fieldName = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME, "");
        fieldDataType = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE, "");
        fieldIndexType = unicodeProperties.getProperty(ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE, "");
    }
%>
<%@include file="../init.jsp"%>

<portlet:actionURL name="editImageGallerySetting" var="editImageGallerySettingURL" />
<aui:form action="<%=editImageGallerySettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (imageGallerySetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (imageGallerySetting == null) ? 0 : imageGallerySetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="image-gallery-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID%>" value="<%=structureId%>" label="structure-id" type="text" required="true"/>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID%>" value="<%=templateId%>" label="template-id" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <hr>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME%>" value="<%=fieldName%>" label="field-name" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE%>" value="<%=fieldDataType%>" label="field-data-type" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE%>" value="<%=fieldIndexType%>" label="field-index-type" required="true"></aui:input>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>