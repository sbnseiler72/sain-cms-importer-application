<%@ page import="com.liferay.taglib.search.ResultRow" %>
<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %>
<%@ page import="com.liferay.petra.string.StringPool" %>
<%@ include file="/init.jsp" %>

<%
    ResultRow row = (ResultRow) request
            .getAttribute("SEARCH_CONTAINER_RESULT_ROW");

    OrganizationMap organizationMap = (OrganizationMap) row.getObject();

    System.out.println("organizationMap.getSrcGroupId() = " + organizationMap.getSrcGroupId());
%>

<liferay-ui:icon-menu
        direction="left-side"
        icon="<%=StringPool.BLANK%>"
        markupView="lexicon" message="<%=StringPool.BLANK%>">

    <portlet:actionURL name="rewriteWebPart" var="rewriteWebPart">
        <portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
    </portlet:actionURL>
    <liferay-ui:icon url="${rewriteWebPart}" message="rewrite web part"/>

    <portlet:actionURL name="deleteDocumentsMap" var="deleteDocumentsMap">
        <portlet:param name="organizationMapId"
                       value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
    </portlet:actionURL>
    <liferay-ui:icon url="${deleteDocumentsMap}" message="delete documents map"/>

    <portlet:actionURL name="deleteJournalsMap" var="deleteJournalsMap">
        <portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
        <portlet:param name="type" value="all" />
    </portlet:actionURL>
    <liferay-ui:icon url="${deleteJournalsMap}" message="delete all journal maps"/>

    <portlet:actionURL name="deleteJournalsMap" var="deleteJournalsMap">
        <portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
        <portlet:param name="type" value="news" />
    </portlet:actionURL>
    <liferay-ui:icon url="${deleteJournalsMap}" message="delete news"/>

    <portlet:actionURL name="deleteJournalsMap" var="deleteJournalsMap">
        <portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
        <portlet:param name="type" value="image-gallery" />
    </portlet:actionURL>
    <liferay-ui:icon url="${deleteJournalsMap}" message="delete images gallery"/>

    <portlet:actionURL name="deleteOrganizationMap" var="deleteOrganizationMap">
        <portlet:param name="organizationMapId" value="<%= String.valueOf(organizationMap.getOrganizationMapId()) %>" />
    </portlet:actionURL>
    <liferay-ui:icon url="${deleteOrganizationMap}" message="delete organization"/>

</liferay-ui:icon-menu>
