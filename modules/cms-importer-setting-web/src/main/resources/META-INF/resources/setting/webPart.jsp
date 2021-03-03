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
    if (webPartSetting != null){
        UnicodeProperties unicodeProperties = webPartSetting.getSettingsProperties();
        structureId = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_STRUCTURE_ID, "");
        templateId = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_TEMPLATE_ID, "");
        fieldName = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FIELD_NAME, "");
        fieldDataType = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE, "");
        fieldIndexType = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE, "");
        persianBaseURL = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL, "");
        englishBaseURL = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL, "");
        featureIds = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_FEATURE_IDS, "");
        username = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_USERNAME, "");
        password = unicodeProperties.getProperty(ConvertSettingConstants.WEB_PART_PASSWORD, "");
    }
%>

<%@include file="../init.jsp"%>

<portlet:actionURL name="editWebPartSetting" var="editWebPartSettingURL" />
<aui:form action="<%=editWebPartSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (webPartSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (webPartSetting == null) ? 0 : webPartSetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="web-part-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_STRUCTURE_ID%>" value="<%=structureId%>" label="structure-id" type="text" required="true"/>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL%>" value="<%=persianBaseURL%>" label="persian-base-url" type="text" required="true"/>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_TEMPLATE_ID%>" value="<%=templateId%>" label="template-id" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL%>" value="<%=englishBaseURL%>" label="english-base-URL" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <hr>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_FIELD_NAME%>" value="<%=fieldName%>" label="field-name" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input type="textarea" name="<%=ConvertSettingConstants.WEB_PART_FEATURE_IDS%>" value="<%=featureIds%>" label="feature-ids" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE%>" value="<%=fieldDataType%>" label="field-data-type" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_USERNAME%>" value="<%=username%>" label="username" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE%>" value="<%=fieldIndexType%>" label="field-index-type" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.WEB_PART_PASSWORD%>" value="<%=password%>" label="password" required="true"></aui:input>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>