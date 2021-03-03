<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %><%@
taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %><%@
taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %><%@
taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<%@ taglib prefix="clay" uri="http://liferay.com/tld/clay" %>
<%@ page import="ir.sain.cmsimporter.setting.context.SettingDisplayContext" %>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>
<%@ taglib prefix="liferay-util" uri="http://liferay.com/tld/util" %>
<%@ page import="ir.sain.cmsimporter.model.ConvertSetting" %>
<%@ page import="ir.sain.cmsimporter.service.ConvertSettingLocalServiceUtil" %>
<%@ page import="ir.sain.cmsimporter.constants.ConvertSettingConstants" %>
<%@ page import="com.liferay.portal.kernel.util.UnicodeProperties" %>
<%@ page import="com.liferay.portal.kernel.util.Constants" %>
<%@ page import="com.liferay.portal.kernel.language.LanguageUtil" %>

<liferay-theme:defineObjects />

<portlet:defineObjects />