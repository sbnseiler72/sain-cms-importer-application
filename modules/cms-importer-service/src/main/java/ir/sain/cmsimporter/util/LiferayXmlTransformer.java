package ir.sain.cmsimporter.util;//package ir.sain.cmsimporter.web.internal.portlet.action.util;
//
//import org.w3c.dom.*;
//import org.xml.sax.InputSource;
//import javax.xml.parsers.*;
//import javax.xml.transform.*;
//import javax.xml.transform.dom.DOMSource;
//import javax.xml.transform.stream.StreamResult;
//import java.io.StringReader;
//import java.io.StringWriter;
//import java.util.UUID;
//
//public class LiferayXmlTransformer {
//
//    public static String transformXml(String inputXml) throws Exception {
//        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//        DocumentBuilder builder = factory.newDocumentBuilder();
//        Document doc = builder.parse(new InputSource(new StringReader(inputXml)));
//
//        // Create a new document for the output
//        Document newDoc = builder.newDocument();
//        Element newRoot = newDoc.createElement("root");
//        newRoot.setAttribute("available-locales", "fa_IR");
//        newRoot.setAttribute("default-locale", "fa_IR");
//        newDoc.appendChild(newRoot);
//
//        // Process each dynamic-element
//        NodeList elements = doc.getElementsByTagName("dynamic-element");
//        for (int i = 0; i < elements.getLength(); i++) {
//            Element oldElement = (Element) elements.item(i);
//            String name = oldElement.getAttribute("name");
//            String type = oldElement.getAttribute("type");
//
//            Element newElement = newDoc.createElement("dynamic-element");
//            newElement.setAttribute("instance-id", generateInstanceId());
//            newElement.setAttribute("name", name);
//            newElement.setAttribute("type", type);
//            newElement.setAttribute("index-type", "");
//
//            Element content = (Element) oldElement.getElementsByTagName("dynamic-content").item(0);
//            Element newContent = newDoc.createElement("dynamic-content");
//
//            if (content != null) {
//                String contentText = content.getTextContent().trim();
//                if (contentText.isEmpty()) {
//                    newContent.appendChild(newDoc.createCDATASection(""));
//                } else {
//                    newContent.setTextContent(contentText);
//                }
//            } else {
//                newContent.appendChild(newDoc.createCDATASection(""));
//            }
//
//            newElement.appendChild(newContent);
//            newRoot.appendChild(newElement);
//        }
//
//        // Add width and height elements
//        addNewElement(newDoc, newRoot, "width", "text", "400");
//        addNewElement(newDoc, newRoot, "height", "text", "300");
//
//        // Convert the document to a string
//        TransformerFactory tf = TransformerFactory.newInstance();
//        Transformer transformer = tf.newTransformer();
//        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
//        transformer.setOutputProperty(OutputKeys.METHOD, "xml");
//        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
//        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
//        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
//
//        StringWriter writer = new StringWriter();
//        transformer.transform(new DOMSource(newDoc), new StreamResult(writer));
//        return writer.getBuffer().toString();
//    }
//
//    private static void addNewElement(Document doc, Element root, String name, String type, String content) {
//        Element element = doc.createElement("dynamic-element");
//        element.setAttribute("instance-id", generateInstanceId());
//        element.setAttribute("name", name);
//        element.setAttribute("type", type);
//        element.setAttribute("index-type", "");
//
//        Element contentElement = doc.createElement("dynamic-content");
//        contentElement.setTextContent(content);
//        element.appendChild(contentElement);
//
//        root.appendChild(element);
//    }
//
//    private static String generateInstanceId() {
//        return UUID.randomUUID().toString().substring(0, 8);
//    }
//
//    public static void main(String[] args) {
//        String inputXml = "<?xml version=\"1.0\"?>\n" +
//                "<root available-locales=\"fa_IR\" default-locale=\"fa_IR\">\n" +
//                "\t<dynamic-element name=\"lead\" type=\"text\" index-type=\"keyword\" instance-id=\"yqajvlil\">\n" +
//                "\t\t<dynamic-content language-id=\"fa_IR\"><![CDATA[]]></dynamic-content>\n" +
//                "\t</dynamic-element>\n" +
//                "\t<dynamic-element name=\"content\" type=\"text_area\" index-type=\"text\" instance-id=\"sdfcaxxq\">\n" +
//                "\t\t<dynamic-content language-id=\"fa_IR\"><![CDATA[<p>به گزارش بسنا، دکتر محمدجواد دهقانی، با اعلام این خبر که دانشگاه بوعلی سینا در جایگاه بیست و دوم دانشگاه های ایران، در فهرست \"لایدن\" قرار گرفت</p>]]></dynamic-content>\n" +
//                "\t</dynamic-element>\n" +
//                "\t<!-- ... other elements ... -->\n" +
//                "</root>";
//
//        try {
//            String transformedXml = transformXml(inputXml);
//            System.out.println(transformedXml);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.util.PwdGenerator;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.internal.liferay6.Liferay6DocumentConvert;
import ir.sain.cmsimporter.model.DocumentMap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Map;
import java.util.UUID;

public class LiferayXmlTransformer extends Liferay6BaseJournalConvert {

    public String transformXml(String inputXml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new InputSource(new StringReader(inputXml)));

        Document newDoc = builder.newDocument();
        Element newRoot = newDoc.createElement("root");
        newRoot.setAttribute("available-locales", doc.getDocumentElement().getAttribute("available-locales"));
        newRoot.setAttribute("default-locale", doc.getDocumentElement().getAttribute("default-locale"));
        newDoc.appendChild(newRoot);

        NodeList elements = doc.getElementsByTagName("dynamic-element");
        for (int i = 0; i < elements.getLength(); i++) {
            Element oldElement = (Element) elements.item(i);
            transformElement(oldElement, newDoc, newRoot);
        }

        if (newRoot.getElementsByTagName("width").getLength() == 0) {
            addNewElement(newDoc, newRoot, "width", "text", "400");
        }
        if (newRoot.getElementsByTagName("height").getLength() == 0) {
            addNewElement(newDoc, newRoot, "height", "text", "300");
        }

        return documentToString(newDoc);
    }

    private void transformElement(Element oldElement, Document newDoc, Element newRoot) throws PortalException {
        String name = oldElement.getAttribute("name");

        String oldType = oldElement.getAttribute("type");

        Element newElement = newDoc.createElement("dynamic-element");
        newElement.setAttribute("instance-id", generateInstanceId());
        newElement.setAttribute("name", name);
        newElement.setAttribute("type", mapType(oldType));
        newElement.setAttribute("index-type", "");

        Element oldContent = (Element) oldElement.getElementsByTagName("dynamic-content").item(0);
        Element newContent = newDoc.createElement("dynamic-content");

        if (oldContent != null) {
            String contentText = oldContent.getTextContent().trim();
            if (contentText.isEmpty()) {
                newContent.appendChild(newDoc.createCDATASection(""));
            } else {
                if (mapDataType(oldType).equals("document_library") || oldType.equals("image")) {

                    System.out.println(getLiferayFileEntry(contentText));

                    newContent.appendChild(newDoc.createCDATASection(contentText));
                } else {
                    newContent.setTextContent(contentText);
                }
            }
        } else {
            newContent.appendChild(newDoc.createCDATASection(""));
        }

        newElement.appendChild(newContent);
        newRoot.appendChild(newElement);
    }

    private static void addNewElement(Document doc, Element root, String name, String type, String content) {
        Element element = doc.createElement("dynamic-element");
        element.setAttribute("instance-id", generateInstanceId());
        element.setAttribute("name", name);
        element.setAttribute("type", type);
        element.setAttribute("index-type", "");

        Element contentElement = doc.createElement("dynamic-content");
        contentElement.setTextContent(content);
        element.appendChild(contentElement);

        root.appendChild(element);
    }

    private static String generateInstanceId() {
        return PwdGenerator.getPassword(PwdGenerator.KEY3, 8, false);
    }

    private static String mapDataType(String liferay6Type) {
        switch (liferay6Type) {
            case "image":
                return "image";
            case "document_library":
                return "document-library";
            case "boolean":
                return "boolean";
            case "link_to_layout":
                return "link-to-page";
            default:
                return "string";
        }
    }

    private static String mapType(String liferay6Type) {
        switch (liferay6Type) {
            case "text_area":
                return "textarea";
            case "image":
                return "ddm-image";
            case "document_library":
                return "ddm-documentlibrary";
            case "boolean":
                return "checkbox";
            case "list":
            case "multi-list":
                return "select";
            case "link_to_layout":
                return "ddm-link-to-page";
            default:
                return "text";
        }
    }

    private static String documentToString(Document doc) throws TransformerException {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
        transformer.setOutputProperty(OutputKeys.METHOD, "xml");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        return writer.getBuffer().toString();
    }
}
