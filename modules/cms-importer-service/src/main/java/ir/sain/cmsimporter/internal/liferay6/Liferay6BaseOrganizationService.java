package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.util.impl.SourceOrganizationImpl;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component(
        immediate = true,
        configurationPid = "ir.sain.cmsimporter.web.internal.cms.liferay6.configuration.Liferay6Configuration\"",
        property = "cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
        service = SourceOrganizationService.class
)

public class Liferay6BaseOrganizationService implements SourceOrganizationService {

    public static final String KEY = "liferay-6";
    public static final String JOURNAL_KEY = "liferay-6-journal";

    @Override
    public String getKey() {
        return KEY;
    }

    @Override
    public List<SourceOrganization> getAllSrcOrganizations() throws SQLException, ClassNotFoundException {
        List<SourceOrganization> sourceOrganizationList =
                new ArrayList<SourceOrganization>(1);
        Liferay6Finder _liferay6Finder = _liferay6FinderUtils.getFinder();
        long sourceCompanyId = _liferay6Configuration.sourceCompanyId();

        List<HashMap> srcOrganizations = _liferay6Finder.findOrganizations(sourceCompanyId, QueryUtil.ALL_POS);
        String languageId = LanguageUtil.getLanguageId(LocaleUtil.getDefault());

        for (int i = 0; i < srcOrganizations.size(); i++) {
            HashMap hashMap = srcOrganizations.get(i);
            HashMap srcGroup = null;
            String srcFriendlyURL = StringPool.BLANK;
            long srcGroupId = 0;

            long srcOrganizationId = (long) hashMap.get("organizationid");
            String name = (String) hashMap.get("name");

            List<HashMap> srcGroups = _liferay6Finder.findGroup(sourceCompanyId, srcOrganizationId);

            if (srcGroups != null) {
                srcGroup = srcGroups.get(0);
                srcFriendlyURL = (String) srcGroup.get("friendlyurl");
                srcGroupId = (long) srcGroup.get("groupid");
            }

            SourceOrganization sourceOrganization = new SourceOrganizationImpl(String.valueOf(srcOrganizationId), name, StringPool.BLANK, srcFriendlyURL, languageId);
            sourceOrganization.setGroupId(String.valueOf(srcGroupId));
            sourceOrganizationList.add(sourceOrganization);

        }

        return sourceOrganizationList;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _liferay6Configuration =
                ConfigurableUtil.createConfigurable(
                        Liferay6Configuration.class,
                        properties);
    }

    @Reference
    protected Liferay6FinderUtils _liferay6FinderUtils;

    private volatile Liferay6Configuration
            _liferay6Configuration;

}
