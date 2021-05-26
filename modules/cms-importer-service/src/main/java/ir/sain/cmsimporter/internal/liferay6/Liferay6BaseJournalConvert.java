package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.document.library.kernel.service.DLAppService;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.layout.page.template.service.LayoutPageTemplateEntryService;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.*;
import com.liferay.portal.kernel.xml.DocumentException;
import com.liferay.portlet.asset.util.AssetUtil;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;
import ir.sain.cmsimporter.util.impl.SourceJournalArticleImpl;
import net.htmlparser.jericho.*;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.sql.SQLException;
import java.util.*;

@Component(
        immediate = true,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + Liferay6BaseJournalConvert.KEY
        },
        service = ConvertProcess.class
)

public class Liferay6BaseJournalConvert extends BaseConvertProcess {

    static final String KEY = "liferay-6-journal";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {

        Map<String, ConvertProcess> convertProcessMap = _getConvertProcesses();
        String[] keyArrays = convertProcessMap == null ? new String[0] : convertProcessMap.keySet().toArray(new String[0]);

        _log.warn("Start running all Journal Convert Processes for Organization map: " +
                organizationMap.getTitle());

        for (int i = 0; i < keyArrays.length; i++) {
            String keyArray = keyArrays[i];
            _log.warn("Convert Process Key = " + keyArray);

            ConvertProcess convertProcess = convertProcessMap.get(keyArray);

            _log.warn("is Enable? " + convertProcess.isEnabled());

            if (!convertProcess.isEnabled()) {
                _log.error(keyArray + " is disable.");
                continue;
            }

            convertProcess.convert(organizationMap, httpServletRequest);
        }

        _log.warn("End running all Journal Convert Processes for Organization map: " + organizationMap.getTitle());

    }

    protected String getJournalKey() {
        throw new UnsupportedOperationException();
    }

    protected long getSourceOrganizationCompanyId() {
        return _liferay6Configuration.sourceCompanyId();
    }

    private Map<String, ConvertProcess> _getConvertProcesses() {
        Map<String, ConvertProcess> result = new HashMap<>();

        Map<String, ConvertProcess> generalConvertProcessMap = _convertProcessUtils.getConvertProcesses(
                Liferay6BaseOrganizationService.JOURNAL_KEY);
        Map<String, ConvertProcess> convertProcessMap = _convertProcessUtils.getConvertProcesses(getJournalKey());

        result.putAll(generalConvertProcessMap);
        result.putAll(convertProcessMap);

        return result;
    }


    protected String getInstanceId() {
        return PwdGenerator.getPassword(PwdGenerator.KEY3, 8, false);
    }

    protected String[] getJournalArticleIds(long companyId, String groupId, String structureId) throws SQLException, ClassNotFoundException {
        String[] journalArticleIds = new String[0];

        List<HashMap> journalArticleHashMap = _liferay6Finder.findJournalArticles(companyId, groupId, structureId);

        if (journalArticleHashMap != null && journalArticleHashMap.size() > 0) {
            for (int i = 0; i < journalArticleHashMap.size(); i++) {
                HashMap journalArticleIdMap = journalArticleHashMap.get(i);
                String articleId = (String) journalArticleIdMap.get("articleid");
                journalArticleIds = ArrayUtil.append(journalArticleIds, articleId);
            }

        }

        return journalArticleIds;
    }

    protected Locale getDefaultLocale() {
        return LocaleUtil.getDefault();
    }

    protected SourceJournalArticle getJournalArticle(long companyId, String groupId, String articleId) throws SQLException, ClassNotFoundException, IOException, DocumentException {

        SourceJournalArticle sourceJournalArticle = null;

        List<HashMap> journalArticles = _liferay6Finder.findJournalArticle(companyId, groupId, articleId);

        if (journalArticles != null && journalArticles.size() > 0) {

            HashMap journalArticle = journalArticles.get(0);

            String title = (String) journalArticle.get("title");

//          set max length 400 for title that liferay supported
            if (Validator.isNotNull(title) && title.length() > 400) {
                title = title.substring(0, 399);
            }

            String description = (String) journalArticle.get("description");
            String content = (String) journalArticle.get("content");
            String smallImageURL = (String) journalArticle.get("smallimageurl");
            String[] availableLocales = XMLLUtil.getAvailableLocals(content);

            long smallImageId = (long) journalArticle.get("smallimageid");
            long resourcePrimKey = (long) journalArticle.get("resourceprimkey");
            Date displayDate = (Date) journalArticle.get("displaydate");
            Map<String, String> titleMap = XMLLUtil.getElementValues(title, _ELEMENT_TITLE_NAME, availableLocales);
            Map<String, String> descriptionMap = XMLLUtil.getElementValues(description, _ELEMENT_DESCRIPTION_NAME, availableLocales);
            long[] categoryIds = getAssetCategoryIds(resourcePrimKey);
            String[] tagNames = getAssetTagNames(resourcePrimKey);

            sourceJournalArticle = new SourceJournalArticleImpl(titleMap, articleId, String.valueOf(resourcePrimKey),
                    content, _LANGUAGE_ID_FA, smallImageURL, smallImageId, displayDate, descriptionMap, categoryIds,
                    tagNames);

        }

        return sourceJournalArticle;
    }


    private long[] getAssetCategoryIds(long resourcePrimaryKey) throws SQLException, ClassNotFoundException {
        List<HashMap> assetCategories = _liferay6Finder.findAssetEntriesAssetCategories(resourcePrimaryKey);
        long[] categoryIds = new long[0];

        for (int i = 0; i < assetCategories.size(); i++) {
            HashMap assetCategory = assetCategories.get(i);
            long categoryId = (long) assetCategory.get("categoryid");
            categoryIds = ArrayUtil.append(categoryIds, categoryId);
        }

        if (categoryIds.length > 0) {
            _log.warn("Asset category Size: " + categoryIds.length);
        }

        return categoryIds;
    }

    private String[] getAssetTagNames(long resourcePrimaryKey) throws SQLException, ClassNotFoundException {

        List<HashMap> assetTags = _liferay6Finder.findAssetEntriesAssetTagsByC(resourcePrimaryKey);

        String[] tagNames = new String[0];

        for (int i = 0; i < assetTags.size(); i++) {
            HashMap assetTag = assetTags.get(i);
            String name = (String) assetTag.get("name");

            if (Validator.isNotNull(name) && AssetUtil.isValidWord(name)) {
                tagNames = ArrayUtil.append(tagNames, name);
                _log.warn("Asset Tag Name: " + name);
            }
        }

        if (tagNames.length > 0) {
            _log.warn("Asset Tag Name Size: " + tagNames.length);
        }

        return tagNames;
    }


    protected long[] getDesCategoryIds(long[] srcCategoryIds) throws PortalException {
        long[] categoryIds = new long[0];
        for (int i = 0; i < srcCategoryIds.length; i++) {
            long srcCategoryId = srcCategoryIds[i];
            CategoryMap categoryMap = _categoryMapLocalService.getCategoryMap(srcCategoryId);
            if (categoryMap != null) {
                categoryIds = ArrayUtil.append(categoryIds, categoryMap.getDesCategoryId());
            }
        }
        return categoryIds;
    }

    protected Map<String, String> replaceOldLinks(Map<String, String> xmlMap) throws SystemException {
        Map<String, String> resultMap = new HashMap<>(0);

        for (String languageId : xmlMap.keySet()) {
            String xml = xmlMap.get(languageId);
            resultMap.put(languageId, replaceOldLinks(xml));
        }

        return resultMap;
    }

    protected String replaceOldLinks(String xml) throws SystemException {

        if (xml == null) {
            return null;
        }

        Source source = new Source(xml);
        OutputDocument outputDocument = new OutputDocument(source);
        List<net.htmlparser.jericho.Element> elements = source.getAllElements();

        try {
            for (int j = 0; j < elements.size(); j++) {
                Element element = elements.get(j);
                if (element.getName().equals(HTMLElementName.IMG)) {

                    StartTag startTag = element.getStartTag();
                    Attributes attributes = startTag.getAttributes();

                    Attribute srcAttribute = attributes.get("src");

                    String src = srcAttribute.getValue();

                    _log.warn("HTML img Tage found: " + src);

                    String desUrl = getLiferayFileLink(src, true);

                    if (src.equals(desUrl)) {
                        continue;
                    }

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

                        _log.warn("HTML a Tage found: " + src);

                        String desUrl = getLiferayFileLink(src, true);

                        if (src.equals(desUrl)) {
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
                        _log.error("Invalid A tag ");
                    }

                }

            }

        } catch (Exception e) {
            _log.error(e);
        }

        return outputDocument.toString();

    }

    protected File getSmallImageFile(long smallImageId) throws SQLException, ClassNotFoundException {

        HashMap smallImage = _liferay6Finder.findImageBy(smallImageId);

        if (smallImage != null) {
            String type = (String) smallImage.get("type_");
            String fullName = String.valueOf(smallImageId) + StringPool.PERIOD + type;
            _log.warn("Small Image Full Name:" + fullName);
            File file = Liferay6Util.getImageFile(_liferay6DocumentConvertConfiguration.sourceDocumentRootPath(),
                    fullName, type);

            if (file != null && file.exists()) {
                return file;
            }

        }

        return null;
    }

    protected String getLiferayFileLink(String url, boolean returnOriginal) throws SystemException {

        DocumentMap documentMap = getDocumentMap(url);

        if (Validator.isNull(documentMap) || documentMap.getDesFileEntryId() == 0) {

            if (isLiferayResource(url)) {
                _log.error("We could not found file link: " + url);
            }

            return returnOriginal ? url : StringPool.BLANK;

        } else {
            return documentMap.getDesUrl();
        }

    }

    protected FileEntry getLiferayFileEntry(String url) throws SystemException, PortalException {

        DocumentMap documentMap = getDocumentMap(url);

        if (Validator.isNull(documentMap) || documentMap.getDesFileEntryId() == 0) {
            if (isLiferayResource(url)) {
                _log.error("We could not found File : " + url);
            }

            return null;
        } else {
            return _dlAppService.getFileEntry(documentMap.getDesFileEntryId());
        }

    }

    protected Map<String, FileEntry> getLiferayFileEntryMap(Map<String, String> urlMap, FileEntry defaultFileEntry)
            throws SystemException, PortalException {
        Map<String, FileEntry> fileEntryMap = new HashMap<>(0);

        for (String languageId : urlMap.keySet()) {
            String value = urlMap.get(languageId);
            FileEntry fileEntry = getLiferayFileEntry(value);
            if (fileEntry != null) {
                fileEntryMap.put(languageId, fileEntry);
            } else if (defaultFileEntry != null) {
                fileEntryMap.put(languageId, defaultFileEntry);
            }
        }

        return fileEntryMap;
    }


    private DocumentMap getDocumentMap(String url) {
        _log.warn("The Original URL :" + url);

        boolean isLiferayResource = isLiferayResource(url);

        _log.warn("Is liferay resource : " + isLiferayResource);

        if (!isLiferayResource) {
            return null;
        }

        url = getCleanResourceURL(url);
        url = URLDecoder.decode(url);

        _log.warn("The clean and decoded URL : " + url);

        DocumentMap documentMap = _documentMapLocalService.getDocumentMapBySrcUrl(url);

        return documentMap;
    }

    protected LayoutPageTemplateEntry addOrFetchLayoutPageTemplateEntry(long structureId, String name, long desGroupId,
                                                                        ServiceContext serviceContext) throws PortalException {

        long classNameId = _classNameLocalService.getClassNameId(JournalArticle.class.getName());

        LayoutPageTemplateEntry layout = _layoutPageTemplateEntryService.fetchDefaultLayoutPageTemplateEntry(desGroupId,
                classNameId, structureId);

        if (layout == null) {
            layout = _layoutPageTemplateEntryService.addLayoutPageTemplateEntry(desGroupId, 0, classNameId, structureId, name,
                    0, 0, serviceContext);
            layout = _layoutPageTemplateEntryService.updateLayoutPageTemplateEntry(layout.getLayoutPageTemplateEntryId(), true);
        }

        return layout;
    }

    protected ServiceContext getServiceContext(String className, HttpServletRequest httpServletRequest) throws PortalException {

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                className, httpServletRequest);

        serviceContext.setAddGuestPermissions(true);
        serviceContext.setAddGroupPermissions(true);

        return serviceContext;
    }


    private boolean isLiferayResource(String url) {

        if (Validator.isNull(url)) {
            return false;
        }

        return url.indexOf(Liferay6DocumentConvert.LIFERAY_DOCUMENTS_URL_PREFIX) >= 0;
    }


    protected HashMap<String, String> getFieldValues(String languageId, String value) {
        HashMap<String, String> fieldValues = new HashMap<>();
        fieldValues.put(languageId, value);

        return fieldValues;
    }

    protected HashMap<String, FileEntry> getDocumentFieldValues(String languageId, FileEntry fileEntry) {

        HashMap<String, FileEntry> fieldValues = new HashMap<>();
        fieldValues.put(languageId, fileEntry);

        return fieldValues;
    }

    protected Map<Locale, String> getFieldMap(Map<String, String> valueMap) {
        Map<Locale, String> resultValueMap = new HashMap<>();

        for (String languageId : valueMap.keySet()) {
            Locale locale = LocaleUtil.fromLanguageId(languageId);
            resultValueMap.put(locale, valueMap.get(languageId));
        }

        return resultValueMap;
    }


    protected com.liferay.portal.kernel.xml.Element addDynamicElement(com.liferay.portal.kernel.xml.Element rootElement,
                                                                      String fieldName, String type, String indexType,
                                                                      String instanceId, String value) {
        if (Validator.isNull(value) || rootElement == null) {
            return null;
        }

        return JournalUtil.addDynamicElementElement(rootElement, fieldName,
                type,
                indexType, instanceId,
                getFieldValues(_LANGUAGE_ID_FA, value));
    }

    protected com.liferay.portal.kernel.xml.Element addDynamicElement(com.liferay.portal.kernel.xml.Element rootElement,
                                                                      String fieldName, String type, String indexType,
                                                                      String instanceId, Map<String, String> fieldValueMap) {
        if (Validator.isNull(fieldValueMap) || rootElement == null) {
            return null;
        }

        return JournalUtil.addDynamicElementElement(rootElement, fieldName,
                type,
                indexType, instanceId,
                fieldValueMap);

    }

    protected com.liferay.portal.kernel.xml.Element addDynamicDocumentElement(com.liferay.portal.kernel.xml.Element rootElement,
                                                                              String fieldName, String documentType, String type,
                                                                              String indexType, String instanceId, FileEntry fileEntry) {
        if (Validator.isNull(fileEntry) || rootElement == null) {
            return null;
        }

        return JournalUtil.addDynamicDocumentElement(rootElement, fieldName,
                documentType, type, indexType, instanceId,
                getDocumentFieldValues(_LANGUAGE_ID_FA, fileEntry));

    }

    protected com.liferay.portal.kernel.xml.Element addDynamicDocumentElement(com.liferay.portal.kernel.xml.Element rootElement,
                                                                              String fieldName, String documentType, String type,
                                                                              String indexType, String instanceId,
                                                                              Map<String, FileEntry> fileEntryMap) {
        if (Validator.isNull(fileEntryMap) || rootElement == null) {
            return null;
        }

        return JournalUtil.addDynamicDocumentElement(rootElement, fieldName,
                documentType, type, indexType, instanceId,
                fileEntryMap);

    }

    protected void addMultipleImageElements(com.liferay.portal.kernel.xml.Element newRootElement, String newFieldName,
                                            com.liferay.portal.kernel.xml.Element[] elements, FileEntry defaultFileEntry)
            throws PortalException {

        for (int j = 0; j < elements.length; j++) {

            com.liferay.portal.kernel.xml.Element element = elements[j];

            Map<String, String> elementContent = XMLLUtil.getFieldDynamicContentMap(element);

            Map<String, FileEntry> fileEntryMap = getLiferayFileEntryMap(elementContent, defaultFileEntry);

            if (Validator.isNotNull(elementContent) && fileEntryMap != null && fileEntryMap.size() > 0) {
                addDynamicDocumentElement(newRootElement, newFieldName, JournalUtil.DOCUMENT_TYPE_DOCUMENT,
                        JournalUtil.ELEMENT_TYPE_IMAGE, JournalUtil.ELEMENT_INDEX_TYPE_NONE
                        , getInstanceId(), fileEntryMap);
            }

        }

    }

    protected void addMultipleDocumentElements(com.liferay.portal.kernel.xml.Element newRootElement, String newFieldName,
                                            com.liferay.portal.kernel.xml.Element[] elements, FileEntry defaultFileEntry)
            throws PortalException {

        for (int j = 0; j < elements.length; j++) {

            com.liferay.portal.kernel.xml.Element element = elements[j];

            Map<String, String> elementContent = XMLLUtil.getFieldDynamicContentMap(element);

            Map<String, FileEntry> fileEntryMap = getLiferayFileEntryMap(elementContent, defaultFileEntry);

            if (Validator.isNotNull(elementContent) && fileEntryMap != null && fileEntryMap.size() > 0) {
                addDynamicDocumentElement(newRootElement, newFieldName, JournalUtil.DOCUMENT_TYPE_DOCUMENT,
                        JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY, JournalUtil.ELEMENT_INDEX_TYPE_NONE
                        , getInstanceId(), fileEntryMap);
            }

        }

    }

//    Todo: just for test purpose, remember to delete and replace with correct configurations ...

    protected boolean isRemote() {
        String username = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
                ConvertSettingConstants.PERSIAN_DATABASE_USERNAME, null);

        return username.equals("liferay");
    }

    private String getCleanResourceURL(String url) {

        if (Validator.isNull(url)) {
            return StringPool.BLANK;
        }

        int pos = url.indexOf(StringPool.QUESTION);
        int pos1 = url.indexOf(Liferay6DocumentConvert.LIFERAY_DOCUMENTS_URL_PREFIX);

        if (pos >= 0) {
            url = url.substring(0, pos);
        }

        if (pos1 > 0) {
            url = url.substring(pos1);
        }

        return url;
    }

    protected String getSmallImageURL(SourceJournalArticle sourceJournalArticle) {

        String smallImageURL = StringPool.BLANK;

        if (Validator.isNotNull(sourceJournalArticle.getSmallImageURL())) {
            smallImageURL = getLiferayFileLink(sourceJournalArticle.getSmallImageURL(), false);
        }

        return smallImageURL;
    }

    protected File getSmallImageFile(SourceJournalArticle sourceJournalArticle) throws SQLException, ClassNotFoundException {
        File smallImageFile = null;

        if (Validator.isNotNull(sourceJournalArticle.getSmallImageId())) {
            smallImageFile = getSmallImageFile(sourceJournalArticle.getSmallImageId());
        }

        return smallImageFile;
    }


    protected FileEntry getDefaultFileEntry(OrganizationMap organizationMap) throws PortalException {
        Group globalGroup = _groupLocalService.getCompanyGroup(organizationMap.getCompanyId());
        String fakeFileEntryUUID = _liferay6DocumentConvertConfiguration.fakeFileEntryUUID();
        FileEntry defaultFileEntry = null;
        try {
            defaultFileEntry = _dlAppService.getFileEntryByUuidAndGroupId(fakeFileEntryUUID, globalGroup.getGroupId());
        } catch (PortalException e) {
        }

        return defaultFileEntry;
    }

    protected ServiceContext getJournalArticleServiceContext(SourceJournalArticle sourceJournalArticle,
                                                             HttpServletRequest httpServletRequest) throws PortalException {

        ServiceContext journalServiceContext = getServiceContext(JournalArticle.class.getName(),
                httpServletRequest);
        long[] categoryIds = getDesCategoryIds(sourceJournalArticle.getCategoryIds());

        journalServiceContext.setAssetTagNames(sourceJournalArticle.getTagNames());
        journalServiceContext.setAssetCategoryIds(categoryIds);
        return journalServiceContext;

    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _liferay6Configuration =
                ConfigurableUtil.createConfigurable(
                        Liferay6Configuration.class,
                        properties);
        _liferay6JournalArticleConfiguration =
                ConfigurableUtil.createConfigurable(
                        Liferay6JournalArticleConfiguration.class,
                        properties);
        _liferay6DocumentConvertConfiguration =
                ConfigurableUtil.createConfigurable(
                        Liferay6DocumentConvertConfiguration.class,
                        properties);

    }

    public String getKey() {
        return KEY;
    }

    @Override
    public String getConfigurationMVCRenderCommand() {
        return null;
    }

    @Reference(unbind = "-")
    protected void setLiferay6FinderUtils(Liferay6FinderUtils liferay6FinderUtils) {
        _liferay6FinderUtils = liferay6FinderUtils;
        _liferay6Finder = liferay6FinderUtils.getFinder();
    }

    @Reference(unbind = "-")
    protected void setDocumentMapLocalService(DocumentMapLocalService documentMapLocalService) {
        _documentMapLocalService = documentMapLocalService;
    }


    @Reference(unbind = "-")
    protected void setJournalMapLocalService(JournalMapLocalService journalMapLocalService) {
        _journalMapLocalService = journalMapLocalService;
    }

    @Reference(unbind = "-")
    protected void setDdmStructureLocalService(DDMStructureLocalService ddmStructureLocalService) {
        _ddmStructureLocalService = ddmStructureLocalService;
    }

    @Reference(unbind = "-")
    protected void setGroupLocalService(GroupLocalService groupLocalService) {
        _groupLocalService = groupLocalService;
    }


    protected String _LANGUAGE_ID_FA = "fa_IR";
    private String _ELEMENT_TITLE_NAME = "Title";
    private String _ELEMENT_DESCRIPTION_NAME = "Description";

    @Reference
    protected DocumentMapLocalService _documentMapLocalService;

    @Reference
    protected JournalMapLocalService _journalMapLocalService;

    @Reference
    protected Liferay6FinderUtils _liferay6FinderUtils;

    private Liferay6Finder _liferay6Finder;

    @Reference
    protected DLAppService _dlAppService;

    @Reference
    protected DDMTemplateLocalService _ddmTemplateLocalService;

    @Reference
    protected DDMStructureLocalService _ddmStructureLocalService;

    @Reference
    protected ConvertSettingLocalService _convertSettingLocalService;

    @Reference
    protected ConvertProcessUtils
            _convertProcessUtils;

    @Reference
    protected ClassNameLocalService _classNameLocalService;

    @Reference
    protected LayoutPageTemplateEntryService _layoutPageTemplateEntryService;

    @Reference
    protected CategoryMapLocalService _categoryMapLocalService;

    @Reference
    protected GroupLocalService _groupLocalService;

    protected volatile Liferay6Configuration
            _liferay6Configuration;

    protected volatile Liferay6JournalArticleConfiguration _liferay6JournalArticleConfiguration;

    protected volatile Liferay6DocumentConvertConfiguration _liferay6DocumentConvertConfiguration;

    private static final Log _log = LogFactoryUtil.getLog(
            Liferay6BaseJournalConvert.class);

}
