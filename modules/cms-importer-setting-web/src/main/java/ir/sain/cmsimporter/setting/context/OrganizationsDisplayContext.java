package ir.sain.cmsimporter.setting.context;

import com.liferay.portal.kernel.dao.search.SearchContainer;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.search.Document;
import com.liferay.portal.kernel.search.Field;
import com.liferay.portal.kernel.search.Hits;
import com.liferay.portal.kernel.search.Sort;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.*;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;

import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import java.util.ArrayList;
import java.util.List;

public class OrganizationsDisplayContext {

    public OrganizationsDisplayContext(RenderResponse renderResponse, RenderRequest renderRequest, OrganizationMapLocalService organizationMapLocalService){
        _renderResponse = renderResponse;
        _renderRequest = renderRequest;
        _organizationMapLocalService = organizationMapLocalService;
    }

    public PortletURL getPortletURL(){

        PortletURL portletURL = _renderResponse.createRenderURL();

        portletURL.setParameter("mvcRenderCommandName", "editOrganizations");

        return portletURL;
    }

    public SearchContainer<OrganizationMap> getSearchContainer() throws PortalException {

        ThemeDisplay themeDisplay = (ThemeDisplay)_renderRequest.getAttribute(
                WebKeys.THEME_DISPLAY);

        if (_searchContainer != null) {
            return _searchContainer;
        }

        _searchContainer = new SearchContainer<>(_renderRequest, getPortletURL(), null, null);

        long groupId = themeDisplay.getScopeGroupId();
        int total = 0;
        List<OrganizationMap> results = null;

        _searchContainer.setEmptyResultsMessage("no-items-were-found");
        _searchContainer.setOrderByCol(null);
        _searchContainer.setOrderByComparator(null);
        _searchContainer.setOrderByType(null);

        total = _organizationMapLocalService.getOrganizationMapsCount();
        results = _organizationMapLocalService.getOrganizationMaps(-1, -1);

        _searchContainer.setDeltaConfigurable(true);
        _searchContainer.setTotal(total);
        _searchContainer.setResults(results);

        return _searchContainer;
    }

    private final RenderResponse _renderResponse;
    private final RenderRequest _renderRequest;

    private SearchContainer<OrganizationMap> _searchContainer;
    private final OrganizationMapLocalService _organizationMapLocalService;

}
