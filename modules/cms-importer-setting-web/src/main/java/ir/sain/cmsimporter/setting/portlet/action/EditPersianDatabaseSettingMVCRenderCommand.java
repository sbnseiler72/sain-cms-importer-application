package ir.sain.cmsimporter.setting.portlet.action;


import com.liferay.portal.kernel.portlet.bridges.mvc.MVCRenderCommand;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.setting.context.SettingDisplayContext;
import org.osgi.service.component.annotations.Component;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
                "mvc.command.name=editPersianDatabaseSetting"
        },
        service = MVCRenderCommand.class
)
public class EditPersianDatabaseSettingMVCRenderCommand implements MVCRenderCommand {

    @Override
    public String render(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException {
        SettingDisplayContext settingDisplayContext = new SettingDisplayContext(renderResponse, renderRequest,null,
                "persian-database");
        renderRequest.setAttribute("currentPage", "/setting/persianDatabase.jsp");
        renderRequest.setAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT, settingDisplayContext);
        return "/view.jsp";
    }
}
