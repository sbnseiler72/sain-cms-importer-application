package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.service.DLFileEntryLocalService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalArticleResource;
import com.liferay.journal.service.JournalArticleLocalService;
import com.liferay.journal.service.JournalArticleResourceLocalService;
import com.liferay.journal.service.JournalArticleResourceLocalServiceUtil;
import com.liferay.journal.service.persistence.JournalArticleUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.OrganizationLocalService;
import com.liferay.portal.kernel.util.HttpUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.*;
import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import net.htmlparser.jericho.*;
import net.htmlparser.jericho.Attribute;
import org.apache.http.entity.FileEntity;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.List;

@Component(
        immediate = true,
        property = {
                "javax.portlet.name=" + CmsImporterSettingPortletKeys.CMS_IMPORTER_RECOVERY,
                "mvc.command.name=brokenLink"
        },
        service = MVCActionCommand.class
)
public class CalculateJournalBrokenLinkMVCActionCommand extends BaseMVCActionCommand {
    @Override
    protected void doProcessAction(ActionRequest actionRequest, ActionResponse actionResponse) throws Exception {

        long groupId = ParamUtil.getLong(actionRequest, "groupId");

        int totalJournals;
        if (groupId == 987654321){
            totalJournals = _journalArticleLocalService.getJournalArticlesCount();
        }else {
            totalJournals = _journalArticleLocalService.getArticlesCount(groupId);
        }
        _log.info("totalJournals = " + totalJournals);
        int journalCount = 0;
        int step = 100;
        int totalTags = 0;
        int invalidImgTagCount = 0;
        int invalidATagCount = 0;
        int nullImgTagCount = 0;
        int notFoundFile = 0;
        for (int s=0; s<=totalJournals; s+=step){
            List<JournalArticle> journalArticles;
            if (groupId == 987654321){
                journalArticles = _journalArticleLocalService.getJournalArticles(s, s + step);
            }else {
                journalArticles = _journalArticleLocalService.getArticles(groupId, s, s + step);
            }
            for (JournalArticle journalArticle : journalArticles){

                JournalArticle journalArticleVersion = _journalArticleLocalService.getLatestArticle(journalArticle.getResourcePrimKey());
                if (journalArticleVersion.getId() != journalArticle.getId()){
                    continue;
                }

                Group group = _groupLocalService.getGroup(journalArticle.getGroupId());
                Organization organization = _organizationLocalService.fetchOrganization(group.getOrganizationId());

                journalCount ++;
                try {
                    org.w3c.dom.Document doc = DocumentBuilderFactory.newInstance()
                            .newDocumentBuilder()
                            .parse(new InputSource(new StringReader(journalArticle.getContent())));

                    NodeList nodeList = doc.getElementsByTagName("dynamic-element");

                    for (int j = 0; j < nodeList.getLength(); j++) {
                        org.w3c.dom.Element e1 = (org.w3c.dom.Element) nodeList.item(j);

                        CharSequence charSequence = e1.getTextContent();

                        Source source = new Source(charSequence);
                        List<net.htmlparser.jericho.Element> elements = source.getAllElements();

                        for (int k = 0; k < elements.size(); k++) {
                            net.htmlparser.jericho.Element element = elements.get(k);

                            if (element.getName().equals(HTMLElementName.IMG)) {
                                totalTags ++;

                                StartTag startTag = element.getStartTag();
                                Attributes attributes = startTag.getAttributes();
                                Attribute srcAttribute = attributes.get("src");
                                String src = srcAttribute.getValue();
                                src = src.trim();
                                if (!src.startsWith("/documents/") && !src.startsWith("http") && !src.startsWith("null")){
                                    System.out.println("journalArticle.getId() = " + journalArticle.getId());
                                    System.out.println("SRC broken link = " + src);
                                    /*_log.info("organization.getName() = " + organization.getName());
                                    _log.info("organization.getOrganizationId() = " + organization.getOrganizationId());
                                    _log.info("journalArticle.getId() = " + journalArticle.getId());
                                    _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());
                                    _log.info("SRC Broken link = " + src);*/
                                    invalidImgTagCount ++;
                                }
                                if (src.startsWith("/documents/")){
                                    String[] slot = src.split("/");
                                    long folderId = Long.parseLong(slot[3]);
                                    String fileName = HttpUtil.decodeURL(slot[4]);
                                    DLFileEntry fileEntry = _dlFileEntryLocalService.fetchFileEntry(journalArticle.getGroupId(), folderId, fileName);
                                    if (fileEntry == null){
                                        System.out.println("journalArticle.getId() = " + journalArticle.getId());
                                        System.out.println("SRC not found = " + src);
                                        _log.info("-----------------------------------------------------------------------------------------------");
                                        _log.info("organization.getName() = " + organization.getName());
                                        _log.info("organization.getOrganizationId() = " + organization.getOrganizationId());
                                        _log.info("journalArticle.getId() = " + journalArticle.getId());
                                        _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());
                                        _log.info("SRC not found = " + src);
                                        _log.info("-----------------------------------------------------------------------------------------------");
                                        notFoundFile ++;
                                    }
                                }
                                if (src.startsWith("null")){
                                    System.out.println("journalArticle.getId() = " + journalArticle.getId());
                                    System.out.println("SRC Null link = " + src);
                                    /*_log.info("journalArticle.getId() = " + journalArticle.getId());
                                    System.out.println("journalArticle.getTitle() = " + journalArticle.getTitle());
                                    _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());
                                    _log.info("SRC Null link = " + src);*/
                                    nullImgTagCount ++;
                                }

                            } else if (element.getName().equals(HTMLElementName.A)) {
                                totalTags ++;

                                StartTag startTag = element.getStartTag();
                                Attributes attributes = startTag.getAttributes();
                                Attribute hrefAttribute = attributes.get("href");
                                String href = hrefAttribute.getValue();
                                href = href.trim();
                                if (!href.startsWith("/documents/") && !href.startsWith("http")){
                                    System.out.println("journalArticle.getId() = " + journalArticle.getId());
                                    System.out.println("HREF Broken link = " + href);
                                    /*_log.info("journalArticle.getId() = " + journalArticle.getId());
                                    System.out.println("journalArticle.getTitle() = " + journalArticle.getTitle());
                                    _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());*/

//                                    _log.info("HREF Broken link = " + href);
                                    /*_log.info("organization.getName() = " + organization.getName());
                                    _log.info("organization.getOrganizationId() = " + organization.getOrganizationId());
                                    _log.info("journalArticle.getId() = " + journalArticle.getId());
                                    _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());
                                    _log.info("HREF Broken link = " + href);*/
                                    invalidATagCount ++;
                                }
                                if (href.startsWith("/documents/")){
                                    String[] slot = href.split("/");
                                    long folderId = Long.parseLong(slot[3]);
                                    String fileName = HttpUtil.decodeURL(slot[4]);
                                    DLFileEntry fileEntry = _dlFileEntryLocalService.fetchFileEntry(journalArticle.getGroupId(), folderId, fileName);
                                    if (fileEntry == null){
                                        System.out.println("journalArticle.getId() = " + journalArticle.getId());
                                        System.out.println("Not found link = " + href);
                                        /*_log.info("journalArticle.getId() = " + journalArticle.getId());
                                        System.out.println("journalArticle.getTitle() = " + journalArticle.getTitle());
                                        _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());*/

                                        _log.info("Not found link = " + href);
                                        _log.info("-----------------------------------------------------------------------------------------------");
                                        _log.info("organization.getName() = " + organization.getName());
                                        _log.info("organization.getOrganizationId() = " + organization.getOrganizationId());
                                        _log.info("journalArticle.getId() = " + journalArticle.getId());
                                        _log.info("journalArticle.getTitle() = " + journalArticle.getTitle());
                                        _log.info("Not found link = " + href);
                                        _log.info("-----------------------------------------------------------------------------------------------");
                                        notFoundFile ++;
                                    }
                                }

                            }
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        System.out.println("**************************************   FINISH  ********************************************");
        _log.info("**************************************   FINISH  ********************************************");
        System.out.println("journalCount = " + journalCount);
        _log.info("journalCount = " + journalCount);
        System.out.println("totalTags = " + totalTags);
        _log.info("totalTags = " + totalTags);
        System.out.println("invalidATagCount = " + invalidATagCount);
        _log.info("invalidATagCount = " + invalidATagCount);
        System.out.println("invalidImgTagCount = " + invalidImgTagCount);
        _log.info("invalidImgTagCount = " + invalidImgTagCount);
        System.out.println("nullImgTagCount = " + nullImgTagCount);
        _log.info("nullImgTagCount = " + nullImgTagCount);
        System.out.println("notFoundFile = " + notFoundFile);
        _log.info("notFoundFile = " + notFoundFile);

    }

    @Reference
    JournalArticleLocalService _journalArticleLocalService;

    @Reference
    DLFileEntryLocalService _dlFileEntryLocalService;
    
    @Reference
    OrganizationLocalService _organizationLocalService;

    @Reference
    GroupLocalService _groupLocalService;

    private static final Log _log = LogFactoryUtil.getLog(
            CalculateJournalBrokenLinkMVCActionCommand.class);
}
