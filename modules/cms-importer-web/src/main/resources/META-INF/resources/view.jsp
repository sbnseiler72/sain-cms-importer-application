<%@ page import="ir.sain.cmsimporter.model.OrganizationMap" %>
<%@ page import="com.liferay.portal.kernel.dao.search.SearchContainer" %>
<%@ include file="/init.jsp" %>

<%
    CMSImporterDisplayContext cmsImporterDisplayContext = (CMSImporterDisplayContext) request.getAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT);

    SearchContainer<OrganizationMap> commerceWishListSearchContainer = cmsImporterDisplayContext.getSearchContainer();
//    cmsImporterDisplayContext.getAllSourceOrganizations();

%>

<liferay-frontend:management-bar
        includeCheckBox="<%= true %>"
        searchContainerId="commerceWishLists"
>

    <liferay-frontend:management-bar-buttons>
        <liferay-frontend:management-bar-display-buttons
                disabled="<%= true %>"
                displayViews='<%= new String[] {"list"} %>'
                portletURL="<%= cmsImporterDisplayContext.getPortletURL() %>"
                selectedDisplayStyle="list"
        />

        <liferay-portlet:renderURL var="generateAllOrganizationmapsURL">
            <portlet:param name="mvcRenderCommandName" value="editOrganizationMap"/>
            <portlet:param name="redirect" value="<%= currentURL %>"/>
        </liferay-portlet:renderURL>

<%--Todo just test--%>
        <liferay-portlet:actionURL name="editLiferay6JournalMap" var="generateAllLiferay6JournalMap">
          <portlet:param name="redirect" value="<%= currentURL %>"/>
        </liferay-portlet:actionURL>

        <liferay-portlet:actionURL name="editLiferay6DocumentMap" var="generateAllLiferay6DocumentMap">
          <portlet:param name="redirect" value="<%= currentURL %>"/>
        </liferay-portlet:actionURL>


        <liferay-portlet:actionURL name="editLiferay6GlobalOrganizationMap" var="addLiferay6GlobalOrganizaionMap">
          <portlet:param name="redirect" value="<%= currentURL %>"/>
        </liferay-portlet:actionURL>


        <liferay-portlet:actionURL name="editLiferay6CategoryMap" var="generateAllLiferay6CategoryMap">
            <portlet:param name="redirect" value="<%= currentURL %>"/>
        </liferay-portlet:actionURL>

        <liferay-frontend:add-menu
                inline="<%= true %>"
        >
            <liferay-frontend:add-menu-item
                    title='<%= LanguageUtil.get(request, "generate-all-organization-maps") %>'
                    url="<%= generateAllOrganizationmapsURL %>"
            />
        </liferay-frontend:add-menu>

        <%--Todo just test--%>
        <liferay-frontend:management-bar-button href="<%=addLiferay6GlobalOrganizaionMap%>" label="add-liferay6-global-organization-map"/>

        <liferay-frontend:management-bar-button href="<%=generateAllLiferay6CategoryMap%>" label="add-liferay6-categories"/>

        <liferay-frontend:management-bar-button href="<%=generateAllLiferay6DocumentMap%>" label="add-liferay6-documnts"/>

        <liferay-frontend:management-bar-button href="<%=generateAllLiferay6JournalMap%>" label="add-liferay6-journals"/>


    </liferay-frontend:management-bar-buttons>

</liferay-frontend:management-bar>

<div class="container-fluid-1280">

    <liferay-ui:search-container
            id="commerceWishLists"
            searchContainer="<%= commerceWishListSearchContainer %>"
    >
        <liferay-ui:search-container-row
                className="ir.sain.cmsimporter.model.OrganizationMap"
                keyProperty="organizationMapId"
                modelVar="organizationMap"
        >
            <liferay-ui:search-container-column-text
                    cssClass="table-cell-content"
                    name="id"
                    property="organizationMapId"
            />

            <liferay-ui:search-container-column-text
                    cssClass="important table-cell-content"
                    name="name"
                    property="title"
            />

            <liferay-ui:search-container-column-text
                    cssClass="important table-cell-content"
                    name="srcURL"
                    property="srcURL"
            />

            <liferay-ui:search-container-column-jsp
                    cssClass="entry-action-column"
                    path="/organization_map_action.jsp"
            />
        </liferay-ui:search-container-row>

        <liferay-ui:search-iterator
                markupView="lexicon"
        />
    </liferay-ui:search-container>
</div>

<portlet:resourceURL var="convertProcessURL" id="convertProcess">
</portlet:resourceURL>

<script>
    <portlet:namespace/>activateAccount = function (key,organizationMapId) {
        let formData = new FormData();
        formData.append('<portlet:namespace />key', key);
        formData.append('<portlet:namespace />organizationMapId', organizationMapId);
        console.log(formData);
        fetch(
            '<%= convertProcessURL %>',
            {
                body: formData,
                credentials: 'include',
                method: 'POST'
            }
        ).then(
            function (response) {
                return response.ok ? response.json() : Promise.reject();
            }
        ).then(
            function (response) {
                AUI().use(
                    'liferay-notification',
                    () => {
                        new Liferay.Notification(
                            {
                                closeable: true,
                                delay: {
                                    hide: 5000,
                                    show: 0
                                },
                                duration: 500,
                                message: 'Ok Run '+ key,
                                render: true,
                                title: '',
                                type: 'success'
                            }
                        );
                    }
                );
                console.log(response);
            }
        );

    }
</script>