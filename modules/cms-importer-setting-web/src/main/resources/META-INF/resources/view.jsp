<%@ include file="init.jsp" %>

<%
	String currentPage = "/setting/currentDatabase.jsp";
	if (renderRequest.getAttribute("currentPage") != null)
		currentPage = String.valueOf(renderRequest.getAttribute("currentPage"));


	SettingDisplayContext settingDisplayContext = (SettingDisplayContext) request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);

%>

<clay:navigation-bar inverted="<%= true %>"  navigationItems="<%= settingDisplayContext.getNavigationItems() %>"/>

<liferay-util:include page="<%=currentPage%>" servletContext="<%= application %>"/>