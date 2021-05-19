package ir.sain.cmsimporter.setting.context;

import com.liferay.frontend.taglib.clay.servlet.taglib.util.NavigationItem;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.ResourceBundleUtil;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;

import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class SettingDisplayContext {

    public SettingDisplayContext(RenderResponse renderResponse, RenderRequest renderRequest,
             SourceOrganizationServiceRegistry sourceOrganizationServiceRegistry, String currentNav){
        _renderResponse = renderResponse;
        _renderRequest = renderRequest;
        _currentNav = currentNav;
        _sourceOrganizationServiceRegistry = sourceOrganizationServiceRegistry;
    }

    public List<NavigationItem> getNavigationItems() throws PortalException {
        if (_navigationItems != null){
            return _navigationItems;
        }
        _navigationItems = new ArrayList<>();

        boolean persianDatabaseActive = false;
        boolean englishDatabaseActive = false;
        boolean webPartActive = false;
        boolean newsActive = false;
        boolean mainActive = false;
        boolean imageGalleryActive = false;
        boolean documentActive = false;
        boolean currentDatabaseActive = false;
        boolean organizations = false;

        switch (_currentNav){
            case "main":
                mainActive = true;
                break;
            case "news":
                newsActive = true;
                break;
            case "web-part" :
                webPartActive = true;
                break;
            case "persian-database" :
                persianDatabaseActive = true;
                break;
            case "image-gallery" :
                imageGalleryActive = true;
                break;
            case "document" :
                documentActive = true;
                break;
            case "english-database" :
                englishDatabaseActive = true;
                break;
            case "organizations" :
                organizations = true;
                break;
            default:
                currentDatabaseActive = true;
        }

        PortletURL portletURL2 = _renderResponse.createRenderURL();
        portletURL2.setParameter("mvcRenderCommandName", "editNewsSetting");
        NavigationItem navigationItemNews = _buildNavigationItem(newsActive, portletURL2.toString(), "news");
        _navigationItems.add(navigationItemNews);

        PortletURL portletURL1 = _renderResponse.createRenderURL();
        portletURL1.setParameter("mvcRenderCommandName", "editWebPartSetting");
        NavigationItem navigationItemBankWebPart = _buildNavigationItem(webPartActive, portletURL1.toString(), "web-part");
        _navigationItems.add(navigationItemBankWebPart);

        PortletURL portletURL = _renderResponse.createRenderURL();
        portletURL.setParameter("mvcRenderCommandName", "editPersianDatabaseSetting");
        NavigationItem navigationItemPersianDatabase = _buildNavigationItem(persianDatabaseActive, portletURL.toString(), "persian-database");
        _navigationItems.add(navigationItemPersianDatabase);

        PortletURL portletURL3 = _renderResponse.createRenderURL();
        portletURL3.setParameter("mvcRenderCommandName", "editEnglishDatabaseSetting");
        NavigationItem navigationItemEnglishDatabase = _buildNavigationItem(englishDatabaseActive, portletURL3.toString(), "english-database");
        _navigationItems.add(navigationItemEnglishDatabase);

        PortletURL portletURL4 = _renderResponse.createRenderURL();
        portletURL4.setParameter("mvcRenderCommandName", "editImageGallerySetting");
        NavigationItem navigationItemImageGallery = _buildNavigationItem(imageGalleryActive, portletURL4.toString(), "image-gallery");
        _navigationItems.add(navigationItemImageGallery);

        PortletURL portletURL5 = _renderResponse.createRenderURL();
        portletURL5.setParameter("mvcRenderCommandName", "editDocumentSetting");
        NavigationItem navigationItemDocument = _buildNavigationItem(documentActive, portletURL5.toString(), "document");
        _navigationItems.add(navigationItemDocument);

        PortletURL portletURL6 = _renderResponse.createRenderURL();
        portletURL6.setParameter("mvcRenderCommandName", "editCurrentDatabaseSetting");
        NavigationItem navigationItemCurrentDatabase = _buildNavigationItem(currentDatabaseActive, portletURL6.toString(), "current-database");
        _navigationItems.add(navigationItemCurrentDatabase);

        PortletURL portletURL7 = _renderResponse.createRenderURL();
        portletURL7.setParameter("mvcRenderCommandName", "editOrganizations");
        NavigationItem navigationItemOrganizations = _buildNavigationItem(organizations, portletURL7.toString(), "organizations");
        _navigationItems.add(navigationItemOrganizations);

        PortletURL portletURL8 = _renderResponse.createRenderURL();
        portletURL8.setParameter("mvcRenderCommandName", "editMainSetting");
        NavigationItem navigationItemMain = _buildNavigationItem(mainActive, portletURL8.toString(), "main");
        _navigationItems.add(navigationItemMain);


        return _navigationItems;
    }

    public String[] getAllCMSTypes() {


        Map<String, SourceOrganizationService> sourceOrganizationMap =
                _sourceOrganizationServiceRegistry.getSourceOrganizationServices();
        if(sourceOrganizationMap!=null || !sourceOrganizationMap.isEmpty()){
            return ArrayUtil.toStringArray(sourceOrganizationMap.keySet());
        }else {
            return null;
        }



    }

    private NavigationItem _buildNavigationItem(boolean active, String href, String label){
        NavigationItem navigationItem = new NavigationItem();
        navigationItem.setActive(active);
        navigationItem.setLabel(translate(label));
        navigationItem.setHref(href);
        return navigationItem;
    }

    private String translate(String from){
        ThemeDisplay themeDisplay = (ThemeDisplay)_renderRequest.getAttribute(
                WebKeys.THEME_DISPLAY);

        ResourceBundle resourceBundle = ResourceBundleUtil.getBundle(
                "content.Language", themeDisplay.getLocale(), getClass());

        String result = LanguageUtil.get(resourceBundle, from);
        return result;
    }

    private final RenderResponse _renderResponse;
    private final RenderRequest _renderRequest;
    private final String _currentNav;
    private List<NavigationItem> _navigationItems;
    private final SourceOrganizationServiceRegistry _sourceOrganizationServiceRegistry;

}
