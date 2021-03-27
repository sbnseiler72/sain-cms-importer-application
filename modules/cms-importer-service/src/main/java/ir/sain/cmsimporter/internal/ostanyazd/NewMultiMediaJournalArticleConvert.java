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
                "cms.importer.convert.resource.key=" + NewMultiMediaJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)

public class NewMultiMediaJournalArticleConvert extends Liferay6BaseJournalConvert {

    static final String KEY = "ostan-yazd-new-multi-media-journal";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {

        _log.warn("Call NewMultiMediaJournalArticleConvert.doConvert");

        if(isRemote()){
            _ddmStructureId = 38553;
            _ddmTemplateId = 38558;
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
            String author = XMLLUtil.getFieldValue(rootElement, "author");
            String contentField = XMLLUtil.getFieldValue(rootElement, "content");
            Element[] innerVideoElements = XMLLUtil.getElements(rootElement, "inner-video");
            Element[] simpleImagesElements = XMLLUtil.getElements(rootElement, "simple-images");
            Element[] imagesElements = XMLLUtil.getElements(rootElement, "images");

            if (Validator.isNotNull(contentField)) {
                contentField = replaceOldLinks(contentField);
            }

            addDynamicElement(newRootElement, "lead", JournalUtil.ELEMENT_TYPE_TEXT, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                    , getInstanceId(), lead);

            addDynamicElement(newRootElement, "author", JournalUtil.ELEMENT_TYPE_TEXT, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                    , getInstanceId(), author);

            addDynamicElement(newRootElement, "content", JournalUtil.ELEMENT_TYPE_TEXT_AREA, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                    , getInstanceId(), contentField);

            addMultipleDocumentElements(newRootElement , "simple_images",simpleImagesElements);

            addMultipleDocumentElements(newRootElement,"images", imagesElements);

            for (int j = 0; j < innerVideoElements.length; j++) {
                Element innerVideoElement = innerVideoElements[j];
                String innerVideoElementContent = XMLLUtil.getContent(innerVideoElement);
                String innerVideoContent = XMLLUtil.getFieldValue(innerVideoElement, "inner-content");
                if (Validator.isNotNull(innerVideoElementContent)) {

                    Element newInnerVideoElement = addDynamicDocumentElement(newRootElement, "inner_video", JournalUtil.DOCUMENT_TYPE_DOCUMENT,
                            JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY, JournalUtil.ELEMENT_INDEX_TYPE_NONE
                            , getInstanceId(), getLiferayFileEntry(innerVideoElementContent));

                    addDynamicElement(newInnerVideoElement, "inner_content", JournalUtil.ELEMENT_TYPE_TEXT_AREA, JournalUtil.ELEMENT_INDEX_TYPE_TEXT
                            , getInstanceId(), innerVideoContent);

                }
            }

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
    private static final String _SRC_STRUCTURE_ID = "4700856";

    //    Todo: move to configuration
    //    local
    private long _ddmStructureId = 40202;
    private long _ddmTemplateId = 40207;

    private String _ddmStructureKey;
    private String _ddmTemplateKey;

    private static final Log _log = LogFactoryUtil.getLog(
            NewMultiMediaJournalArticleConvert.class);
}
