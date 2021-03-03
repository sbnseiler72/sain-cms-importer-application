<%@ page import="ir.sain.cmsimporter.convert.ConvertProcess" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %><%--
  Created by IntelliJ IDEA.
  User: jafari
  Date: 25/11/2019
  Time: 01:30 PM
  To change this template use File | Settings | File Templates.
--%>

<%@ include file="/init.jsp" %>

<%
    CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext) request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);
    ResultRow row = (ResultRow)request.getAttribute(WebKeys.SEARCH_CONTAINER_RESULT_ROW);

    OrganizationMap organizationMap = (OrganizationMap) row.getObject();


%>



    <liferay-ui:icon-menu
            direction="left-side"
            icon="<%= StringPool.BLANK %>"
            markupView="lexicon"
            message="<%= StringPool.BLANK %>"
            showWhenSingleIcon="<%= true %>"
    >


        <%
            for (String key : cmsImporterDisplayContext.getAllConvertProcessesKey()) {
                ConvertProcess convertProcess = cmsImporterDisplayContext.getConvertProcessesKey("sbu",key);
                String configurationMVCRenderCommand = convertProcess.getConfigurationMVCRenderCommand();
        %>

        <c:if test="<%=Validator.isNotNull(configurationMVCRenderCommand)%>">
            <liferay-portlet:renderURL var="configurationURL">
                <portlet:param name="mvcRenderCommandName" value="<%=configurationMVCRenderCommand%>"/>
                <portlet:param name="organizationMapId" value="<%=String.valueOf(organizationMap.getOrganizationMapId())%>"/>
                <portlet:param name="redirect" value="<%= currentURL %>"/>
            </liferay-portlet:renderURL>

            <liferay-ui:icon
                    url="<%=configurationURL%>"
                    message='<%=key+"-configuration"%>'
            />
        </c:if>


        <liferay-ui:icon
                url="javascript:;"
                onClick='<%=renderResponse.getNamespace() + "activateAccount('"+key+"','"
                +organizationMap.getOrganizationMapId()+"');"%>'
                message="<%=key%>"
        />

        <%
            }
        %>


    </liferay-ui:icon-menu>

