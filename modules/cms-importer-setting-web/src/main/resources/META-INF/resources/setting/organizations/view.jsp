<%@ page import="ir.sain.cmsimporter.setting.context.OrganizationsDisplayContext" %>
<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %>
<%@ page import="com.liferay.portal.kernel.dao.search.SearchContainer" %>
<%@ page import="javax.portlet.PortletURL" %>
<%@ include file="/init.jsp" %>
<%

    OrganizationsDisplayContext organizationsDisplayContext = (OrganizationsDisplayContext) request.getAttribute("organizationsDisplayContext");

    SearchContainer<OrganizationMap> organizationSearchContainer = organizationsDisplayContext.getSearchContainer();

    PortletURL portletURL = organizationsDisplayContext.getPortletURL();

%>

<div id="<portlet:namespace/>OrganizationsContainer">

    <div class="closed container-fluid-1280 sidenav-container sidenav-right">


        <div id="<portlet:namespace/>searchContextBankProfile">

            <aui:form action="<%= portletURL.toString() %>" method="post" name="fm">
                <aui:input name="redirect" type="hidden" value="<%= portletURL.toString() %>"/>
                <aui:input name="organizationMapIds" type="hidden"/>

                <liferay-ui:search-container id="organizations"
                                             searchContainer="<%= organizationSearchContainer %>">

                    <liferay-ui:search-container-row className="ir.sain.cmsimporter.model.OrganizationMap"
                                                     keyProperty="organizationMapId" modelVar="organization">

                        <liferay-ui:search-container-column-text cssClass="important table-cell" name="title"/>

                        <liferay-ui:search-container-column-jsp path="/setting/organizations/action.jsp" align="right"/>

                    </liferay-ui:search-container-row>

                    <liferay-ui:search-iterator
                            displayStyle="list"
                            markupView="lexicon"
                    />

                </liferay-ui:search-container>

            </aui:form>

        </div>

    </div>

</div>