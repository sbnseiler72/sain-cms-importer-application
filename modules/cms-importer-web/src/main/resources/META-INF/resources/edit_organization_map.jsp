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
    List<OrganizationMap> allOrganizationMap = OrganizationMapLocalServiceUtil.getOrganizationMaps(-1, -1);
    List<Organization> organizations = OrganizationLocalServiceUtil.getOrganizations(-1, -1);
%>

<portlet:actionURL name="editOrganizationMap" var="editOrganizationMapActionURL"/>

<aui:form action="<%= editOrganizationMapActionURL %>" cssClass="container-fluid-1280" method="post" name="fm">
    <aui:input name="<%= Constants.CMD %>" type="hidden" value="<%= Constants.UPDATE %>" />
    <aui:input name="redirect" type="hidden" value="<%= redirect %>" />

    <aui:fieldset-group markupView="lexicon">

    <%
        for (SourceOrganization sourceOrganization : sourceOrganizations) {
    %>
        <aui:fieldset label="<%=sourceOrganization.getName()%>">
            <aui:input checked="<%= false %>" label="create-new-organization"
                       name='<%="createNewOrganization"+sourceOrganization.getOrganizationId()%>' type="toggle-switch"/>
        </aui:fieldset>
        <aui:row>

            <span><%=sourceOrganization.getURL()%></span>

        <aui:col width="50">
        <aui:select name='<%="desOrganization"+sourceOrganization.getOrganizationId()%>' label="destination-site">
            <aui:option value="0"><liferay-ui:message key="new-site"/></aui:option>
            <%
                for (Organization organization : organizations) {

            %>
            <aui:option value="<%=organization.getOrganizationId()%>"><liferay-ui:message key="<%=organization.getName()%>"/></aui:option>
            <%
                }
            %>
        </aui:select>

        </aui:col>
        </aui:row>

        <hr/>
    <%
        }
    %>

    </aui:fieldset-group>

    <aui:button-row>
        <aui:button type="submit" />

        <aui:button href="<%= redirect %>" type="cancel" />
    </aui:button-row>
<%--    <div class="form-group-autofit">--%>
<%--        <aui:select label="source-organization" name="sourceOrganiozation" wrapperCssClass=" form-group-item">--%>
<%--            <aui:option label="select-source-organization" value="0"/>--%>

<%--            <%--%>
<%--                for (SourceOrganization sourceOrganization1 : sourceOrganizations) {--%>
<%--            %>--%>

<%--            <aui:option label="<%= sourceOrganization1.getName() %>"--%>
<%--                        value="<%= sourceOrganization1.getOrganizationId() %>"/>--%>

<%--            <%--%>
<%--                }--%>
<%--            %>--%>

<%--        </aui:select>--%>
<%--    </div>--%>

</aui:form>