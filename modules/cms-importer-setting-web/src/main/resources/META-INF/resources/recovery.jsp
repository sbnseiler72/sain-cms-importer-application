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

<portlet:actionURL name="brokenLink" var="brokenLink" />

<aui:form action="<%= brokenLink %>">
	<aui:input label="group id" name="groupId" required="true" type="input" />

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value="Calcute" />
	</aui:button-row>
</aui:form>

--------------------------

<portlet:actionURL name="downloadFiles" var="downloadFiles" />

<aui:form action="<%= downloadFiles %>">
	<aui:input label="article id journal" name="journalArticleId" required="true" type="input" />
	<aui:input label="group id" name="groupId" required="true" type="input" />

	<aui:button-row>
		<aui:button name="submitButton" type="submit" value="Download" />
	</aui:button-row>
</aui:form>