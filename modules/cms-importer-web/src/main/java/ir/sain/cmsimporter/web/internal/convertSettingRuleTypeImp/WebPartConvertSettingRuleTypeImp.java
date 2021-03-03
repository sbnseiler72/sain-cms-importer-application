package ir.sain.cmsimporter.web.internal.convertSettingRuleTypeImp;


import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.ResourceBundleUtil;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.rule.type.ConvertSettingRuleType;
import org.osgi.service.component.annotations.Component;

import java.util.Locale;
import java.util.ResourceBundle;

@Component(
        service = ConvertSettingRuleType.class
)
public class WebPartConvertSettingRuleTypeImp implements ConvertSettingRuleType {

    @Override
    public String getKey() {
        return "";
    }

    @Override
    public String getLabel(Locale locale) {
        ResourceBundle resourceBundle = ResourceBundleUtil.getBundle(
                "content.Language", locale, getClass());

        return LanguageUtil.get(resourceBundle, "web-part");
    }
}
