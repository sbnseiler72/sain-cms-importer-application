package ir.sain.cmsimporter.setting.list;

import com.liferay.application.list.BasePanelApp;
import com.liferay.application.list.PanelApp;
import com.liferay.application.list.constants.PanelCategoryKeys;
import com.liferay.portal.kernel.model.Portlet;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
        immediate = true,
        property = {
                "panel.app.order:Integer=300",
                "panel.category.key=" + PanelCategoryKeys.CONTROL_PANEL_CONFIGURATION
        },
        service = PanelApp.class
)
public class CmsImporterRecoveryPortletPanelApp extends BasePanelApp {
    @Override
    public String getPortletId() {
        return CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY;
    }

    @Override
    @Reference(
            target = "(javax.portlet.name=" + CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY + ")",
            unbind = "-"
    )
    public void setPortlet(Portlet portlet) {
        super.setPortlet(portlet);
    }
}
