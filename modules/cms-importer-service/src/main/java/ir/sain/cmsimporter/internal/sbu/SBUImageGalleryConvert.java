package ir.sain.cmsimporter.internal.sbu;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.document.library.kernel.service.DLAppService;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import ir.sain.cmsimporter.constants.ContentTypeConstants;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.http.HttpServletRequest;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.*;

@Component(
        immediate = true,
        property = {
                "cms.importer.source.organization.key=" + SBUSourceOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + SBUImageGalleryConvert.KEY
        },
        service = ConvertProcess.class
)

public class SBUImageGalleryConvert extends BaseConvertProcess {

    static final String KEY = "image-gallery";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
        _organizationMap = organizationMap;
        _sbuFinder = _sbuFinderUtils.getFinder();

        String rootFolderName = _organizationMap.getSrcURL();

        List<DocumentMap> contentTypeDocumentMaps = _documentMapLocalService.contentTypeDocumentMaps(_organizationMap.getSrcGroupId(), ContentTypeConstants.IMAGE_GALLERY);

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                JournalMap.class.getName(), httpServletRequest);

        ServiceContext pageTemplateServiceContext = ServiceContextFactory.getInstance(
                LayoutPageTemplateEntry.class.getName(), httpServletRequest);

        ServiceContext assetDisplayPageEntryServiceContext = ServiceContextFactory.getInstance(
                AssetDisplayPageEntry.class.getName(), httpServletRequest);

        for (DocumentMap documentMap : contentTypeDocumentMaps) {

            Long parentFolderId = documentMap.getDesFolderId();
            List<DocumentMap> files = _documentMapLocalService.getDocumentMaps(_organizationMap.getSrcGroupId(), parentFolderId, 0, -1, -1);

            if (files.size() > 0){
                createImageGallery(documentMap, documentMap, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);
            }

            List<DocumentMap> folders = _documentMapLocalService.getDocumentMaps(_organizationMap.getSrcGroupId(), parentFolderId, 1, -1, -1);

            for (DocumentMap subDocumentFolder : folders) {

                createImageGallery(documentMap, subDocumentFolder, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);
            }
        }

    }

    private void createImageGallery(DocumentMap documentMap, DocumentMap subDocumentFolder, String rootFolderName, ServiceContext serviceContext, ServiceContext pageTemplateServiceContext, ServiceContext assetDisplayPageEntryServiceContext) throws SQLException, ClassNotFoundException, PortalException {
        List<HashMap> hashMapList = _sbuFinder.getDocById(subDocumentFolder.getSrcFolderId());
        if (hashMapList.size() == 1){
            Date timeCreated = (Date) hashMapList.get(0).get("TimeCreated");
            Date timeLastModified = (Date) hashMapList.get(0).get("TimeLastModified");

            Date defaultDate = new Date();

            Date createDate;
            Date modifiedDate;
            Date displayDate;
            try {
                createDate = timeCreated;
                modifiedDate = timeLastModified;
                displayDate = modifiedDate;
            }catch (Exception e){
                createDate = defaultDate;
                modifiedDate = defaultDate;
                displayDate = defaultDate;
            }

            long folderId = subDocumentFolder.getDesFolderId();
            List<FileEntry> files = _dlAppService.getFileEntries(_organizationMap.getDesGroupId(), folderId);

            if (files.size() > 0) {

                Locale defaultLocale = LocaleUtil.getDefault();

                Document document = SAXReaderUtil.createDocument();
                Element rootElement = JournalUtil.getRootElement(document,new String[]{getLanguageId(defaultLocale), "fa_IR"});
                HashMap<String,String> fieldValues = new HashMap<>();

                for (FileEntry fileEntry : files) {

                    JSONObject fileEntryJson = toJSONFileEntry(fileEntry);
                    fieldValues.put(getLanguageId(defaultLocale), fileEntryJson.toJSONString());
                    JournalUtil.addDynamicElementElement(rootElement, getFieldName(), getFieldDataType(), getFieldIndexType(), "sdlk", fieldValues);
                }

                String folderName = subDocumentFolder.getTitle();

                if (folderName == null || folderName.length() == 0){
                    folderName = subDocumentFolder.getSrcName();
                    if (folderName == null || folderName.length() == 0) {
                        folderName = "no-name";
                    }
                }

                while (true){
                    String enCodeTitle = URLEncoder.encode(folderName);
                    if (enCodeTitle.length() > 254) {
                        folderName = stringCut(folderName);
                    }else{
                        break;
                    }
                }

                Map<Locale, String> titleMap = getMap(defaultLocale, folderName);
                Map<Locale, String> descriptionMap = getMap(defaultLocale, folderName);

                try {

                    JournalMap journalMap = _journalMapLocalService.addJournalMap(_organizationMap.getSrcGroupId(), subDocumentFolder.getSrcFolderId(), KEY, _organizationMap.getDesGroupId(), documentMap.getSrcName(), folderName, titleMap, descriptionMap, document.asXML(), getStructureKey(), getTemplateKey(), getStructureId(), createDate, modifiedDate, displayDate, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);

                    System.out.println("document.asXML() = " + document.asXML());

                    System.out.println(" **** convert successfully journalMap by id  " + journalMap.getJournalMapId() + "  **** ");

                }catch (Exception e){
                    System.err.println(e.getMessage());
                }


            }


        }else {
            System.out.println("not found subDocumentFolder.getSrcFolderId() = " + subDocumentFolder.getSrcFolderId());
        }
    }

    private Map<Locale, String> getMap(Locale locale, String value) {
        Map<Locale, String> map = new HashMap<>();

        map.put(locale, value);

        return map;
    }

    private static String getLanguageId(Locale locale){
        return LocaleUtil.toLanguageId(locale);
    }

    private JSONObject toJSONFileEntry(FileEntry fileEntry){

        JSONObject fileEntryJSON = JSONFactoryUtil.createJSONObject();
        fileEntryJSON.put("classPK", fileEntry.getFileEntryId());
        fileEntryJSON.put("groupId", fileEntry.getGroupId());
        fileEntryJSON.put("title", fileEntry.getTitle());
        fileEntryJSON.put("type", "document");
        fileEntryJSON.put("uuid", fileEntry.getUuid());
        return fileEntryJSON;

    }

    private String getTemplateKey() {
        String templateId = _convertSettingLocalService.getSetting(ConvertSettingConstants.IMAGE_GALLERY_SETTING, ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID, null);
        if (templateId.equals("BASIC-WEB-CONTENT")){
            return templateId;
        }
        DDMTemplate ddmTemplate = _ddmTemplateLocalService.fetchDDMTemplate(Long.parseLong(templateId));
        if (Validator.isNull(ddmTemplate)){
            return null;
        }
        return ddmTemplate.getTemplateKey();
    }

    private String getStructureKey() {
        String structureId = _convertSettingLocalService.getSetting(ConvertSettingConstants.IMAGE_GALLERY_SETTING, ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID, null);
        if (structureId.equals("BASIC-WEB-CONTENT")){
            return structureId;
        }

        DDMStructure ddmStructure = _ddmStructureLocalService.fetchDDMStructure(Long.parseLong(structureId));
        if (Validator.isNull(ddmStructure)){
            return null;
        }
        return ddmStructure.getStructureKey();
    }

    private long getStructureId(){
        String structureId = _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_STRUCTURE_ID, null);
        if (structureId.equals("BASIC-WEB-CONTENT")){
            return 0;
        }
        return Long.parseLong(structureId);
    }

    private String getFieldName(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.IMAGE_GALLERY_SETTING, ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME, "otherImages");
    }

    private String getFieldDataType(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.IMAGE_GALLERY_SETTING, ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE, "document-library");
    }

    private String getFieldIndexType(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.IMAGE_GALLERY_SETTING, ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE, "keyword");
    }

    private String stringCut(String str){
        return str.substring(0, str.length()-1);
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public String getKey(){
        return KEY;
    }

    @Override
    public String getConfigurationMVCRenderCommand() {
        return "sbuConvertGalleryConfiguration";
    }

    @Reference(unbind = "-")
    protected void setDocumentMapLocalService(DocumentMapLocalService documentMapLocalService){
        _documentMapLocalService = documentMapLocalService;
    }
    private DocumentMapLocalService _documentMapLocalService;

    @Reference(unbind = "-")
    protected void setJournalMapLocalService(JournalMapLocalService journalMapLocalService){
        _journalMapLocalService = journalMapLocalService;
    }
    private JournalMapLocalService _journalMapLocalService;

    private OrganizationMap _organizationMap;

    private final long STRUCTURE_ID = 92367;
//    private final long STRUCTURE_ID = 53127; // for main server
    private final long TEMPLATE_ID = 92371;
//    private final long TEMPLATE_ID = 53131; // for main server

    @Reference
    SBUFinderUtils _sbuFinderUtils;

    private SBUFinder _sbuFinder;

    @Reference
    private DLAppService _dlAppService;

    @Reference
    private DDMTemplateLocalService _ddmTemplateLocalService;

    @Reference
    private DDMStructureLocalService _ddmStructureLocalService;

    @Reference
    ConvertSettingLocalService _convertSettingLocalService;


}
