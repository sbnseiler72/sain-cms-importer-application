<%@ page import="com.liferay.petra.string.StringPool" %>
<%@include file="../init.jsp" %>

<%
    ConvertSetting cmsTypeSetting = ConvertSettingLocalServiceUtil.getConvertSettingByType(
            ConvertSettingConstants.CMS_SETTING);

    SettingDisplayContext settingDisplayContext = (SettingDisplayContext) request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);
    String[] cmsTypes = settingDisplayContext.getAllCMSTypes();
    String cmsTypeSelected = ConvertSettingLocalServiceUtil.getSetting(ConvertSettingConstants.CMS_SETTING,
            ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

    System.out.println("cmsTypeSelected = " + cmsTypeSelected);

//    if (cmsTypeSetting != null) {
//        UnicodeProperties unicodeProperties = cmsTypeSetting.getSettingsProperties();
//        cmsTypeSelected = unicodeProperties.getProperty(ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);
//    }

%>


<portlet:actionURL name="editMainSetting" var="editMainSettingURL"/>
<aui:form action="<%=editMainSettingURL%>" name="fm" cssClass="container-fluid-1280">

    <aui:input name="<%= Constants.CMD %>" type="hidden"
               value="<%= (cmsTypeSelected == null) ? Constants.ADD : Constants.UPDATE %>"/>
    <aui:input name="cmsTypeSettingId" type="hidden"
               value="<%= (cmsTypeSetting == null) ? 0 : cmsTypeSetting.getConvertSettingId() %>"/>

    <liferay-ui:error message="complete-the-required-fields" key="complete-the-required-fields"/>

    <aui:fieldset-group markupView="lexicon">

        <aui:fieldset label="cms-type-setting">
            <aui:row>
                <aui:col width="50">
                    <aui:col width="50">
                        <aui:select name="<%= ConvertSettingConstants.CMS_TYPE %>" label="cms-type">
                            <%
                                for (int i = 0; i < cmsTypes.length; i++) {
                                    String cmsType = cmsTypes[i];
                            %>
                            <aui:option value="<%=cmsType%>"
                                        selected="<%=cmsType.equals(cmsTypeSelected)%>"><liferay-ui:message
                                    key="<%=cmsType%>"/></aui:option>
                            <%
                                }
                            %>
                        </aui:select>
                    </aui:col>
                </aui:col>
            </aui:row>
        </aui:fieldset>
    </aui:fieldset-group>
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="<%=LanguageUtil.get(request,"submit")%>"/>
        <aui:button type="cancel"/>
    </aui:button-row>
</aui:form>