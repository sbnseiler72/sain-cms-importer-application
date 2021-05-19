package ir.sain.cmsimporter.setting.portlet.action;


import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.Constants;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.UnicodeProperties;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
                "mvc.command.name=editMainSetting"
        },
        service = MVCActionCommand.class
)
public class EditMainSettingMVCActionCommand extends BaseMVCActionCommand {

    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {
        String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

        try {
            if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
                updateConvertSetting(actionRequest);
            }
        } catch (Exception e) {
            _log.error(e);
        }
    }

    protected void updateConvertSetting(ActionRequest actionRequest) throws PortalException {

        long cmsTypeSettingId = ParamUtil.getLong(actionRequest, "cmsTypeSettingId");
        String cmsType = ParamUtil.getString(actionRequest, ConvertSettingConstants.CMS_TYPE);
        ServiceContext serviceContext = ServiceContextFactory.getInstance(ConvertSetting.class.getName(), actionRequest);
        UnicodeProperties unicodeProperties = new UnicodeProperties();
        unicodeProperties.put(ConvertSettingConstants.CMS_TYPE, cmsType);
        if (cmsTypeSettingId > 0) {
            _convertSettingLocalService.updateConvertSetting(cmsTypeSettingId, ConvertSettingConstants.CMS_SETTING, unicodeProperties);
        } else {
            _convertSettingLocalService.addConvertSetting(ConvertSettingConstants.CMS_SETTING, unicodeProperties, serviceContext);
        }
    }

    private static final Log _log = LogFactoryUtil.getLog(
            EditMainSettingMVCActionCommand.class);

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;
}
