/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package ir.sain.cmsimporter.internal.kntu;

import com.liferay.document.library.kernel.exception.DuplicateFileEntryException;
import com.liferay.document.library.kernel.exception.NoSuchFolderException;
import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.*;

import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.KNTUFinder;
import ir.sain.cmsimporter.finders.KNTUFinderUtils;
import ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.jalaliCalendar.DateConverter;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import java.time.LocalDate;
import java.time.ZoneId;

import java.util.*;

import javax.servlet.http.HttpServletRequest;

import net.htmlparser.jericho.*;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
        configurationPid = {
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration",
        },
        immediate = true,
        property = {
                "cms.importer.source.organization.key=" + KNTUSourceOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + KNTUBaseJournalConvert.KEY
        },
        service = ConvertProcess.class
)
public class KNTUBaseJournalConvert extends Liferay6BaseJournalConvert {

    public static final String KEY = "kntu-journal";

    @Override
    protected void doConvert(
            OrganizationMap organizationMap,
            HttpServletRequest httpServletRequest)
            throws Exception {

        System.out.println(
                "Run " +
                        this.getClass(
                        ).getName());


        System.out.println("dorsaJourfdfdfdnalArticleConvertConfiguration = " + _dorsaJournalArticleConvertConfiguration.dorsaNewsTemplateId());
        System.out.println("dorsaJournalArticleConvertConfiguration = " + _dorsaJournalArticleConvertConfiguration.dorsaNewsStructureId());

        KNTUFinder finder = kntuFinderUtils.getFinder();

        _dlFolderServiceContext = _getServiceContext(
                Folder.class.getName(), httpServletRequest);

        _dlFileServiceContext = _getServiceContext(
                DLFileEntry.class.getName(), httpServletRequest);

        _organizationMap = organizationMap;

        _rootFilePaths = ArrayUtil.append(_rootFilePaths, _dorsaJournalArticleConvertConfiguration.dorsaDataPath());
        _rootFilePaths = ArrayUtil.append(_rootFilePaths, _dorsaJournalArticleConvertConfiguration.dorsaUserProfilePath());

//        _convertNews(finder, organizationMap);
        _convertDorsaNews(finder, organizationMap);

    }

    @Override
    protected String getJournalKey() {
        return KNTUSourceOrganizationService.JOURNAL_KEY;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _log.warn(
                this.getClass().getName()+ " has been Activated " +
                        "successfully");
        _dorsaJournalArticleConvertConfiguration =
                ConfigurableUtil.createConfigurable(
                        DorsaJournalArticleConvertConfiguration.class, properties);

        super.activate(properties);
    }


    @Reference
    protected com.liferay.document.library.kernel.service.DLAppLocalService
            dlAppLocalService;

    @Reference
    protected KNTUFinderUtils kntuFinderUtils;

    private Folder _addOrGetFolder(
            long groupId, long parentFolderId, String name, String description,
            ServiceContext serviceContext)
            throws PortalException {

        Folder folder = null;

        try {
            folder = dlAppLocalService.getFolder(groupId, parentFolderId, name);
        } catch (NoSuchFolderException noSuchFolderException) {
            folder = dlAppLocalService.addFolder(
                    serviceContext.getUserId(), groupId, parentFolderId, name,
                    description, serviceContext);
        }

        return folder;
    }

    private void _convertNews(
            KNTUFinder finder, OrganizationMap organizationMap)
            throws ClassNotFoundException, SQLException, PortalException {


        DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
                _dorsaJournalArticleConvertConfiguration.newsStructureId());
        DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
                _dorsaJournalArticleConvertConfiguration.newsTemplateId());


        Document document = SAXReaderUtil.createDocument();

        com.liferay.portal.kernel.xml.Element newRootElement = JournalUtil.getRootElement(
                document, XMLLUtil.getAvailableLocals(LanguageUtil.getAvailableLocales().toArray(new Locale[0])));


        System.out.println("newRootElement.getStringValue() = " + newRootElement.asXML());


        List<HashMap> news = finder.findNewsBySubId(
                organizationMap.getSrcOrganizationId());

        for (HashMap hashMap : news) {
            String titr = (String) hashMap.get("titr");
            String comment = (String) hashMap.get("comment");
            String summery = (String) hashMap.get("summery");
            String etoolsfile = (String) hashMap.get("etoolsfile");
            String etoolsfile1 = (String) hashMap.get("etoolsfile1");
            String etoolsfile2 = (String) hashMap.get("etoolsfile2");
            String secondTitr = (String) hashMap.get("secondtitr");
            String newsGroupName = (String) hashMap.get("name");
            String date1 = (String) hashMap.get("date1");
            String date2 = (String) hashMap.get("date2");

            comment = _replaceOldLinks(comment);

            Date createDate = _parseJalaliDate(date1, new Date());
            Date modifiedDate = _parseJalaliDate(date2, createDate);





            break;







        }


        _log.info("Finish "+ this.getClass().getName());

    }


    private void _convertDorsaNews(
            KNTUFinder finder, OrganizationMap organizationMap)
            throws ClassNotFoundException, SQLException, PortalException, IOException {


        System.out.println("kntuJournalArticleConvertConfiguration.newsStructureId() = " + _dorsaJournalArticleConvertConfiguration.dorsaNewsStructureId());

        DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
                _dorsaJournalArticleConvertConfiguration.dorsaNewsStructureId());
        DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
                _dorsaJournalArticleConvertConfiguration.dorsaNewsTemplateId());


        Document document = SAXReaderUtil.createDocument();

        com.liferay.portal.kernel.xml.Element newRootElement = JournalUtil.getRootElement(
                document, XMLLUtil.getAvailableLocals(LanguageUtil.getAvailableLocales().toArray(new Locale[0])));


        System.out.println("newRootElement.getStringValue() = " + newRootElement.asXML());


        List<HashMap> news = finder.findDorsaNewsBySubId(
                organizationMap.getSrcOrganizationId());

        for (HashMap hashMap : news) {
            String titr = (String) hashMap.get("titr");
            int code = (Integer) hashMap.get("code");
            String comment = (String) hashMap.get("comment");
            String summery = (String) hashMap.get("summery");
            String etoolsfile = (String) hashMap.get("etoolsfile");
            String etoolsfile1 = (String) hashMap.get("etoolsfile1");
            String etoolsfile2 = (String) hashMap.get("etoolsfile2");
            String secondTitr = (String) hashMap.get("secondtitr");
            String newsGroupName = (String) hashMap.get("name");
            String date1 = (String) hashMap.get("dateentry");
            String date2 = (String) hashMap.get("date2");

//            comment = _replaceOldLinks(comment);

            Date createDate = _parseJalaliDate(date1, new Date());
            Date modifiedDate = _parseJalaliDate(date2, createDate);


            System.out.println("codef = " + code);
            System.out.println("titr = " + titr);
//            System.out.println("comment = " + comment);

            if (Validator.isNotNull(etoolsfile)) {
                FileEntry fileEntry = _getFileEntry(etoolsfile);
            }




//            break;







        }


        _log.info("Finish "+ this.getClass().getName());

    }

    private Date _parseJalaliDate(String date,Date defaultDate) {

        if (Validator.isNull(date)) {
            return defaultDate;
        }

        date = date.trim();

        try {
            DateConverter dateConverter = new DateConverter();

            String[] dateParts = date.split(StringPool.SLASH);
            int year = Integer.parseInt(dateParts[0]);
            int month = Integer.parseInt(dateParts[1]);
            int day = Integer.parseInt(dateParts[2]);

            LocalDate localDate = dateConverter.jalaliToGregorian(year, month, day);

            return Date.from(
                    localDate.atStartOfDay(
                            ZoneId.systemDefault()
                    ).toInstant());
        } catch (Exception exception) {
            _log.error("Error in parse date string: "+ exception.getMessage());
            return defaultDate;
        }
    }

    private String _replaceOldLinks(String xml) {
        if (xml == null) {
            return null;
        }


        Source source = new Source(xml);

        OutputDocument outputDocument = new OutputDocument(source);
        List<Element> elements = source.getAllElements();

        try {
            for (Element element : elements) {
                String name1 = element.getName();

                if (name1.equals(HTMLElementName.IMG)) {
                    StartTag startTag = element.getStartTag();

                    Attributes attributes = startTag.getAttributes();

                    Attribute srcAttribute = attributes.get("src");

                    String src = srcAttribute.getValue();

                    _log.warn("HTML img Tage found: " + src);

                    String desUrl = _storeFileAndGetURL(src);

                    if (src.equals(desUrl)) {
                        continue;
                    }

                    StringBuilder builder = new StringBuilder();

                    builder.append(
                            "<img"
                    ).append(
                            " "
                    ).append(
                            "src=\""
                    ).append(
                            desUrl
                    ).append(
                            "\""
                    );

                    for (Attribute attribute : attributes) {
                        String name = attribute.getName();

                        if (name.equals("src")) {
                            continue;
                        }

                        builder.append(" ");
                        builder.append(attribute);
                    }

                    builder.append("/>");

                    outputDocument.replace(startTag, builder);
                } else {
                    String elementName = element.getName();

                    if (elementName.equals(HTMLElementName.A)) {
                        StartTag startTag = element.getStartTag();

                        Attributes attributes = startTag.getAttributes();

                        Attribute srcAttribute = attributes.get("href");

                        if ((srcAttribute != null) &&
                                (srcAttribute.getValue() != null)) {

                            String src = srcAttribute.getValue();

                            _log.warn("HTML a Tage found: " + src);

                            String desUrl = _storeFileAndGetURL(src);

                            if (src.equals(desUrl)) {
                                continue;
                            }

                            StringBuilder builder = new StringBuilder();

                            builder.append(
                                    "<a"
                            ).append(
                                    " "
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

                            builder.append(">");

                            outputDocument.replace(startTag, builder);
                        } else {
                            _log.error("Invalid A tag ");
                        }
                    }
                }
            }
        } catch (Exception exception) {
            _log.error(exception);
        }

        return outputDocument.toString();
    }

    private Folder _storeAndGetFolder(
            long desParentFolderId, String filePath,
            OrganizationMap organizationMap)
            throws PortalException {

        Folder folder = null;

        _log.info("Add folders for "+ filePath);

        if (filePath.startsWith(StringPool.DOUBLE_PERIOD)) {
            filePath = StringUtil.replaceFirst(filePath, StringPool.DOUBLE_PERIOD, StringPool.BLANK);
        }

        if (filePath.startsWith(StringPool.PERIOD)) {
            filePath = StringUtil.replaceFirst(filePath, StringPool.PERIOD, StringPool.BLANK);
        }

        if (filePath.startsWith(StringPool.SLASH)) {
            filePath = StringUtil.replaceFirst(filePath, StringPool.SLASH, StringPool.BLANK);
        }



        String[] filePathParts = filePath.split(StringPool.SLASH);

        for (int i = 0; i < (filePathParts.length - 1); i++) {
            String filePathPart = filePathParts[i];

            folder = _addOrGetFolder(
                    organizationMap.getDesGroupId(), desParentFolderId,
                    filePathPart, filePathPart, _dlFolderServiceContext);

            desParentFolderId = folder.getFolderId();
        }

        return folder;
    }

    private String _storeFileAndGetURL(String fileName) throws PortalException, IOException {
        if (Validator.isNull(fileName)) {
            return null;
        }

        String previewURL = fileName;

        FileEntry fileEntry = _getFileEntry(fileName);

        if (StringUtil.indexOfAny(fileName, _DORSA_FILE_PREFIXES) >= 0) {
            _log.info("Is dorsa file present");

            if (fileEntry != null) {

                previewURL = DLURLHelperUtil.getDownloadURL(
                        fileEntry, fileEntry.getLatestFileVersion(), null,
                        StringPool.BLANK, false, false);

            }else{
                _log.warn("File Entry does not found: " + fileName);
            }

            _log.info("Final previewURL = " + previewURL);

        }

        return previewURL;
    }


    private FileEntry _getFileEntry(String fileName) throws PortalException, IOException {
        Folder folder = _storeAndGetFolder(0, fileName, _organizationMap);
        String title = FileUtil.getShortFileName(fileName);
        String mimeType = MimeTypesUtil.getContentType(fileName);

        File file = _getFile(fileName);

        FileEntry fileEntry = null;

        if (file != null &&
                file.exists()) {

            _log.info("File exist with path " + file.getAbsolutePath());

            fileEntry = _addFileEntry(
                    _organizationMap.getDesGroupId(), folder.getFolderId(), mimeType, title,
                    FileUtil.getBytes(file), _dlFileServiceContext);


        }else{
            _log.warn("Actual File does not exist: " + fileName);
        }

        return fileEntry;

    }


    private FileEntry _addFileEntry(
            long groupId, long parentFolderId, String mimeType,
            String fileName,
            byte[] byteArray, ServiceContext serviceContext)
            throws PortalException {

        FileEntry fileEntry = null;

        try {
            fileEntry = dlAppLocalService.addFileEntry(
                    serviceContext.getUserId(), groupId, parentFolderId,
                    fileName, mimeType,
                    byteArray, serviceContext);

        } catch (DuplicateFileEntryException duplicateFileEntryException) {
            try {
                fileEntry = DLAppLocalServiceUtil.getFileEntry(
                        groupId, parentFolderId,
                        fileName);
            } catch (PortalException portalException) {
                throw new RuntimeException(portalException);
            }
        }

        return fileEntry;
    }


    private ServiceContext _getServiceContext(
            String className, HttpServletRequest httpServletRequest)
            throws PortalException {

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                className, httpServletRequest);

        serviceContext.setAddGroupPermissions(true);
        serviceContext.setAddGuestPermissions(true);

        return serviceContext;
    }

    private File _getFile(String fileName) {

        if (Validator.isNull(fileName)) {
            return null;
        }

        if (!fileName.startsWith(StringPool.SLASH)) {
            fileName = StringPool.SLASH + fileName;
        }

        File file = null;

        for (int i = 0; i < _rootFilePaths.length; i++) {
            String rootFilePath = _rootFilePaths[i];
            file = new File(rootFilePath, fileName);
            if (file.exists()) {
                return file;
            }
        }

        return file;
    }

    private static final String[] _DORSA_FILE_PREFIXES = {"/DorsaPax/"};

    private static final Log _log = LogFactoryUtil.getLog(
            KNTUBaseJournalConvert.class);


    private ServiceContext _dlFolderServiceContext;
    private ServiceContext _dlFileServiceContext;
    private OrganizationMap _organizationMap;

    @Reference
    private CustomSQL _customSQL;

    private volatile DorsaJournalArticleConvertConfiguration
            _dorsaJournalArticleConvertConfiguration;


    private  String[] _rootFilePaths =new String[]{
    };


}
