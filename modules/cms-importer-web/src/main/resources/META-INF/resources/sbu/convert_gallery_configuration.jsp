<%--
/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */
--%>

<%@ include file="/init.jsp" %>

<%
CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext)request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);

OrganizationMap organizationMap = cmsImporterDisplayContext.getOrganizationMap();

String srcURL = organizationMap.getSrcURL();

String rootFolderName = srcURL.replace('/', '_');

if ((rootFolderName == null) || (rootFolderName.length() == 0)) {
	rootFolderName = "ROOT_fa";
}

long webRootFolderId = cmsImporterDisplayContext.getWebRootFolderIdByName(organizationMap.getDesGroupId(), rootFolderName);

List<DocumentMap> documentMaps = cmsImporterDisplayContext.getDocumentMaps(organizationMap.getSrcGroupId(), webRootFolderId, DocumentMapConstants.TYPE_FOLDER, QueryUtil.ALL_POS, QueryUtil.ALL_POS);
%>

<portlet:actionURL name="convertContentType" var="convertContentType" />

<aui:form action="<%= convertContentType %>" cssClass="container-fluid-1280" method="post" name="fm">
	<aui:input name="redirect" type="hidden" value="<%= redirect %>" />
	<aui:input name="organizationMapId" type="hidden" value="<%= organizationMap.getOrganizationMapId() %>" />

<%
for (int i = 0; i < documentMaps.size(); i++) {
	DocumentMap documentMap = documentMaps.get(i);
	boolean isImageGallery = false;
%>

<span>folder-name</span> : <span><%= documentMap.getSrcName() %></span>
	<br />

<%
if ((documentMap.getContentType() == ContentTypeConstants.NOT_DEFINED) || (documentMap.getContentType() == ContentTypeConstants.ZERO)) {
%>

	<span class="default label">not-defined</span>

	<br />

		<%
		}

		if (documentMap.getContentType() == ContentTypeConstants.IMAGE_GALLERY) {
			isImageGallery = true;
		%>

	<span class="label success">image-gallery</span>

		<%
		}
		%>

<aui:fieldset label='<%= "folder-id : "+documentMap.getSrcFolderId() %>'>
	<aui:input
		checked="<%= isImageGallery %>"
		label="change-status-folder"
		name='<%= "contentType"+documentMap.getSrcFolderId() %>'
		type="toggle-switch"
	/>
</aui:fieldset>

</br>

<%
}
%>

	<aui:button-row>
		<aui:button type="submit" />

		<aui:button href="<%= redirect %>" type="cancel" />
	</aui:button-row>
</aui:form>