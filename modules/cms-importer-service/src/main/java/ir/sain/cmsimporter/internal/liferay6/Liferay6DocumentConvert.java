package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component(
        immediate = true,
        configurationPid = {"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        property = {
                "cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + Liferay6DocumentConvert.KEY
        },
        service = ConvertProcess.class
)

public class Liferay6DocumentConvert extends BaseConvertProcess {

    public static final String KEY = "liferay6-document";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
        _organizationMap = organizationMap;
        _liferay6Finder = _liferay6FinderUtils.getFinder();

        _log.warn("organizationMap.getSrcURL() = " + organizationMap.getSrcURL());
        _log.warn("organizationMap.getTitle() = " + organizationMap.getTitle());

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                DocumentMap.class.getName(), httpServletRequest);

        ServiceContext dlFileEntryServiceContext = getServiceContext(
                DLFileEntry.class.getName(), httpServletRequest);

        ServiceContext dlFolderEntryServiceContext = getServiceContext(
                Folder.class.getName(), httpServletRequest);

        long sourceCompanyId = _liferay6Configuration.sourceCompanyId();

//      Convert all folders from source organization
        convertAllFolders("0", 0, sourceCompanyId, serviceContext, dlFolderEntryServiceContext);

//      Convert all files from source organization
        convertAllFiles(sourceCompanyId, serviceContext, dlFileEntryServiceContext);

    }

    private void convertAllFiles(long sourceCompanyId, ServiceContext serviceContext,
                                 ServiceContext dlFileEntryServiceContext)
            throws SQLException, ClassNotFoundException, PortalException, IOException {

        List<HashMap> allFileEntries = _liferay6Finder.findDlFileEntries(sourceCompanyId, _organizationMap.getSrcGroupId());

        _log.warn("Start : Number of files: "+allFileEntries.size());

        for (int i = 0; i < allFileEntries.size(); i++) {
            File file = null;
            DocumentMap folderDocumentMap = null;
            HashMap fileEntry = allFileEntries.get(i);
            long srcFileEntryId = (long) fileEntry.get("fileentryid");
            long srcFolderId = (long) fileEntry.get("folderid");
            String uuid = (String) fileEntry.get("uuid_");
            String srcName = (String) fileEntry.get("name");
            String srcDescription = (String) fileEntry.get("description");
            String srcTitle = (String) fileEntry.get("title");
            String srcMimetype = (String) fileEntry.get("mimetype");
            String srcExtension = (String) fileEntry.get("extension");
            String srcVersion = (String) fileEntry.get("version");

            DocumentMap documentMap = _documentMapLocalService.fetchFileDocumentMaps(_organizationMap.getSrcGroupId(),
                    String.valueOf(srcFileEntryId));

            String srcURL = getFileSrcURL(String.valueOf(srcFolderId), srcTitle);
            String srcURLWithUUID = getFileSrcURL(uuid);

            if (srcFolderId == 0) {
                file = _getFile(String.valueOf(sourceCompanyId), String.valueOf(_organizationMap.getSrcGroupId()), srcName, srcVersion);
            } else {
                file = _getFile(String.valueOf(sourceCompanyId), String.valueOf(srcFolderId), srcName, srcVersion);
            }

            if (srcFolderId != 0) {

                folderDocumentMap = _documentMapLocalService.fetchFolderDocumentMaps(_organizationMap.getSrcGroupId(),
                        String.valueOf(srcFolderId));

            }

            if (file != null && file.exists() && documentMap == null) {
                documentMap = _documentMapLocalService.addFileDocumentMap(_organizationMap.getDesGroupId(),
                        folderDocumentMap == null ? 0 : folderDocumentMap.getDesFolderId(),
                        _organizationMap.getSrcGroupId(),
                        String.valueOf(srcFolderId), String.valueOf(srcFileEntryId), srcName, srcTitle,
                        srcMimetype, srcExtension, srcDescription, srcURL, FileUtil.getBytes(file), 0,
                        serviceContext, dlFileEntryServiceContext);

//            Also add document map with UUID
                _documentMapLocalService.addFileDocumentMap(_organizationMap.getDesGroupId(),
                        folderDocumentMap == null ? 0 : folderDocumentMap.getDesFolderId(),
                        _organizationMap.getSrcGroupId(),
                        String.valueOf(srcFolderId), String.valueOf(srcFileEntryId) + UUID_POSIX, srcName, srcTitle,
                        srcMimetype, srcExtension, srcDescription, srcURLWithUUID, FileUtil.getBytes(file),
                        documentMap.getDesFileEntryId(), serviceContext, dlFileEntryServiceContext);
            } else if (documentMap != null) {
                _log.info("Document map already Exist for File name : " +
                        documentMap.getSrcName() + " With src Folder Id: " + documentMap.getSrcParentFolderId());
            }

        }

        _log.warn("Complete : Number of files: "+allFileEntries.size());

    }

    private void convertAllFolders(String srcParentFolderId,
                                   long desParentFolderId, long sourceCompanyId, ServiceContext serviceContext,
                                   ServiceContext dlFolderServiceContext) throws SQLException,
            ClassNotFoundException, PortalException {

        List<HashMap> allRootFolders = _liferay6Finder.findDlFolders(sourceCompanyId, _organizationMap.getSrcGroupId(),
                srcParentFolderId);

        for (int i = 0; i < allRootFolders.size(); i++) {

            HashMap hashMap = allRootFolders.get(i);

            long srcFolderId = (long) hashMap.get("folderid");
            String folderName = (String) hashMap.get("name");
            String description = (String) hashMap.get("description");

            DocumentMap documentMap = _documentMapLocalService.fetchFolderDocumentMaps(_organizationMap.getSrcGroupId(),
                    String.valueOf(srcFolderId));

            if (Validator.isNull(documentMap)) {

                documentMap = _documentMapLocalService.addFolderDocumentMap(_organizationMap.getDesGroupId(),
                        desParentFolderId, _organizationMap.getSrcGroupId(),
                        srcParentFolderId, String.valueOf(srcFolderId), folderName, description, folderName,
                        serviceContext, dlFolderServiceContext);


            } else {
                _log.info("Document map already Exist for Folder name : " +
                        documentMap.getSrcName() + " With src Folder Id: " + documentMap.getSrcFolderId());
            }

            convertAllFolders(String.valueOf(srcFolderId), documentMap.getDesFolderId(), sourceCompanyId, serviceContext,
                    dlFolderServiceContext);

        }

    }

    private ServiceContext getServiceContext(String className, HttpServletRequest httpServletRequest)
            throws PortalException {

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                className, httpServletRequest);

        serviceContext.setAddGuestPermissions(true);
        serviceContext.setAddGroupPermissions(true);

        return serviceContext;
    }


    private File _getFile(String companyId, String folderId, String filename, String version) {
        String filePath = _liferay6DocumentConvertConfiguration.sourceDocumentRootPath() + StringPool.SLASH + companyId +
                StringPool.SLASH + folderId + StringPool.SLASH + filename + StringPool.SLASH + version;
        File file = new File(filePath);

        if(file == null || !file.exists()){
            _log.error("File not found: "+filePath);
        }else {
            _log.warn("File was found: "+filePath+" with size: "+file.length());
        }

        return file;
    }

    private String getFileSrcURL(String folderId, String title) {
        String url = "/documents" + StringPool.SLASH + _organizationMap.getSrcGroupId() + StringPool.SLASH +
                folderId + StringPool.SLASH + title;
        _log.info("File url : https://" + _liferay6Configuration.sourcePortalDomain() + url);
        return url;
    }

    private String getFileSrcURL(String uuid) {
        String url = "/documents" + StringPool.SLASH + _organizationMap.getSrcGroupId() + StringPool.SLASH + uuid;
        _log.info("File url : https://" + _liferay6Configuration.sourcePortalDomain() + url);
        return url;
    }


    @Override
    public boolean isEnabled() {
        return true;
    }

    public String getKey() {
        return KEY;
    }

    @Override
    public String getConfigurationMVCRenderCommand() {
        return null;
    }

    @Activate
    @Modified
    protected void activate(Map<String, Object> properties) {
        _liferay6Configuration =
                ConfigurableUtil.createConfigurable(
                        Liferay6Configuration.class,
                        properties);
        _liferay6DocumentConvertConfiguration =
                ConfigurableUtil.createConfigurable(
                        Liferay6DocumentConvertConfiguration.class,
                        properties);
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

    public static final String UUID_POSIX = "-UUID";
    public static final String LIFERAY_DOCUMENTS_URL_PREFIX = "/documents";

//  Todo: replace with configuration

    protected OrganizationMap _organizationMap;

    protected Liferay6Finder _liferay6Finder;

    private static final Log _log = LogFactoryUtil.getLog(
            Liferay6DocumentConvert.class);

    @Reference
    protected SBUFinderUtils _sbuFinderUtils;

    @Reference
    protected Liferay6FinderUtils _liferay6FinderUtils;

    @Reference
    protected DocumentMapLocalService _documentMapLocalService;

    @Reference
    protected com.liferay.document.library.kernel.service.DLAppLocalService
            dlAppLocalService;

    protected volatile Liferay6Configuration
            _liferay6Configuration;

    protected volatile Liferay6DocumentConvertConfiguration
            _liferay6DocumentConvertConfiguration;

}
