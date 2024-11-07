package ir.sain.cmsimporter.web.internal.portlet.action.liferay6;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.Portal;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.internal.liferay6.AutomatedConverter;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import java.util.List;

/**
 * @author S.Abolfazl Eftekhari
 */
@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
                "mvc.command.name=editLiferay6AutomatedConverter"
        },
        service = MVCActionCommand.class
)
public class EditLiferay6AutomatedConverterMVCActionCommand extends BaseMVCActionCommand {
    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {

        try {
            List<OrganizationMap> organizationMaps =
                    _organizationMapLocalService.getOrganizationMaps(-1, -1);

            String cmsType = _convertSettingLocalService.getSetting(
                    ConvertSettingConstants.CMS_SETTING,
                    ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

            ConvertProcess convertProcess =
                    _convertProcessUtils.getConvertProcess(
                            cmsType, AutomatedConverter.KEY);

            convertProcess.convert(
                    organizationMaps.get(0),
                    _portal.getHttpServletRequest(actionRequest));

        } catch (Exception exception) {
            _log.error(exception);

            throw new Exception(exception);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(
            EditLiferay6AutomatedConverterMVCActionCommand.class);

    @Reference
    private ConvertProcessUtils _convertProcessUtils;

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;

    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;

    @Reference
    private Portal _portal;
}
