package ir.sain.cmsimporter.web.internal.portlet;

import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;

import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

import javax.portlet.Portlet;
import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;
import javax.servlet.http.HttpServletRequest;

import ir.sain.cmsimporter.web.internal.context.CMSImporterDisplayContext;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author jafari
 */
@Component(
        immediate = true,
        property = {
                "com.liferay.portlet.display-category=category.sample",
                "com.liferay.portlet.header-portlet-css=/css/main.css",
                "com.liferay.portlet.preferences-owned-by-group=true",
                "com.liferay.portlet.instanceable=false",
                "javax.portlet.display-name=CMSImporter",
                "javax.portlet.init-param.template-path=/",
                "javax.portlet.init-param.view-template=/view.jsp",
                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "javax.portlet.resource-bundle=content.Language",
                "javax.portlet.security-role-ref=power-user,user"
        },
        service = Portlet.class
)
public class CMSImporterPortlet extends MVCPortlet {


    @Override
    public void render(
            RenderRequest renderRequest, RenderResponse renderResponse)
            throws IOException, PortletException {

        HttpServletRequest httpServletRequest = portal.getHttpServletRequest(
                renderRequest);

        CMSImporterDisplayContext cmsImporterDisplayContext =
                new CMSImporterDisplayContext(
                        _convertProcessUtils,
                        organizationService,
                        sourceOrganizationServiceRegistry,
                        organizationMapLocalService,
                        dlAppLocalService,
                        documentMapLocalService,
                        sbuFinderUtils,
                        httpServletRequest
                );

        renderRequest.setAttribute(
                WebKeys.PORTLET_DISPLAY_CONTEXT, cmsImporterDisplayContext);

        super.render(renderRequest, renderResponse);
    }


    @Override
    public void doView(
            RenderRequest renderRequest, RenderResponse renderResponse)
            throws IOException, PortletException {

        System.out.println("HERE View ");


        List<HashMap> hashMapList = null;
//        try {
////            hashMapList = liferay6FinderUtils.getFinder().findSiteGroups(154);
////            hashMapList = liferay6FinderUtils.getFinder().findOrganizations(154,0);
//
//
//
//        } catch (SQLException throwables) {
//            throwables.printStackTrace();
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }

/* 
        for (int i = 0; i < hashMapList.size(); i++) {
            HashMap hashMap = hashMapList.get(i);
            String friendlyurl = (String) hashMap.get("friendlyurl");

            System.out.println("friendlyurl = " + friendlyurl);
        }
*/


        super.doView(renderRequest, renderResponse);
    }


    @Reference
    protected Portal portal;

    @Reference
    protected SourceOrganizationServiceRegistry
            sourceOrganizationServiceRegistry;
    @Reference
    protected OrganizationMapLocalService
            organizationMapLocalService;
    @Reference
    protected OrganizationService
            organizationService;
    @Reference
    protected DLAppLocalService
            dlAppLocalService;
    @Reference
    protected DocumentMapLocalService
            documentMapLocalService;
    @Reference
    protected ConvertProcessUtils
            _convertProcessUtils;
    @Reference
    SBUFinderUtils sbuFinderUtils;

    @Reference
    Liferay6FinderUtils liferay6FinderUtils;

}