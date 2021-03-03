
<%
    ConvertSetting currentDatabaseSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(ConvertSettingConstants.CURRENT_DATABASE_SETTING);
    String currentDatabase = "";
    boolean persianSelected = false;
    boolean englishSelected = false;
    if (currentDatabaseSetting != null){
        UnicodeProperties unicodeProperties = currentDatabaseSetting.getSettingsProperties();
        currentDatabase = unicodeProperties.getProperty(ConvertSettingConstants.CURRENT_DATABASE, "persian");
        if (currentDatabase.equals("persian")){
            persianSelected = true;
        }else {
            englishSelected = true;
        }
    }
%>

<%@include file="../init.jsp"%>

<portlet:actionURL name="editCurrentDatabaseSetting" var="editCurrentDatabaseSettingURL" />
<aui:form action="<%=editCurrentDatabaseSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= (currentDatabaseSetting == null) ? Constants.ADD : Constants.UPDATE %>" />
    <aui:input name="convertSettingId" type="hidden" value="<%= (currentDatabaseSetting == null) ? 0 : currentDatabaseSetting.getConvertSettingId() %>" />
    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="database-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:col width="50">
                        <aui:select name="<%= ConvertSettingConstants.CURRENT_DATABASE %>" label="current-database">
                            <aui:option value="persian" selected="<%=persianSelected%>" ><liferay-ui:message key="persian"/></aui:option>
                            <aui:option value="english" selected="<%=englishSelected%>" ><liferay-ui:message key="english"/></aui:option>
                        </aui:select>
                    </aui:col>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>" />
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>