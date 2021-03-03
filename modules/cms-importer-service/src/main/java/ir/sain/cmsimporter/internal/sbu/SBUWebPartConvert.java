package ir.sain.cmsimporter.internal.sbu;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.document.library.kernel.util.DLUtil;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.Node;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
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
import net.htmlparser.jericho.*;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.NTCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;

import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.HttpClientBuilder;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.http.HttpServletRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.*;

@Component(
        immediate = true,
        property = {
                "cms.importer.source.organization.key=" + SBUSourceOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + SBUWebPartConvert.KEY
        },
        service = ConvertProcess.class
)

public class SBUWebPartConvert extends BaseConvertProcess {

    static final String KEY = "web-part";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
        _organizationMap = organizationMap;
        _sbuFinder = _sbuFinderUtils.getFinder();

        String rootFolderName = _organizationMap.getSrcURL();

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                JournalMap.class.getName(), httpServletRequest);

        ServiceContext pageTemplateServiceContext = ServiceContextFactory.getInstance(
                LayoutPageTemplateEntry.class.getName(), httpServletRequest);

        ServiceContext assetDisplayPageEntryServiceContext = ServiceContextFactory.getInstance(
                AssetDisplayPageEntry.class.getName(), httpServletRequest);

        System.out.println("organizationMap.getSrcGroupId() = " + organizationMap.getSrcGroupId());
        String[] allWebListIds = getWebList();
        System.out.println("allWebListIds.length = " + allWebListIds.length);
        for (String listId : allWebListIds) {
            convertPages(listId, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);
        }
    }

    private void convertPages(String listId, String rootFolderName, ServiceContext serviceContext, ServiceContext pageTemplateServiceContext, ServiceContext assetDisplayPageEntryServiceContext) throws SQLException, ClassNotFoundException, IOException {
        List<HashMap> userDataList = _sbuFinder.getUserDataByListId(listId, null, -1, 0);

        for (HashMap hashMap : userDataList){

            String pageId = (String) hashMap.get("tp_DocId");
//            _journalMapLocalService.deleteJournalMapBYSJ_S(pageId, JournalMapConstants.STATUS_CONVERTED);
            String content = (String) hashMap.get("ntext6");
//            if (Validator.isNull(content)){ continue; }
            String title = (String) hashMap.get("nvarchar7");

            Date timeCreated = (Date) hashMap.get("tp_Created");
            Date timeLastModified = (Date) hashMap.get("tp_Modified");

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

            if (Validator.isNotNull(content) && content.length() > 0) {
                content = replaceOldLinks(content);
                convertWebPart(content, title, title, createDate, modifiedDate, displayDate, pageId, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);
            }

            List<HashMap> webPartsList = _sbuFinder.getWebPartsByPageId_WebId(pageId, _organizationMap.getSrcGroupId());
            if (webPartsList.size() > 0){
                for (HashMap webPart : webPartsList) {
                    String fullUrl = (String) webPart.get("FullUrl");
                    String dirName = (String) webPart.get("DirName");
                    String leafName = (String) webPart.get("LeafName");
                    String GUIDString = (String) webPart.get("guidstring");
                    String tpId = (String) webPart.get("tp_ID");

                    String pageUrl = getBaseURL() + SLASH + dirName + SLASH + leafName;
                    String decodeUrl = URLEncoder.encode(pageUrl, StandardCharsets.UTF_8.toString());

                    String webserviceURL = getBaseURL() + SLASH + fullUrl + SLASH + EXPORT_WP + QUESTION_MARK + PAGE_URL_PROPERTY + EQUAL_MARK + decodeUrl + AND_MARK + GUID_STRING_PROPERTY + EQUAL_MARK + GUIDString;

                    System.out.println("webserviceURL = " + webserviceURL);

                    Document document = getDocument(webserviceURL);
                    if (Validator.isNull(document)){
                        continue;
                    }
                    String webPartTitle = getDocumentTitle(document);
                    System.out.println("webPartTitle = " + webPartTitle);
                    String webPartDescription = getDocumentDescription(document);
                    String CDATA = getDocumentCDATA(document);

                    if (Validator.isNull(CDATA)){
                        continue;
                    }

                    CDATA = replaceOldLinks(CDATA);
                    convertWebPart(CDATA, webPartTitle, webPartDescription, createDate, modifiedDate, displayDate, tpId, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);
                }
            }
        }
    }

    private void convertWebPart(String content, String title, String description, Date createDate, Date modifiedDate, Date displayDate, String pageId, String rootFolderName, ServiceContext serviceContext, ServiceContext pageTemplateServiceContext, ServiceContext assetDisplayPageEntryServiceContext){

            Locale defaultLocale = LocaleUtil.getDefault();
            Document document = SAXReaderUtil.createDocument();
            Element rootElement = JournalUtil.getRootElement(document,new String[]{getLanguageId(defaultLocale), "fa_IR"});
            HashMap<String,String> fieldValues = new HashMap<>();
            fieldValues.put(getLanguageId(defaultLocale), content);
            JournalUtil.addDynamicElementElement(rootElement, getFieldName(), getFieldDataType(), getFieldIndexType(), "dhpe", fieldValues);

            /*while (true){
                String enCodeTitle = URLEncoder.encode(title);
                if (enCodeTitle.length() > 254) {
                    title = stringCut(title);
                }else{
                    break;
                }
            }*/

            Map<Locale, String> titleMap = getMap(defaultLocale, title);
            Map<Locale, String> descriptionMap = getMap(defaultLocale, description);

            try {

                JournalMap journalMap = _journalMapLocalService.addJournalMap(_organizationMap.getSrcGroupId(), pageId, KEY, _organizationMap.getDesGroupId(), null, null, titleMap, descriptionMap, document.asXML(), getStructureKey(), getTemplateKey(), getStructureId(), createDate, modifiedDate, displayDate, rootFolderName, serviceContext, pageTemplateServiceContext, assetDisplayPageEntryServiceContext);

                System.out.println(" **** convert successfully journalMap by id  " + journalMap.getJournalMapId() + "  **** ");

            }catch (Exception e){
                System.err.println(e.getMessage());
            }
    }

    private String[] getWebList() throws SQLException, ClassNotFoundException {
        String[] results = new String[]{};
        List<HashMap> hashMapList = _sbuFinder.findAllListsByW_F(_organizationMap.getSrcGroupId(), getFeatureIds());
        for (HashMap hashMap : hashMapList) {
            String listId = (String) hashMap.get("tp_ID");
            results = ArrayUtil.append(results, listId);
        }
        return results;
    }

    private Map<Locale, String> getMap(Locale locale, String value) {
        Map<Locale, String> map = new HashMap<>();

        map.put(locale, value);

        return map;
    }

    private String stringCut(String str){
        return str.substring(0, str.length()-1);
    }

    private Document getDocument(String webserviceURL) {

        try {
            NTCredentials creds = new NTCredentials(getUsername(), getPassword(), "", "");

            CredentialsProvider credsProvider = new BasicCredentialsProvider();
            credsProvider.setCredentials(AuthScope.ANY, creds);
            HttpClient client = HttpClientBuilder.create().setDefaultCredentialsProvider(credsProvider).build();

            HttpPost post = new HttpPost(webserviceURL);
            post.setHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
            post.setHeader("Pragma", "no-cache");
            HttpResponse response = client.execute(post);
            String res = convertInputStreamToString(response.getEntity().getContent());
            String cleanXML =removeXmlStringNamespaceAndPreamble(res);

            return SAXReaderUtil.read(cleanXML);
        }catch (Exception e){
            System.err.println(e.getMessage());
            return null;
        }

    }

    private static String removeXmlStringNamespaceAndPreamble(String xmlString) {
        return xmlString.replaceAll("(<\\?[^<]*\\?>)?", ""). /* remove preamble */
                replaceAll("xmlns.*?(\"|\').*?(\"|\')", "") /* remove xmlns declaration */
                .replaceAll("(<)(\\w+:)(.*?>)", "$1$3") /* remove opening tag prefix */
                .replaceAll("(</)(\\w+:)(.*?>)", "$1$3"); /* remove closing tags prefix */
    }



    private String getDocumentTitle(Document document){
        String title = "Title";
        Node root = document.getRootElement();
        Node pointNode = root.selectSingleNode("Title");
        if (Validator.isNotNull(pointNode)) {
            title = pointNode.getText();
        }
        return title;
    }

    private String getDocumentDescription(Document document){
        String description = "Description";
        Node root = document.getRootElement();
        Node pointNode = root.selectSingleNode("Description");
        if (Validator.isNotNull(pointNode)) {
            description = pointNode.getText();
        }
        return description;
    }

    private String getDocumentCDATA(Document document){
        String result = null;
        Node root = document.getRootElement();
        Node pointNode = root.selectSingleNode("Content");
        if (Validator.isNotNull(pointNode)) {
            result = pointNode.getText();
        }
        return result;
    }

    private static String convertInputStreamToString(InputStream inputStream)
            throws IOException {

        ByteArrayOutputStream result = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int length;
        while ((length = inputStream.read(buffer)) != -1) {
            result.write(buffer, 0, length);
        }

        return result.toString(StandardCharsets.UTF_8.name());

    }

    private String replaceOldLinks(String xml) throws SystemException {

        CharSequence charSequence = xml;

        if (charSequence == null){
            return null;
        }

        Source source = new Source(charSequence);
        OutputDocument outputDocument = new OutputDocument(source);
        List<net.htmlparser.jericho.Element> elements = source.getAllElements();
        try {
            System.out.println("elements.size() = " + elements.size());
            for (int j = 0; j < elements.size(); j++) {
                net.htmlparser.jericho.Element element = elements.get(j);
                if (element.getName().equals(HTMLElementName.IMG)) {
                    StartTag startTag = element.getStartTag();
                    Attributes attributes = startTag.getAttributes();

                    Attribute srcAttribute = attributes.get("src");

                    String src = srcAttribute.getValue();
                    String desUrl = getLiferayFileLink(src);
                    StringBuilder builder = new StringBuilder();

                    builder.append("<img").append(" ").append("src=\"").append(desUrl).append("\"");

                    for (Attribute attribute : attributes) {
                        if (attribute.getName().equals("src")) {
                            continue;
                        }
                        builder.append(" ");
                        builder.append(attribute);
                    }

                    builder.append("/>");
                    outputDocument.replace(startTag, builder);

                } else if (element.getName().equals(HTMLElementName.A)) {
                    StartTag startTag = element.getStartTag();
                    Attributes attributes = startTag.getAttributes();
                    Attribute srcAttribute = attributes.get("href");
                    if (srcAttribute != null && srcAttribute.getValue() != null) {
                        String src = srcAttribute.getValue();
                        String desUrl = getLiferayFileLink(src);
                        if (Validator.isNull(desUrl)){
                            continue;
                        }
                        StringBuilder builder = new StringBuilder();

                        builder.append("<a").append(" ").append("href=\"").append(desUrl).append("\"");

                        for (Attribute attribute : attributes) {
                            if (attribute.getName().equals("href")) {
                                continue;
                            }
                            builder.append(" ");
                            builder.append(attribute);

                        }

                        builder.append("/>");
                        outputDocument.replace(startTag, builder);

                    } else {
                        System.out.println("Invalide A tag!!!!!");
                    }

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return outputDocument.toString();

    }

    private String getLiferayFileLink(String src) throws SystemException, PortalException {
        src = URLDecoder.decode(src);
        System.out.println("src = " + src);
        if (src.startsWith("http://") || src.startsWith("https://")) {
            return null;
        }


        DocumentMap documentMap = _documentMapLocalService.getDocumentMapBySrcUrl(src);
        if (Validator.isNull(documentMap)){
            System.err.println("not found file link");
            return null;
        }else{
            long fileEntryId = documentMap.getDesFileEntryId();
            FileEntry fileEntry = _documentMapLocalService.getFileEntry(fileEntryId);
            String previewURL = DLUtil.getDownloadURL(
                    fileEntry, fileEntry.getLatestFileVersion(), null,
                    StringPool.BLANK, false, false);
            return previewURL;
        }

    }

    private String getFieldName(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_FIELD_NAME, "content");
    }

    private String getFieldDataType(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE, "text_area");
    }

    private String getFieldIndexType(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE, "text");
    }

    private String getTemplateKey() {
        String templateId = _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_TEMPLATE_ID, null);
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
        String structureId = _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_STRUCTURE_ID, null);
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

    private String[] getFeatureIds(){
        String featureIds = _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_FEATURE_IDS, defaultFeatureId);
        if (featureIds.contains(",")){
            return StringUtil.split(featureIds);
        }
        return StringUtil.split(featureIds, "\n");
    }

    private String getUsername(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_USERNAME, null);
    }

    private String getPassword(){
        return  _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_PASSWORD, null);
    }

    private String getBaseURL(){
        String currentDatabase = _convertSettingLocalService.getSetting(ConvertSettingConstants.CURRENT_DATABASE_SETTING, ConvertSettingConstants.CURRENT_DATABASE, "persian");
        if (currentDatabase.equals("persian")){
            return _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL, defaultPersianBaseURL);
        }else {
            return _convertSettingLocalService.getSetting(ConvertSettingConstants.WEB_PART_SETTING, ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL, defaultEnglishBaseURL);
        }
    }


    private static String getLanguageId(Locale locale){
        return LocaleUtil.toLanguageId(locale);
    }

    private String[] _SBU_WEB_PART_FEATURE_ID = new String[]{"22A9EF51-737B-4FF2-9346-694633FE4416"};
    private final String STRUCTURE_KEY = "BASIC-WEB-CONTENT";
    private final String TEMPLATE_KEY = "BASIC-WEB-CONTENT";
    private final String BASE_URL = "https://www.sbu.ac.ir"; // for persian database
//    private final String BASE_URL = "https://www.en.sbu.ac.ir"; // for english database
    private final String SLASH = "/";
    private final String EXPORT_WP = "_vti_bin/exportwp.aspx";
    private final String QUESTION_MARK = "?";
    private final String PAGE_URL_PROPERTY = "pageurl";
    private final String EQUAL_MARK = "=";
    private final String AND_MARK = "&";
    private final String GUID_STRING_PROPERTY = "guidstring";

    private String defaultFeatureId = "22A9EF51-737B-4FF2-9346-694633FE4416";
    private String defaultPersianBaseURL = "https://www.sbu.ac.ir";
    private String defaultEnglishBaseURL = "https://www.en.sbu.ac.ir";

    @Override
    public boolean isEnabled() {
        return true;
    }

    public String getKey(){
        return KEY;
    }

    @Override
    public String getConfigurationMVCRenderCommand() {
        return null;
    }

    private OrganizationMap _organizationMap;

    @Reference
    SBUFinderUtils _sbuFinderUtils;

    private SBUFinder _sbuFinder;

    @Reference(unbind = "-")
    protected void setJournalMapLocalService(JournalMapLocalService journalMapLocalService){
        _journalMapLocalService = journalMapLocalService;
    }
    private JournalMapLocalService _journalMapLocalService;

    @Reference
    DocumentMapLocalService _documentMapLocalService;

    @Reference
    ConvertSettingLocalService _convertSettingLocalService;

    @Reference
    private DDMTemplateLocalService _ddmTemplateLocalService;

    @Reference
    private DDMStructureLocalService _ddmStructureLocalService;

}
