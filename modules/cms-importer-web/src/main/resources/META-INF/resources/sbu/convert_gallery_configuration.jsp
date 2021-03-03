<%@ page import="java.util.List" %>
<%@ page import="ir.sain.cmsimporter.source.SourceOrganization" %>
<%@ page import="com.liferay.portal.kernel.util.HtmlUtil" %>
<%@ page import="com.liferay.portal.kernel.util.Constants" %>
<%@ page import="ir.sain.cmsimporter.model.DocumentMap" %>
<%@ page import="ir.sain.cmsimporter.constants.DocumentMapConstants" %>
<%@ page import="com.liferay.portal.kernel.dao.orm.QueryUtil" %>
<%@ page import="com.liferay.document.library.kernel.model.DLFolder" %>
<%@ page import="ir.sain.cmsimporter.constants.ContentTypeConstants" %>
<%--
  Created by IntelliJ IDEA.
  User: jafari
  Date: 25/11/2019
  Time: 01:30 PM
  To change this template use File | Settings | File Templates.
--%>

<%@ include file="../init.jsp" %>

<%
    CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext) request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);
    OrganizationMap organizationMap = cmsImporterDisplayContext.getOrganizationMap();
    String rootFolderName = organizationMap.getSrcURL().replace('/', '_');
    if (rootFolderName == null || rootFolderName.length() == 0){
        rootFolderName = "ROOT_fa";
    }
    long webRootFolderId = cmsImporterDisplayContext.getWebRootFolderIdByName(organizationMap.getDesGroupId(), rootFolderName);
    List<DocumentMap> documentMaps = cmsImporterDisplayContext.getDocumentMaps(organizationMap.getSrcGroupId(), webRootFolderId,
            DocumentMapConstants.TYPE_FOLDER, QueryUtil.ALL_POS, QueryUtil.ALL_POS);
    %>

<portlet:actionURL name="convertContentType" var="convertContentType"/>
<aui:form action="<%= convertContentType %>" cssClass="container-fluid-1280" method="post" name="fm">
    <aui:input name="redirect" type="hidden" value="<%= redirect %>" />
    <aui:input name="organizationMapId" type="hidden" value="<%= organizationMap.getOrganizationMapId() %>" />
<%

    for (int i = 0; i < documentMaps.size(); i++) {
        DocumentMap documentMap = documentMaps.get(i);
        boolean isImageGallery = false;
//        DLFolder dlFolder = D
%>

<span>folder-name</span> : <span><%=documentMap.getSrcName()%></span>
    <br>
<%
    if (documentMap.getContentType() == ContentTypeConstants.NOT_DEFINED || documentMap.getContentType() == ContentTypeConstants.ZERO){
        %>

    <span class="label default">not-defined</span>
    <br>
        <%
    }

    if (documentMap.getContentType() == ContentTypeConstants.IMAGE_GALLERY){
        isImageGallery = true;
        %>
    <span class="label success">image-gallery</span>
        <%
    }
%>
<aui:fieldset label="<%="folder-id : "+documentMap.getSrcFolderId()%>">
    <aui:input checked="<%= isImageGallery %>" label="change-status-folder"
               name='<%="contentType"+documentMap.getSrcFolderId()%>' type="toggle-switch"/>
</aui:fieldset>

<br>

<%

    }
%>
    <aui:button-row>
        <aui:button type="submit" />

        <aui:button href="<%= redirect %>" type="cancel" />
    </aui:button-row>
</aui:form>


