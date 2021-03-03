package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.document.library.kernel.exception.FileNameException;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.document.library.kernel.util.DLUtil;
import com.liferay.document.library.util.DLURLHelper;
import com.liferay.journal.constants.JournalConstants;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalService;
import com.liferay.petra.string.StringPool;
import com.liferay.petra.xml.XMLUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.portletfilerepository.PortletFileRepository;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.sanitizer.SanitizerUtil;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.servlet.HttpHeaders;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.*;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.DocumentException;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import net.htmlparser.jericho.*;
import org.apache.commons.io.FilenameUtils;
import org.apache.tika.Tika;
import org.apache.tika.config.TikaConfig;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY,
                "mvc.command.name=downloadFiles"
        },
        service = MVCActionCommand.class
)
public class DownloadJournalFilesMVCActionCommand extends BaseMVCActionCommand {
    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {

        ThemeDisplay themeDisplay = (ThemeDisplay)actionRequest.getAttribute(
                WebKeys.THEME_DISPLAY);

        User user = themeDisplay.getUser();

        long journalArticleId = ParamUtil.getLong(
                actionRequest, "journalArticleId");
        
        long groupId = ParamUtil.getLong(actionRequest, "groupId");

        if (journalArticleId == 123456789) {

            int totalJournals;
            if (groupId == 987654321){
                totalJournals = _journalArticleLocalService.getJournalArticlesCount();
            }else {
                totalJournals = _journalArticleLocalService.getArticlesCount(groupId);
            }


            int step = 100;
            for (int s = 0; s <= totalJournals; s += step) {
                List<JournalArticle> journalArticles;

                if (groupId == 987654321){
                    journalArticles = _journalArticleLocalService.getJournalArticles(s, s + step);
                }else {
                    journalArticles = _journalArticleLocalService.getArticles(groupId, s, s + step);
                }
                
                for (JournalArticle journalArticle : journalArticles) {

                    JournalArticle journalArticleVersion = _journalArticleLocalService.getLatestArticle(journalArticle.getResourcePrimKey());
                    if (journalArticleVersion.getId() != journalArticle.getId()) {
                        continue;
                    }

                    System.out.println();
                    System.out.println();
                    System.out.println();
                    System.out.println();
                    System.out.println();
                    _log.info("journalArticle.getId() = " + journalArticle.getId());
                    _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());

                    String content = format(user, journalArticle.getGroupId(), journalArticle, journalArticle.getContent());

                    journalArticle.setContent(content);
                    _journalArticleLocalService.updateJournalArticle(journalArticle);
                }
            }

        }else {
            
                JournalArticle journalArticle = _journalArticleLocalService.fetchJournalArticle(journalArticleId);
                if (journalArticle != null) {

                    System.out.println("user.getScreenName() = " + user.getScreenName());
                    System.out.println("journalArticle.getGroupId() = " + journalArticle.getGroupId());
                    System.out.println("journalArticle.getContent() = " + journalArticle.getContent());

                    String content = format(user, journalArticle.getGroupId(), journalArticle, journalArticle.getContent());

                    System.out.println("content = " + content);

                    journalArticle.setContent(content);
                    _journalArticleLocalService.updateJournalArticle(journalArticle);
                } else {
                    System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!! NOT FOUND JOURNAL ARTICLE BY ID: " + journalArticleId);
                }

            
        }

        System.out.println("****************************************************** FINISH DOWNLOADING FILES *********************************************************");
    }

    protected void format(
            User user, long groupId, JournalArticle article,
            com.liferay.portal.kernel.xml.Element root)
            throws PortalException {

        for (com.liferay.portal.kernel.xml.Element element : root.elements()) {
            String elType = element.attributeValue("type", StringPool.BLANK);

            if (elType.equals("text_area") || elType.equals("text") ||
                    elType.equals("text_box") || elType.equals("html")) {

                List<com.liferay.portal.kernel.xml.Element>
                        dynamicContentElements = element.elements(
                        "dynamic-content");

                for (com.liferay.portal.kernel.xml.Element
                        dynamicContentElement : dynamicContentElements) {

                    String dynamicContent = dynamicContentElement.getText();

                    if (Validator.isNotNull(dynamicContent)) {
                        String contentType = ContentTypes.TEXT_PLAIN;

                        if (elType.equals("text_area")) {
                            contentType = ContentTypes.TEXT_HTML;
                        }

                        dynamicContent = SanitizerUtil.sanitize(
                                user.getCompanyId(), groupId, user.getUserId(),
                                JournalArticle.class.getName(), 0, contentType,
                                dynamicContent);

                        dynamicContent = _replaceAllExternalResources(
                                dynamicContent, article);

                        dynamicContentElement.clearContent();

                        dynamicContentElement.addCDATA(dynamicContent);
                    }
                }
            }

            format(user, groupId, article, element);
        }
    }

    protected String format(
            User user, long groupId, JournalArticle article, String content)
            throws PortalException {

        Document document = null;

        try {
            document = SAXReaderUtil.read(content);

            format(user, groupId, article, document.getRootElement());

            content = XMLUtil.formatXML(document);
        }
        catch (DocumentException documentException) {
            _log.error(documentException, documentException);
        }

        return content;
    }

    private String _downloadFile(String address, JournalArticle article) {

        String newLink = address;
        String fileName = null;
        InputStream in = null;
        String contentDisposition = null;
        String[] knownExtension = {"pdf","doc","docx","zip","rar","xls","xlsx","ppsx","pptx", "png", "jpeg", "gif", "svg", "tiff", "pbk", "m4v"};
        int size = 256 << 20; // 256 MB

        try {
            URI uri = new URI(BASE_SITE_URL + address);

            URL fileURL = new URL(uri.toASCIIString());

            String baseName = FilenameUtils.getBaseName(address);

            String extension = FilenameUtils.getExtension(address);

            HttpURLConnection con = (HttpURLConnection)fileURL.openConnection();

            con.setConnectTimeout(60000);
            con.setReadTimeout(900000);

            in = new BufferedInputStream(con.getInputStream(), size);

            contentDisposition = con.getHeaderField(HttpHeaders.CONTENT_DISPOSITION);

            _log.info("contentDisposition = " + contentDisposition);

            fileName = getOriginalFileName(contentDisposition, baseName, extension);

            ByteArrayOutputStream out = new ByteArrayOutputStream(size);

            byte[] buf = new byte[8192];

            try {
                int n = 0;

                while ((n = in.read(buf)) != -1) {
                    out.write(buf, 0, n);
                }
            }
            finally {
                out.close();
                in.close();
            }

            byte[] response = out.toByteArray();

            Tika tika = new Tika(TikaConfigHolder._tikaConfig);

            String contentType = tika.detect(response);

            _log.info("contentType = " + contentType);
            System.out.println("contentType = " + contentType);

            _log.info("extension = " + extension);

            _log.info("baseName = " + baseName);

            _log.info("fileName = " + fileName);

            if (((contentType.indexOf("html") > 0) ||
                    (contentType.indexOf("xml") > 0)) &&
                    !ArrayUtil.contains(knownExtension, extension)) {

                _log.info("HTML file detected ...");
            }
            else {

                Folder folder = article.addImagesFolder();

                String fileEntryName = DLUtil.getUniqueFileName(
                        folder.getGroupId(), folder.getFolderId(), fileName);

                FileEntry fileEntry = null;

                try {
                    fileEntry =
                            _portletFileRepository.addPortletFileEntry(
                                    folder.getGroupId(), folder.getUserId(),
                                    JournalArticle.class.getName(),
                                    article.getResourcePrimKey(),
                                    JournalConstants.SERVICE_NAME, folder.getFolderId(),
                                    response, fileEntryName, contentType, false);

                } catch (FileNameException fne) {

                    fileEntryName = DLUtil.getUniqueFileName(
                            folder.getGroupId(), folder.getFolderId(), "file");

                    fileEntry =
                            _portletFileRepository.addPortletFileEntry(
                                    folder.getGroupId(), folder.getUserId(),
                                    JournalArticle.class.getName(),
                                    article.getResourcePrimKey(),
                                    JournalConstants.SERVICE_NAME, folder.getFolderId(),
                                    response, fileEntryName, contentType, false);

                }


                String previewURL = _dlURLHelper.getPreviewURL(
                        fileEntry, fileEntry.getFileVersion(), null,
                        StringPool.BLANK, false, true);

                System.out.println("previewURL = " + previewURL);

                newLink = previewURL;
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
            _log.info(ex.getMessage());
        }

        return newLink;
    }

    private String getOriginalFileName(String contentDisposition, String baseName , String extension) {

        String fileName = null;

        if (Validator.isNotNull(contentDisposition)) {
            Matcher regexMatcher = _regex.matcher(contentDisposition);

            if (regexMatcher.find()) {
                fileName = regexMatcher.group();
            }

            if (Validator.isNull(fileName) ) {

                for (int i = 0; i < _fileNamePropertyNames.length; i++) {
                    String fileNamePropertyName = _fileNamePropertyNames[i];

                    int index = contentDisposition.indexOf(fileNamePropertyName);

                    if (index > 0) {
                        fileName = contentDisposition.substring(
                                index + fileNamePropertyName.length(),
                                contentDisposition.length());
                    }
                }
            }

        }

        if (Validator.isNull(fileName)) {
            fileName = baseName + "." + extension;
        }

        fileName = HttpUtil.decodeURL(fileName);

        return fileName;
    }

    private String _replaceAllExternalResources(
            String xml, JournalArticle article) {


        CharSequence charSequence = xml;

        Source source = new Source(charSequence);

        OutputDocument outputDocument = new OutputDocument(source);
        List<Element> elements = source.getAllElements();

        for (Element element : elements) {
            try {
                String elementName = element.getName();

                if (elementName.equals(HTMLElementName.IMG)) {
                    StartTag startTag = element.getStartTag();

                    Attributes attributes = startTag.getAttributes();

                    Attribute srcAttribute = attributes.get("src");

                    String src = srcAttribute.getValue();

                    String desUrl = src;
                    src = src.trim();
                    if (!src.startsWith("/documents/") && !src.startsWith("http") && !src.startsWith("null")){

                        System.out.println("old src image = " + src);
                        _log.info("old src image = " + src);
                        desUrl = _downloadFile(src, article);
                        System.out.println("after src image = " + desUrl);
                        _log.info("after src image = " + desUrl);
                        StringBuilder builder = new StringBuilder();

                        builder.append(
                                "<img"
                        ).append(
                                StringPool.FOUR_SPACES
                        ).append(
                                "src=" + StringPool.QUOTE
                        ).append(
                                desUrl
                        ).append(
                                StringPool.QUOTE
                        );

                        for (Attribute attribute : attributes) {
                            String name = attribute.getName();

                            if (name.equals("src")) {
                                continue;
                            }

                            builder.append(StringPool.FOUR_SPACES);
                            builder.append(attribute);
                        }

                        builder.append("/>");

                        outputDocument.replace(startTag, builder);
                    }
                    if (src.startsWith("null")){
                        StringBuilder builder = new StringBuilder();
                        outputDocument.replace(startTag, builder);
                    }

                }
                else if (elementName.equals(HTMLElementName.A)) {
                    StartTag startTag = element.getStartTag();

                    Attributes attributes = startTag.getAttributes();

                    Attribute srcAttribute = attributes.get("href");

                    if ((srcAttribute != null) &&
                            (srcAttribute.getValue() != null)) {

                        String src = srcAttribute.getValue();

                        if (!src.startsWith("/documents/") && !src.startsWith("http") && !src.startsWith("null")) {

                            System.out.println("old href link = " + src);
                            _log.info("old href link = " + src);
                            String desUrl = _downloadFile(src, article);
                            System.out.println("after href link = " + desUrl);
                            _log.info("after href link = " + desUrl);

                            StringBuilder builder = new StringBuilder();

                            builder.append(
                                    "<a"
                            ).append(
                                    StringPool.FOUR_SPACES
                            ).append(
                                    "href=\""
                            ).append(
                                    desUrl
                            ).append(
                                    "\""
                            );

                            for (Attribute attribute : attributes) {
                                String name = attribute.getName();

                                if (name.equals("href")) {
                                    continue;
                                }

                                builder.append(" ");
                                builder.append(attribute);
                            }

                            builder.append("/>");

                            outputDocument.replace(startTag, builder);
                        }

                        if (src.startsWith("null")){
                            StringBuilder builder = new StringBuilder();
                            outputDocument.replace(startTag, builder);
                        }

                    }
                    else {
                        _log.info("Invalide A tag!!!!!");
                        System.out.println("Invalide A tag!!!!!");
                    }
                }
            }
            catch (Exception e) {
                outputDocument = new OutputDocument(source);
                _log.info(e);
            }
        }

        return outputDocument.toString();
    }

    private static final Pattern _regex = Pattern.compile(
            "(?<=filename=\").*?(?=\")");

    private static String[] _fileNamePropertyNames = new String[]{
            "filename*=UTF-8''","filename*=ISO-8859-1''"
    };

    @Reference
    private DLAppLocalService _dlAppLocalService;

    @Reference
    private DLURLHelper _dlURLHelper;

    @Reference
    private JournalArticleLocalService _journalArticleLocalService;

    @Reference
    private Portal _portal;

    @Reference
    private PortletFileRepository _portletFileRepository;

    @Reference
    private UserLocalService _userLocalService;

    private static class TikaConfigHolder {

        private static final TikaConfig _tikaConfig;

        static {
            try {
                _tikaConfig = new TikaConfig();
            }
            catch (Exception exception) {
                throw new ExceptionInInitializerError(exception);
            }
        }

    }

    private final String BASE_SITE_URL = "https://old.sbu.ac.ir/";

    private static final Log _log = LogFactoryUtil.getLog(
            DownloadJournalFilesMVCActionCommand.class);
}
