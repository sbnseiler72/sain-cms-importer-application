package ir.sain.cmsimporter.web.internal.cms.sbu.context;

import com.liferay.portal.kernel.portlet.PortalPreferences;
import com.liferay.portal.kernel.portlet.PortletPreferencesFactoryUtil;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.web.internal.context.util.CMSImporterRequestHelper;

import javax.servlet.http.HttpServletRequest;

public class SBUDisplayContext {
    public SBUDisplayContext(
            OrganizationMap organizationMap,
            HttpServletRequest httpServletRequest,
            SBUFinderUtils sbuFinderUtils
    ) {
        _organizationMap = organizationMap;
        _sbuFinderUtils = sbuFinderUtils;

        _sbuFinder = _sbuFinderUtils.getFinder();

        _cmsImporterRequestHelper = new CMSImporterRequestHelper(
                httpServletRequest);
        _portalPreferences = PortletPreferencesFactoryUtil.getPortalPreferences(
                httpServletRequest);

    }

    private final OrganizationMap _organizationMap;
    private final SBUFinder _sbuFinder;
    private final SBUFinderUtils _sbuFinderUtils;
    private final PortalPreferences _portalPreferences;
    private final CMSImporterRequestHelper _cmsImporterRequestHelper;
}
