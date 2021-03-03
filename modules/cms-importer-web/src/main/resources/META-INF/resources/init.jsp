<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %><%@
taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %><%@
taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %><%@
taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ taglib prefix="liferay-frontend" uri="http://liferay.com/tld/frontend" %>

<%@ page import="ir.sain.cmsimporter.web.internal.context.CMSImporterDisplayContext" %>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>
<%@ page import="com.liferay.portal.kernel.language.LanguageUtil" %>
<%@ page import="com.liferay.portal.kernel.util.ParamUtil" %>
<%@ page import="com.liferay.portal.kernel.dao.search.ResultRow" %>
<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %>
<%@ page import="com.liferay.portal.kernel.util.Constants" %>
<%@ page import="com.liferay.petra.string.StringPool" %>

<%@ taglib prefix="clay" uri="http://liferay.com/tld/clay" %>
<%@ taglib prefix="liferay-util" uri="http://liferay.com/tld/util" %>
<%@ page import="ir.sain.cmsimporter.web.internal.context.SettingDisplayContext" %>

<%@ page import="ir.sain.cmsimporter.model.ConvertSetting" %>
<%@ page import="ir.sain.cmsimporter.service.ConvertSettingLocalServiceUtil" %>
<%@ page import="ir.sain.cmsimporter.constants.ConvertSettingConstants" %>
<%@ page import="com.liferay.portal.kernel.util.UnicodeProperties" %>
<%@ taglib prefix="liferay-asset" uri="http://liferay.com/tld/ui" %>



<liferay-frontend:defineObjects />

<liferay-theme:defineObjects />

<portlet:defineObjects />

<%
    String redirect = ParamUtil.getString(request, "redirect");
%>