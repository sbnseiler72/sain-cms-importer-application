package ir.sain.cmsimporter.setting.portlet.action;


import com.liferay.portal.kernel.portlet.bridges.mvc.MVCRenderCommand;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.setting.context.SettingDisplayContext;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.PortletException;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
                "mvc.command.name=editMainSetting"
        },
        service = MVCRenderCommand.class
)
public class EditMainSettingMVCRenderCommand implements MVCRenderCommand {

    @Override
    public String render(RenderRequest renderRequest, RenderResponse renderResponse) throws PortletException {
        SettingDisplayContext settingDisplayContext = new SettingDisplayContext(renderResponse, renderRequest, _sourceOrganizationServiceRegistry,
                "main");
        renderRequest.setAttribute("currentPage", "/setting/main.jsp");
        renderRequest.setAttribute(WebKeys.PORTLET_DISPLAY_CONTEXT, settingDisplayContext);

        return "/view.jsp";
    }

    @Reference
    private SourceOrganizationServiceRegistry _sourceOrganizationServiceRegistry;

}
