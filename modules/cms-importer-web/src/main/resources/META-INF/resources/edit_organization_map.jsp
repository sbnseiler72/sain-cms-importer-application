<%@ page import="java.util.List" %>
<%@ page import="ir.sain.cmsimporter.source.SourceOrganization" %>
<%@ page import="com.liferay.portal.kernel.util.HtmlUtil" %>
<%@ page import="com.liferay.portal.kernel.util.Constants" %>
<%@ page import="ir.sain.cmsimporter.service.OrganizationMapLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.model.Organization" %>
<%@ page import="com.liferay.portal.kernel.service.OrganizationLocalServiceUtil" %>
<%--
  Created by IntelliJ IDEA.
  User: jafari
  Date: 25/11/2019
  Time: 01:30 PM
  To change this template use File | Settings | File Templates.
--%>

<%@ include file="/init.jsp" %>

<%
    CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext) request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);
    List<SourceOrganization> sourceOrganizations = cmsImporterDisplayContext.getAllSourceOrganizations();
    List<Organization> organizations = OrganizationLocalServiceUtil.getOrganizations(-1, -1);
%>

<portlet:actionURL name="editOrganizationMap" var="editOrganizationMapActionURL"/>

<aui:form action="<%= editOrganizationMapActionURL %>" cssClass="container-fluid-1280" method="post" name="fm">
    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= Constants.UPDATE %>"/>
    <aui:input name="redirect" type="hidden" value="<%= redirect %>"/>

    <aui:fieldset-group markupView="lexicon">

        <%
            for (SourceOrganization sourceOrganization : sourceOrganizations) {
                OrganizationMap organizationMap = OrganizationMapLocalServiceUtil.getOrganizationMap(themeDisplay.getCompanyId(),
                        sourceOrganization.getOrganizationId());
        %>
        <aui:fieldset label="<%=sourceOrganization.getName()%>">

            <c:if test="<%=organizationMap== null%>">
                <aui:input checked="<%= false %>" label="create-new-organization"
                           name='<%="createNewOrganization"+sourceOrganization.getOrganizationId()%>'
                           type="toggle-switch"/>
            </c:if>


            <span><%=sourceOrganization.getURL()%></span>

            <aui:select disabled="<%=organizationMap!=null%>"
                        name='<%="desOrganization"+sourceOrganization.getOrganizationId()%>' label="destination-site">
                <aui:option value="0"><liferay-ui:message key="new-site"/></aui:option>
                <%
                    for (Organization organization : organizations) {
                %>
                <aui:option
                        selected="<%=organizationMap!=null && organizationMap.getDesOrganizationId() == organization.getOrganizationId()%>"
                        value="<%=organization.getOrganizationId()%>"><liferay-ui:message
                        key="<%=organization.getName()%>"/></aui:option>
                <%
                    }
                %>
            </aui:select>
        </aui:fieldset>


        <%
            }
        %>

    </aui:fieldset-group>

    <aui:button-row>
        <aui:button type="submit"/>

        <aui:button href="<%= redirect %>" type="cancel"/>
    </aui:button-row>

</aui:form>