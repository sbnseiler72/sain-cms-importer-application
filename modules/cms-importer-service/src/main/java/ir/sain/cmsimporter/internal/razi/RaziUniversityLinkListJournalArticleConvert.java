package ir.sain.cmsimporter.internal.razi;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.internal.razi.configuration.RaziUniversityNewsJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.Map;

@Component(
        immediate = true,
//        enabled = false,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.razi.configuration.RaziUniversityNewsJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + RaziUniversityOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + RaziUniversityLinkListJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)

public class RaziUniversityLinkListJournalArticleConvert extends Liferay6BaseJournalConvert {

    static final String KEY = "razi-university-news";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {

        _log.warn("Call RaziUniversityLinkListJournalArticleConvert.doConvert");

        _ddmStructureId = _raziUniversityNewsJournalArticleConvertConfiguration.structureId();
        _ddmTemplateId = _raziUniversityNewsJournalArticleConvertConfiguration.templateId();

        DDMStructure ddmStructure = _ddmStructureLocalService.getDDMStructure(_ddmStructureId);
        DDMTemplate ddmTemplate = _ddmTemplateLocalService.getDDMTemplate(_ddmTemplateId);

        _ddmStructureKey = ddmStructure.getStructureKey();
        _ddmTemplateKey = ddmTemplate.getTemplateKey();

//        Service contexts
        ServiceContext layoutPageTemplateEntryServiceContext = getServiceContext(LayoutPageTemplateEntry.class.getName(),
                httpServletRequest);

        ServiceContext journalFolderServiceContext = getServiceContext(JournalFolder.class.getName(),
                httpServletRequest);

        ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(AssetDisplayPageEntry.class.getName(),
                httpServletRequest);

        LayoutPageTemplateEntry layoutPageTemplateEntry = addOrFetchLayoutPageTemplateEntry(_ddmStructureId, ddmStructure.getName(getDefaultLocale()),
                organizationMap.getDesGroupId(), layoutPageTemplateEntryServiceContext);

        FileEntry defaultFileEntry = getDefaultFileEntry(organizationMap);

        String[] journalArticleIds = getJournalArticleIds(getSourceOrganizationCompanyId(), organizationMap.getSrcGroupId(), _SRC_STRUCTURE_ID);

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

                Element rootElement = XMLLUtil.readRootElement(content);
                Document document = SAXReaderUtil.createDocument();
                Element newRootElement = JournalUtil.getRootElement(document, availableLocales);



                Element[] links = XMLLUtil.getElements(rootElement, "link-name");

                for (int j = 0; j < links.length; j++) {
                    Element linkElement = links[j];
                    Map<String, String> linkName = XMLLUtil.getFieldDynamicContentMap(linkElement);
                    Map<String, String> linkURL = XMLLUtil.getFieldValuesMap(linkElement, "link-url");

                    _log.warn("linkURL = " + linkURL);
                    _log.warn("linkName = " + linkName);
//                    if (Validator.isNotNull(innerVideoElementContent)) {
//
                        Element newInnerVideoElement = addDynamicElement(newRootElement, "link_name", JournalUtil.ELEMENT_TYPE_TEXT, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                                , getInstanceId()
                                , linkName);

                        addDynamicElement(newInnerVideoElement, "link-url", JournalUtil.ELEMENT_TYPE_TEXT, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                                , getInstanceId(), linkURL);
//
//                    }
                }
//                Element[] audioElements = XMLLUtil.getElements(rootElement, "audio");
//                Element[] videoElements = XMLLUtil.getElements(rootElement, "video");
//                Element[] imageSnapshotElements = XMLLUtil.getElements(rootElement, "image_snapshot");

                _log.warn("links Elements " + links.length);
//                _log.warn("audio Elements " + audioElements.length);
//                _log.warn("video Elements " + videoElements.length);
//                _log.warn("imageSnapshot Elements " + imageSnapshotElements.length);

//                if (contentField != null) {
//                    contentField = replaceOldLinks(contentField);
//                }

//                addDynamicElement(newRootElement, "lead", JournalUtil.ELEMENT_TYPE_TEXT, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
//                        , getInstanceId(), lead);
//
//                addDynamicElement(newRootElement, "content", JournalUtil.ELEMENT_TYPE_TEXT_AREA, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
//                        , getInstanceId(), contentField);
//
//                addMultipleImageElements(newRootElement, "other_images", imagesElements, defaultFileEntry);
//
//                addMultipleDocumentElements(newRootElement, "audio", audioElements, defaultFileEntry);
//
//                addMultipleDocumentElements(newRootElement, "video", videoElements, defaultFileEntry);
//
//                addMultipleDocumentElements(newRootElement, "image_snapshot", imageSnapshotElements, defaultFileEntry);
//
                _log.warn("Final Content: " + document.asXML());
//
//                _journalMapLocalService.addJournalMap(organizationMap.getSrcGroupId(), sourceJournalArticle.getExternalReferenceCode(),
//                        getKey(), organizationMap.getDesGroupId(), StringPool.BLANK, ddmStructure.getName(getDefaultLocale()),
//                        getFieldMap(sourceJournalArticle.getTitleMap()),
//                        getFieldMap(sourceJournalArticle.getDescriptionMap()), document.asXML(),
//                        _ddmStructureKey, _ddmStructureId, _ddmTemplateKey, sourceJournalArticle.getModifiedDate(), sourceJournalArticle.getModifiedDate(),
//                        sourceJournalArticle.getModifiedDate(), layoutPageTemplateEntry, true,
//                        (smallImageFile != null && smallImageFile.exists()) || Validator.isNotNull(smallImageURL),
//                        smallImageURL, smallImageFile,
//                        journalFolderServiceContext, journalServiceContext, assetDisplayPageEntryServiceContext);

                _log.warn("Finished converting of Journal Article with Id: " + journalArticleId);

            }catch (Exception e){
                _log.error(e);
            }

        }

        _log.warn("Completed - Finished Converting Journal Articles with size: " + journalArticleIds.length);

    }


    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _log.warn(this.getClass().getName() + " has been Activated successfully");
        _raziUniversityNewsJournalArticleConvertConfiguration =
                ConfigurableUtil.createConfigurable(
                        RaziUniversityNewsJournalArticleConvertConfiguration.class,
                        properties);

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

    private static final String _SRC_STRUCTURE_ID = "11102";

    private long _ddmStructureId;
    private long _ddmTemplateId;

    private String _ddmStructureKey;
    private String _ddmTemplateKey;

    protected volatile RaziUniversityNewsJournalArticleConvertConfiguration
            _raziUniversityNewsJournalArticleConvertConfiguration;

    private static final Log _log = LogFactoryUtil.getLog(
            RaziUniversityLinkListJournalArticleConvert.class);
}
