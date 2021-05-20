package ir.sain.cmsimporter.internal.razi;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6DocumentConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@Component(
        immediate = true,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + RaziUniversityOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + Liferay6DocumentConvert.KEY
        },
        service = ConvertProcess.class
)

public class RaziUniversityDocumentConvert extends Liferay6DocumentConvert {


    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
        super.doConvert(organizationMap,httpServletRequest);
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        super.activate(properties);
    }

    private static final Log _log = LogFactoryUtil.getLog(
            RaziUniversityDocumentConvert.class);
}
