package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.Map;

@Component(
        immediate = true,
        enabled = false,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + BasicJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)

public class BasicJournalArticleConvert extends Liferay6BaseJournalConvert {

    public static final String KEY = "basic-journal";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {

        Group globalGroup = _groupLocalService.getCompanyGroup(organizationMap.getCompanyId());

        DDMStructure ddmStructure = _ddmStructureLocalService.fetchStructure(
                globalGroup.getGroupId(), PortalUtil.getClassNameId(JournalArticle.class),
                "BASIC-WEB-CONTENT");

        ServiceContext layoutPageTemplateEntryServiceContext = getServiceContext(LayoutPageTemplateEntry.class.getName(),
                httpServletRequest);

        ServiceContext journalFolderServiceContext = getServiceContext(JournalFolder.class.getName(),
                httpServletRequest);

        ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(AssetDisplayPageEntry.class.getName(),
                httpServletRequest);

        LayoutPageTemplateEntry layoutPageTemplateEntry = addOrFetchLayoutPageTemplateEntry(ddmStructure.getStructureId(),
                ddmStructure.getName(getDefaultLocale()),
                organizationMap.getDesGroupId(), layoutPageTemplateEntryServiceContext);

        String[] journalArticleIds = getJournalArticleIds(getSourceOrganizationCompanyId(),
                organizationMap.getSrcGroupId(), _SRC_STRUCTURE_ID);

        _log.warn("STARTING Convert Journal Articles with size : " + journalArticleIds.length);

        for (int i = 0; i < journalArticleIds.length; i++) {

            try {
                String journalArticleId = journalArticleIds[i];

                _log.warn("START converting Journal Article Id: " + journalArticleId);

                SourceJournalArticle sourceJournalArticle = getJournalArticle(getSourceOrganizationCompanyId(),
                        organizationMap.getSrcGroupId(), journalArticleId);

                if (_journalMapLocalService.alreadyConverted(sourceJournalArticle.getExternalReferenceCode())) {
                    continue;
                }

                ServiceContext journalServiceContext = getJournalArticleServiceContext(sourceJournalArticle, httpServletRequest);

                String smallImageURL = getSmallImageURL(sourceJournalArticle);
                File smallImageFile = getSmallImageFile(sourceJournalArticle);

                String content = sourceJournalArticle.getContent();
                String[] availableLocales = XMLLUtil.getAvailableLocals(content);

                Document document = SAXReaderUtil.createDocument();
                Element newRootElement = JournalUtil.getRootElement(document, availableLocales);

                Map<String, String> contentFieldMap = XMLLUtil.getElementValues(content, "static-content", availableLocales);

                addDynamicElement(newRootElement, "content", JournalUtil.ELEMENT_TYPE_TEXT_AREA,
                        JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(), contentFieldMap);

                _log.debug("Final Content: " + document.asXML());

                _journalMapLocalService.addJournalMap(organizationMap.getSrcGroupId(), sourceJournalArticle.getExternalReferenceCode(),
                        getKey(), organizationMap.getDesGroupId(), StringPool.BLANK, ddmStructure.getName(getDefaultLocale()),
                        getFieldMap(sourceJournalArticle.getTitleMap()),
                        getFieldMap(sourceJournalArticle.getDescriptionMap()), document.asXML(),
                        _ddmStructureKey, ddmStructure.getStructureId(), _ddmTemplateKey, sourceJournalArticle.getModifiedDate(),
                        sourceJournalArticle.getModifiedDate(), sourceJournalArticle.getModifiedDate(), layoutPageTemplateEntry, true,
                        (smallImageFile != null && smallImageFile.exists()) || Validator.isNotNull(smallImageURL),
                        smallImageURL, smallImageFile,
                        journalFolderServiceContext, journalServiceContext, assetDisplayPageEntryServiceContext);

                _log.warn("Finished converting of Journal Article with Id: " + journalArticleId);

            } catch (Exception e) {
                _log.error(e);
            }

        }

        _log.warn("Completed - Finished Converting Journal Articles with size: " + journalArticleIds.length);

    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _log.warn(this.getClass().getName() + " has been Activated successfully");

        super.activate(properties);
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getKey() {
        return KEY;
    }

    private static final String _SRC_STRUCTURE_ID = StringPool.BLANK;

    private String _ddmStructureKey = "BASIC-WEB-CONTENT";
    private String _ddmTemplateKey = "BASIC-WEB-CONTENT";

    private static final Log _log = LogFactoryUtil.getLog(
            BasicJournalArticleConvert.class);
}
