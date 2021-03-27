package ir.sain.cmsimporter.internal.ostanyazd;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;

import javax.servlet.http.HttpServletRequest;
import java.io.File;

@Component(
        immediate = true,
        property = {
                "cms.importer.source.organization.key=" + OstanYazdSourceOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + MultiMediaJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)

public class MultiMediaJournalArticleConvert extends Liferay6BaseJournalConvert {

    static final String KEY = "ostan-yazd-multi-media";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {

        _log.warn("Call MultiMediaJournalArticleConvert.doConvert");

        if(isRemote()){
            _ddmStructureId = 38605;
            _ddmTemplateId = 38610;
        }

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

        String[] journalArticleIds = getJournalArticleIds(154, organizationMap.getSrcGroupId(), _SRC_STRUCTURE_ID);

        _log.warn("STARTING Convert Journal Articles with size : " + journalArticleIds.length);

        for (int i = 0; i < journalArticleIds.length; i++) {

//            TODO: remove this to final convert

            String journalArticleId = journalArticleIds[i];

            _log.warn("START converting Journal Article Id: " + journalArticleId);

            SourceJournalArticle sourceJournalArticle = getJournalArticle(154,
                    organizationMap.getSrcGroupId(), journalArticleId);

            if (_journalMapLocalService.alreadyConverted(sourceJournalArticle.getExternalReferenceCode())) {
                continue;
            }

            ServiceContext journalServiceContext = getJournalArticleServiceContext(sourceJournalArticle,httpServletRequest);

            String smallImageURL = getSmallImageURL(sourceJournalArticle);
            File smallImageFile = getSmallImageFile(sourceJournalArticle);

            String content = sourceJournalArticle.getContent();

            Element rootElement = XMLLUtil.readRootElement(content);
            Document document = SAXReaderUtil.createDocument();
            Element newRootElement = JournalUtil.getRootElement(document, new String[]{"fa_IR"});

            String lead = XMLLUtil.getFieldValue(rootElement, "lead");
            String video = XMLLUtil.getFieldValue(rootElement, "video");
            String snapshot = XMLLUtil.getFieldValue(rootElement, "snapshot");
            String slideshow = XMLLUtil.getFieldValue(rootElement, "slideshow");
            String contentField = XMLLUtil.getFieldValue(rootElement, "content");

            Element[] imagesElements = XMLLUtil.getElements(rootElement, "images");

            if (Validator.isNotNull(contentField)) {
                contentField = replaceOldLinks(contentField);
            }

            addDynamicElement(newRootElement, "lead", JournalUtil.ELEMENT_TYPE_TEXT, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                    , getInstanceId(), lead);

            addDynamicDocumentElement(newRootElement, "video", JournalUtil.DOCUMENT_TYPE_DOCUMENT, JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY
                    ,JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(), getLiferayFileEntry(video));

            addDynamicDocumentElement(newRootElement, "snapshot", JournalUtil.DOCUMENT_TYPE_DOCUMENT, JournalUtil.ELEMENT_TYPE_IMAGE
                    ,JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(), getLiferayFileEntry(snapshot));

            addDynamicElement(newRootElement, "content", JournalUtil.ELEMENT_TYPE_TEXT_AREA, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                    , getInstanceId(), contentField);

            addMultipleDocumentElements(newRootElement,"images", imagesElements);

            addDynamicElement(newRootElement, "slideshow", JournalUtil.ELEMENT_TYPE_BOOLEAN, JournalUtil.ELEMENT_INDEX_TYPE_NONE
                    , getInstanceId(), slideshow);

            _log.debug("Final Content: " + document.asXML());

//          TODO: uncomment below to final convert

            _journalMapLocalService.addJournalMap(organizationMap.getSrcGroupId(), sourceJournalArticle.getExternalReferenceCode(),
                    getKey(), organizationMap.getDesGroupId(), StringPool.BLANK, ddmStructure.getName(getDefaultLocale()),
                    getFieldMap(getDefaultLocale(), sourceJournalArticle.getTitle()),
                    getFieldMap(getDefaultLocale(), sourceJournalArticle.getDescription()), document.asXML(),
                    _ddmStructureKey, _ddmStructureId, _ddmTemplateKey, sourceJournalArticle.getModifiedDate(), sourceJournalArticle.getModifiedDate(),
                    sourceJournalArticle.getModifiedDate(), layoutPageTemplateEntry, true,
                    (smallImageFile != null && smallImageFile.exists()) || Validator.isNotNull(smallImageURL),
                     smallImageURL, smallImageFile,
                    journalFolderServiceContext, journalServiceContext, assetDisplayPageEntryServiceContext);

            _log.warn("Finished converting of Journal Article with Id: " + journalArticleId);

        }

        _log.warn("Completed - Finished Converting Journal Articles with size: " + journalArticleIds.length);

    }


    @Activate
    protected void activate(BundleContext bundleContext) {
        _log.warn(this.getClass().getName()+" has been Activated successfully");
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String getKey() {
        return KEY;
    }

    //    Todo: move to configuration
    private static final String _SRC_STRUCTURE_ID = "324339";

    //    Todo: move to configuration
    //    local
    private long _ddmStructureId = 116144;
    private long _ddmTemplateId = 116184;

    private String _ddmStructureKey;
    private String _ddmTemplateKey;

    private static final Log _log = LogFactoryUtil.getLog(
            MultiMediaJournalArticleConvert.class);
}
