package ir.sain.cmsimporter.setting.portlet;


import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import org.osgi.service.component.annotations.Component;

import javax.portlet.Portlet;

/**
 * @author Khoshniat Hossein
 */
@Component(
        immediate = true,
        property = {
                "com.liferay.portlet.display-category=category.sample",
                "com.liferay.portlet.header-portlet-css=/css/main.css",
                "com.liferay.portlet.preferences-owned-by-group=true",
                "com.liferay.portlet.instanceable=false",
                "javax.portlet.display-name=CmsImporterRecovery",
                "javax.portlet.init-param.template-path=/",
                "javax.portlet.init-param.view-template=/recovery.jsp",
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY,
                "javax.portlet.resource-bundle=content.Language",
                "javax.portlet.security-role-ref=power-user,user"
        },
        service = Portlet.class
)
public class CmsImporterRecoveryPortlet extends MVCPortlet {
}
