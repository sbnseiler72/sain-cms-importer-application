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
    if (newsSetting != null){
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

<%@include file="../init.jsp"%>

<portlet:actionURL name="editNewsSetting" var="editNewsSettingURL" />
<aui:form action="<%=editNewsSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (newsSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (newsSetting == null) ? 0 : newsSetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="news-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_STRUCTURE_ID%>" value="<%=structureId%>" label="structure-id" type="text" required="true"/>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_PERSIAN_LIST_ID%>" value="<%=persianListId%>" label="persian-list-id" type="text" required="true"/>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_TEMPLATE_ID%>" value="<%=templateId%>" label="template-id" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_ENGLISH_LIST_ID%>" value="<%=englishListId%>" label="english-list-id" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <hr>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_FIELD_NAME%>" value="<%=fieldName%>" label="field-name" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_VOCABULARY_NAME%>" value="<%=vocabularyNewsName%>" label="vocabulary-news-name" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_FIELD_DATA_TYPE%>" value="<%=fieldDataType%>" label="field-data-type" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_VOCABULARY_RESOURCE_NAME%>" value="<%=vocabularyNewsResourceName%>" label="vocabulary-news-resource-name" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_FIELD_INDEX_TYPE%>" value="<%=fieldIndexType%>" label="field-index-type" required="true"></aui:input>
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_RESOURCE_PERSIAN_LIST_ID%>" value="<%=resourcePersianListId%>" label="news-resource-persian-list-id" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                </aui:col>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.NEWS_RESOURCE_ENGLISH_LIST_ID%>" value="<%=resourceEnglishListId%>" label="news-resource-english-list-id" required="true"></aui:input>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>