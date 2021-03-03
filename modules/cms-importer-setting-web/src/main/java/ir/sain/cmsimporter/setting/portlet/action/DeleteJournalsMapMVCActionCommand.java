package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.ParamUtil;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;


@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
                "mvc.command.name=deleteJournalsMap"
        },
        service = MVCActionCommand.class
)
public class DeleteJournalsMapMVCActionCommand extends BaseMVCActionCommand {
    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {

        long organizationMapId = ParamUtil.getLong(actionRequest, "organizationMapId");
        String type = ParamUtil.getString(actionRequest, "type");

        _journalMapLocalService.deleteJournalMaps(organizationMapId, type);

    }

    @Reference(unbind = "-")
    protected void setJournalMapLocalService(
            JournalMapLocalService journalMapLocalService) {

        _journalMapLocalService = journalMapLocalService;
    }
    private JournalMapLocalService _journalMapLocalService;
}
