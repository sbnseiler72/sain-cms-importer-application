<%
    ConvertSetting documentSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.DOCUMENT_SETTING);
    String currentDatabase = "";
    String featureIds = "";
    String fileExtensions = "";
    if (documentSetting != null){
        UnicodeProperties unicodeProperties = documentSetting.getSettingsProperties();
        featureIds = unicodeProperties.getProperty(ConvertSettingConstants.DOCUMENT_FEATURE_IDS, "");
        fileExtensions = unicodeProperties.getProperty(ConvertSettingConstants.DOCUMENT_FILE_EXTENSIONS, "");
    }
%>

<%@include file="../init.jsp"%>

<portlet:actionURL name="editDocumentSetting" var="editDocumentSettingURL" />
<aui:form action="<%=editDocumentSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (documentSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (documentSetting == null) ? 0 : documentSetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="english-database-setting">
            <aui:row>
                <aui:col width="100">
                    <aui:input name="<%=ConvertSettingConstants.DOCUMENT_FEATURE_IDS%>" label="feature-ids" type="textarea" required="true" value="<%=featureIds%>" />
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>