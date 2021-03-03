package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;


@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
                "mvc.command.name=deleteDocumentsMap"
        },
        service = MVCActionCommand.class
)
public class DeleteDocumentsMapMVCActionCommand extends BaseMVCActionCommand {
    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {

        long organizationMapId = ParamUtil.getLong(actionRequest, "organizationMapId");
        _documentMapLocalService.deleteDocumentMaps(organizationMapId);

    }

    @Reference(unbind = "-")
    protected void setDocumentMapLocalService(
            DocumentMapLocalService documentMapLocalService) {

        _documentMapLocalService = documentMapLocalService;
    }
    private DocumentMapLocalService _documentMapLocalService;
}
