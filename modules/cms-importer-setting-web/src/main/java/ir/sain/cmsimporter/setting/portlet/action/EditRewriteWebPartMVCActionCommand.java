package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.document.library.kernel.util.DLUtil;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalService;
import com.liferay.journal.service.JournalArticleService;
import com.liferay.journal.service.persistence.JournalArticleUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import net.htmlparser.jericho.*;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import java.net.URLDecoder;
import java.util.List;


@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
                "mvc.command.name=rewriteWebPart"
        },
        service = MVCActionCommand.class
)
public class EditRewriteWebPartMVCActionCommand extends BaseMVCActionCommand {
    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {

        long organizationMapId = ParamUtil.getLong(actionRequest, "organizationMapId");
//        _documentMapLocalService.deleteDocumentMaps(organizationMapId);

        OrganizationMap organizationMap = _organizationMapLocalService.getOrganizationMap(organizationMapId);
        List<JournalArticle> journalArticleList = _journalArticleService.getLatestArticles(organizationMap.getDesGroupId(), 0, -1, -1, null);
        for (JournalArticle journalArticle : journalArticleList){
            replaceOldLinks(journalArticle.getContent());
        }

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

    @Reference
    private OrganizationMapLocalService _organizationMapLocalService;


    @Reference
    private JournalArticleService _journalArticleService;

    @Reference
    DocumentMapLocalService _documentMapLocalService;

}
