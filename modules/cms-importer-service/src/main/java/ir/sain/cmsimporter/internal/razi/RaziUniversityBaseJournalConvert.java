package ir.sain.cmsimporter.internal.razi;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import org.osgi.service.component.annotations.Component;

import javax.servlet.http.HttpServletRequest;

@Component(
        immediate = true,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + RaziUniversityOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + RaziUniversityBaseJournalConvert.KEY
        },
        service = ConvertProcess.class
)

public class RaziUniversityBaseJournalConvert extends Liferay6BaseJournalConvert {

    static final String KEY = "razi-university-journal";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
        System.out.println("RaziUniversityBaseJournalConvert.doConvert");
        super.doConvert(organizationMap, httpServletRequest);
    }

    @Override
    protected String getJournalKey() {
        return RaziUniversityOrganizationService.JOURNAL_KEY;
    }
}
