package ir.sain.cmsimporter.internal.razi;

import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

import java.util.Map;

@Component(
        immediate = true,
        configurationPid = "ir.sain.cmsimporter.web.internal.cms.liferay6.configuration.Liferay6Configuration",
        property = "cms.importer.source.organization.key=" + RaziUniversityOrganizationService.KEY,
        service = SourceOrganizationService.class
)

public class RaziUniversityOrganizationService extends Liferay6BaseOrganizationService {

    public static final String KEY = "razi-university";
    public static final String JOURNAL_KEY = "razi-university-journal";

    @Override
    public String getKey() {
        return KEY;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        super.activate(properties);
    }

}
