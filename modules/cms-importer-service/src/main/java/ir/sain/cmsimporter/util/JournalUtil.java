package ir.sain.cmsimporter.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReader;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import org.osgi.service.component.annotations.Reference;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class JournalUtil {

    public static void test(){
        Document document = SAXReaderUtil.createDocument();

        Element rootElement = getRootElement(document,new String[]{"ennnnnnnnnn","faaaaaaaaaaaaaa"});
        HashMap<String,String> fieldValues = new HashMap<>();
        fieldValues.put("en_US","EN VLAUDDDDDDDDDDDDDDDDDDDD");
        fieldValues.put("fa_IR","FAAAAAAAAAA VLAUDDDDDDDDDDDDDDDDDDDD");
//        addDynamicElementElement(
//                rootElement, "Text",fieldValues
//               );
//        addDynamicElementElement(
//                rootElement, "TextArea",
//                new String[] {
//                        "En Text Area Value 1", "En Text Area Value 2",
//                        "En Text Area Value 3"
//                },
//                new String[] {
//                        "Pt Text Area Value 1", "Pt Text Area Value 2",
//                        "Pt Text Area Value 3"
//                });

        addDynamicElementElement(rootElement, "Integer",ELEMENT_TYPE_DOCUMENT_LIBRARY,ELEMENT_INDEX_TYPE_KEYWORD,
                "fffffsdsdsd",fieldValues);

        System.out.println("document.toString() = " + document.asXML());

    }

    public static Element getRootElement(Document document,String[] availableLocales) {
        Element rootElement = document.addElement("root");

        rootElement.addAttribute("default-locale", getLanguageId(LocaleUtil.getDefault()));
        rootElement.addAttribute("available-locales", StringUtil.merge(availableLocales));
        return rootElement;
    }


    public static Element addDynamicElementElement(
            Element rootElement, String fieldName,String type,String indexType, String instanceId,
            Map<String,String> filedValues) {

        Element dynamicElementElement = createDynamicElementElement(
                rootElement, fieldName,type,indexType,instanceId);

        for (String languageId : filedValues.keySet()){
            String value = filedValues.get(languageId);
            addDynamicContentElement(dynamicElementElement, value, languageId);
        }

        return dynamicElementElement;
    }

    public static Element addDynamicElement(
            Element rootElement, String fieldName,String type,String indexType, String instanceId,
            HashMap<String,String> filedValues) {

        Element dynamicElementElement = createDynamicElementElement(
                rootElement, fieldName,type,indexType,instanceId);
        for (String key: filedValues.keySet()){
            String value = filedValues.get(key);
            addDynamicContentElement(dynamicElementElement, value, key);
        }

        return dynamicElementElement;

    }

    public static Element addDynamicDocumentElement(
            Element rootElement, String fieldName, String documentType, String type, String indexType, String instanceId,
            Map<String, FileEntry> fileEntries) {

        Element dynamicElementElement = createDynamicElementElement(
                rootElement, fieldName,type,indexType,instanceId);

        for (String languageId: fileEntries.keySet()){
            FileEntry fileEntry = fileEntries.get(languageId);
            if(Validator.isNotNull(fileEntry)){
                addDynamicDocumentContentElement(dynamicElementElement,fileEntry, documentType, languageId);
            }
        }

        return dynamicElementElement;

    }


    protected static void addDynamicContentElement(
            Element dynamicElementElement, String dynamicContent,
            String languageId) {

        Element dynamicContentElement = dynamicElementElement.addElement(
                "dynamic-content");
        dynamicContentElement.addAttribute(
                "language-id", languageId);
        dynamicContentElement.addCDATA(dynamicContent);
    }

    protected static void addDynamicDocumentContentElement(
            Element dynamicElementElement, FileEntry fileEntry,String type,
            String languageId) {

        String json = _generateDocumentJSONOString(fileEntry,type);

        Element dynamicContentElement = dynamicElementElement.addElement(
                "dynamic-content");
        dynamicContentElement.addAttribute(
                "language-id", languageId);
        dynamicContentElement.addCDATA(json);
    }

    private static String _generateDocumentJSONOString(FileEntry fileEntry, String type){

        return JSONUtil.put(
                "classPK",
                GetterUtil.getString(
                        fileEntry.getFileEntryId())
        ).put(
                "alt",
                GetterUtil.getString(
                        fileEntry.getTitle())
        ).put(
                "fileEntryId", fileEntry.getFileEntryId()
        ).put(
                "groupId", fileEntry.getGroupId()
        ).put(
                "name",
                fileEntry.getFileName()
        ).put(
                "title",
                    fileEntry.getTitle()
        ).put(
                "type", type
        ).put(
                "uuid", fileEntry.getUuid()
        ).toString();

    }

//    protected static void addDynamicElementElement(
//            Element rootElement, String fieldName,
//            String[] enDynamicContentDataArray) {
//
//        Element dynamicElementElement = createDynamicElementElement(
//                rootElement, fieldName);
//
//        addDynamicContentElements(
//                dynamicElementElement, enDynamicContentDataArray, LocaleUtil.US);
//    }

    protected static Element createDynamicElementElement(
            Element rootElement, String fieldName,String type,String indexType, String instanceId) {

        Element dynamicElementElement = rootElement.addElement(
                "dynamic-element");

        dynamicElementElement.addAttribute("default-language-id", getLanguageId(LocaleUtil.getDefault()));
        dynamicElementElement.addAttribute("name", fieldName);
        dynamicElementElement.addAttribute("type", type);
        dynamicElementElement.addAttribute("index-type", indexType);
        dynamicElementElement.addAttribute("instance-id", instanceId);

        return dynamicElementElement;
    }



    private static String getLanguageId(Locale locale){
        return LocaleUtil.toLanguageId(locale);
    }


    public static final String DOCUMENT_TYPE_DOCUMENT = "document";
    public static final String DOCUMENT_TYPE_JOURNAL = "journal";

    public static final String ELEMENT_TYPE_DOCUMENT_LIBRARY = "document_library";
    public static final String ELEMENT_TYPE_IMAGE = "image";
    public static final String ELEMENT_TYPE_TEXT_AREA = "text_area";
    public static final String ELEMENT_TYPE_TEXT_BOX = "text_box";
    public static final String ELEMENT_TYPE_TEXT = "text";
    public static final String ELEMENT_TYPE_BOOLEAN = "boolean";

    public static final String ELEMENT_INDEX_TYPE_KEYWORD = "keyword";
    public static final String ELEMENT_INDEX_TYPE_TEXT = "text";
    public static final String ELEMENT_INDEX_TYPE_NONE = StringPool.BLANK;

    public static final String ELEMENT_OTHER_IMAGE_FILED_NAME = "otherImages";

    @Reference
    private static SAXReader _saxReader;


}
