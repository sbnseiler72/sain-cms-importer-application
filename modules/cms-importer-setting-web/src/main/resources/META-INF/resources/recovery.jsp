<%@ include file="init.jsp" %>
<portlet:actionURL name="brokenLink" var="brokenLink" />
<aui:form action="<%=brokenLink%>">
    <aui:input name="groupId" label="group id" type="input" required="true" />
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="Calcute" />
    </aui:button-row>
</aui:form>

--------------------------

<portlet:actionURL name="downloadFiles" var="downloadFiles" />
<aui:form action="<%=downloadFiles%>">
    <aui:input name="journalArticleId" label="journal article id" type="input" required="true" />
    <aui:input name="groupId" label="group id" type="input" required="true" />
    <aui:button-row>
        <aui:button name="submitButton" type="submit" value="Download" />
    </aui:button-row>
</aui:form>