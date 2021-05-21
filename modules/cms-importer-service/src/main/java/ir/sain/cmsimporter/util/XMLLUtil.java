package ir.sain.cmsimporter.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.DocumentException;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class XMLLUtil {


    public static Element readRootElement(String xmlContent) {
        Document document = null;
        try {
            document = SAXReaderUtil.read(xmlContent);
        } catch (DocumentException e) {

            e.printStackTrace();
        }
        return document.getRootElement();
    }

    public static String[] getFieldValues(Element rootElement, String elementName) {
        String[] fieldNames = new String[]{};

        for (com.liferay.portal.kernel.xml.Element element : rootElement.elements()) {
            String elName = element.attributeValue("name", StringPool.BLANK);
            if (elName.equals(elementName)) {
                com.liferay.portal.kernel.xml.Element contentElement = element.element("dynamic-content");
                fieldNames = ArrayUtil.append(fieldNames, contentElement.getText());
            }
        }

        return fieldNames;
    }

    public static Element[] getElements(Element rootElement, String elementName) {

        Element[] elements = new Element[0];

        for (com.liferay.portal.kernel.xml.Element element : rootElement.elements()) {
            String elName = element.attributeValue("name", StringPool.BLANK);

            if (elName.equals(elementName)) {
                elements = ArrayUtil.append(elements, element);
            }

        }

        return elements;
    }

    public static String getFieldValue(Element rootElement, String elementNameAttribute) throws DocumentException, IOException {
        String fieldValue = null;

        for (com.liferay.portal.kernel.xml.Element element : rootElement.elements()) {

            String elName = element.attributeValue("name", StringPool.BLANK);
            if (elName.equals(elementNameAttribute)) {
                com.liferay.portal.kernel.xml.Element contentElement = element.element("dynamic-content");
                fieldValue = contentElement.getText();
            }
        }

        return fieldValue;
    }

    public static Map<String,String> getFieldValuesMap(Element rootElement, String elementNameAttribute) {

        Map<String,String> fieldValues = new HashMap<>(0);

        for (com.liferay.portal.kernel.xml.Element element : rootElement.elements()) {

            String elName = element.attributeValue("name", StringPool.BLANK);

            if (elName.equals(elementNameAttribute)) {
                fieldValues = getFieldDynamicContentMap(element);
            }
        }

        return fieldValues;
    }

    public static Map<String,String> getFieldDynamicContentMap(Element element) {
        Locale defaultLocale = LocaleUtil.getDefault();
        Map<String,String> fieldValues = new HashMap<>(0);
        List<Element> elements = element.elements("dynamic-content");

        for (int i = 0; i < elements.size(); i++) {
            Element dynamicContentElement =  elements.get(i);

            String elementLanguageId = dynamicContentElement.attributeValue("language-id");

            if (Validator.isNull(elementLanguageId)) {
                elementLanguageId= LocaleUtil.toLanguageId(defaultLocale);
            }

            String fieldValue = dynamicContentElement.getText();

            System.out.println("fieldValue = ("+elementLanguageId+") : " + fieldValue);

            if (Validator.isNotNull(fieldValue)) {
                fieldValues.put(elementLanguageId, fieldValue);
            }

        }

        return fieldValues;
    }

    public static String getElementValue(String xmlDocument, String elementName) {

        if (Validator.isNull(xmlDocument)) {
            return StringPool.BLANK;
        }

        Element rootElement = readRootElement(xmlDocument);
        String fieldValue = null;

        com.liferay.portal.kernel.xml.Element element = rootElement.element(elementName);

        if (element != null) {
            fieldValue = element.getText();
        }

        return fieldValue;
    }

    public static String getElementValue(String xmlDocument, String elementName,String languageId) {

        if (Validator.isNull(xmlDocument)) {
            return StringPool.BLANK;
        }

        Element rootElement = readRootElement(xmlDocument);
        String fieldValue = null;

        List<Element> elements = rootElement.elements();

        for (int i = 0; i < elements.size(); i++) {
            Element element =  elements.get(i);
            String elementLanguageId = element.attributeValue("language-id");
            if (element.getName().equals(elementName) && elementLanguageId.equals(languageId)) {
                fieldValue = element.getText();
                break;
            }
        }

        return fieldValue;
    }

    public static Map<String,String> getElementValues(String xmlDocument, String elementName, String[] languageIds) {

        if (Validator.isNull(xmlDocument)) {
            return new HashMap<>(0);
        }

        Map<String,String> fieldValues = new HashMap<>(0);


        for (int i = 0; i < languageIds.length; i++) {
            String languageId = languageIds[i];
            String fieldValue = getElementValue(xmlDocument, elementName, languageId);

            if (Validator.isNotNull(fieldValue)) {
                fieldValues.put(languageId, fieldValue);
            }
        }

        return fieldValues;
    }

    public static String[] getAvailableLocals(String xmlDocument) {

        if (Validator.isNull(xmlDocument)) {
            return new String[0];
        }

        Element rootElement = readRootElement(xmlDocument);
        String availableLocals = rootElement.attributeValue("available-locales");

        return availableLocals == null ? new String[0] : StringUtil.split(availableLocals);
    }

    public static String getContent(Element element) throws DocumentException, IOException {
        String fieldValue = null;

        com.liferay.portal.kernel.xml.Element contentElement = element.element("dynamic-content");

        if (contentElement != null) {
            fieldValue = contentElement.getText();
        }

        return fieldValue;
    }

    public static Element getElement(Element rootElement, String elementNameAttribute) throws DocumentException, IOException {
        Element element = null;

        for (com.liferay.portal.kernel.xml.Element selElement : rootElement.elements()) {

            String elName = selElement.attributeValue("name", StringPool.BLANK);

            if (elName.equals(elementNameAttribute)) {
                element = selElement;
            }

        }

        return element;
    }

}
