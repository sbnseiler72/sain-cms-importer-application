<%
    ConvertSetting englishDatabaseSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.ENGLISH_DATABASE_SETTING);
    String name = "";
    String address = "";
    String username = "";
    String password = "";
    if (englishDatabaseSetting != null){
        UnicodeProperties unicodeProperties = englishDatabaseSetting.getSettingsProperties();
        name = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_NAME, "");
        address = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_ADDRESS, "");
        username = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_USERNAME, "");
        password = unicodeProperties.getProperty(ConvertSettingConstants.ENGLISH_DATABASE_PASSWORD, "");
    }
%>

<%@include file="../init.jsp"%>

<portlet:actionURL name="editEnglishDatabaseSetting" var="editEnglishDatabaseSettingURL" />
<aui:form action="<%=editEnglishDatabaseSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (englishDatabaseSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (englishDatabaseSetting == null) ? 0 : englishDatabaseSetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="english-database-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.ENGLISH_DATABASE_USERNAME%>" value="<%=username%>" label="username" type="text" required="true"/>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.ENGLISH_DATABASE_PASSWORD%>" value="<%=password%>" label="password" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.ENGLISH_DATABASE_ADDRESS%>" value="<%=address%>" label="address" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.ENGLISH_DATABASE_NAME%>" value="<%=name%>" label="name" required="true"></aui:input>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>