<%
    ConvertSetting persianDatabaseSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.PERSIAN_DATABASE_SETTING);
    String name = "";
    String address = "";
    String username = "";
    String password = "";
    if (persianDatabaseSetting != null){
        UnicodeProperties unicodeProperties = persianDatabaseSetting.getSettingsProperties();
        name = unicodeProperties.getProperty(ConvertSettingConstants.PERSIAN_DATABASE_NAME, "");
        address = unicodeProperties.getProperty(ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, "");
        username = unicodeProperties.getProperty(ConvertSettingConstants.PERSIAN_DATABASE_USERNAME, "");
        password = unicodeProperties.getProperty(ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, "");
    }
%>


<%@include file="../init.jsp"%>

<portlet:actionURL name="editPersianDatabaseSetting" var="editPersianDatabaseSettingURL" />
<aui:form action="<%=editPersianDatabaseSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (persianDatabaseSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (persianDatabaseSetting == null) ? 0 : persianDatabaseSetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="persian-database-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.PERSIAN_DATABASE_USERNAME%>" value="<%=username%>" label="username" type="text" required="true"/>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD%>" value="<%=password%>" label="password" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS%>" value="<%=address%>" label="address" required="true"></aui:input>
                </aui:col>
            </aui:row>
            <aui:row>
                <aui:col width="50">
                    <aui:input name="<%=ConvertSettingConstants.PERSIAN_DATABASE_NAME%>" value="<%=name%>" label="name" required="true"></aui:input>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>