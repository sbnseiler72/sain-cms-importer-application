package ir.sain.cmsimporter.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.DocumentException;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import java.io.IOException;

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

    public static String[] getFieldValues(Element rootElement, String elementName) throws DocumentException, IOException {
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
