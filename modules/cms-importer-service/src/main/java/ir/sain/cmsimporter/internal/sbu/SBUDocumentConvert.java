package ir.sain.cmsimporter.internal.sbu;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@Component(
        immediate = true,
        property = {
                "cms.importer.source.organization.key=" + SBUSourceOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + SBUDocumentConvert.KEY
        },
        service = ConvertProcess.class
)

public class SBUDocumentConvert extends BaseConvertProcess {

    public static final String KEY = "document";

    @Override
    protected void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
        _organizationMap = organizationMap;
        _sbuFinder = _sbuFinderUtils.getFinder();

        ServiceContext serviceContext = ServiceContextFactory.getInstance(
                DocumentMap.class.getName(), httpServletRequest);

        String[] allDoCTypeListIds = getAllDoCTypeListIds();

        System.out.println("allDoCTypeListIds = " + allDoCTypeListIds.length);

        String rootFolderName = _organizationMap.getSrcURL();
        rootFolderName = rootFolderName.replace('/', '_');
        DocumentMap documentMap = _documentMapLocalService.addOrFetchFolderDocumentMap(_organizationMap.getDesGroupId(),
                0, _organizationMap.getSrcGroupId(), null, null, rootFolderName, "Root Folder", rootFolderName, serviceContext, serviceContext);


        for (int i = 0; i < allDoCTypeListIds.length; i++) {
            String listId = allDoCTypeListIds[i];
            //Todo  remove comment to final convert
//            System.out.println("before convert photo gallery files");
//           if (!listId.equals("1295E529-36C5-4E36-9524-7EAD613A02AB")){
//                continue;
//            }
            convertAllFolders(listId, "", getRootFolderId(), "", documentMap.getDesFolderId(), serviceContext);
//            System.out.println("convert photo gallery files");
//            convertPhotoGalleryFiles(serviceContext, listId);
            convertAllFiles(serviceContext, listId);
        }
    }

    private void convertAllFiles(ServiceContext serviceContext, String listId) throws SQLException, ClassNotFoundException, PortalException {
        int total = _sbuFinder.countAllDocsByL_P_D_T(listId, "", "", _SBU_DOC_KNOWN_EXT, _TYPE_FILE);
        System.out.println("total = " + total);
        if (_log.isInfoEnabled()) {
            _log.info("Converting files in list with id :  = " + listId + " Total Files are : " + total);
        }

//        if (total > 200) return;

        for (int i = 0; i < total; i += _DEFAULT_DELTA) {

            int start = i-1;
            if (i == 0){
                start = i;
            }

            System.out.println("before get files");
            List<HashMap> allFiles = _sbuFinder.findAllDocsByL_P_D_T(listId, "", "", _TYPE_FILE,
                    _SBU_DOC_KNOWN_EXT, "ad.TimeCreated", start, _DEFAULT_DELTA);
            System.out.println("after get files");
            for (int j = 0; j < allFiles.size(); j++) {
                HashMap doc = allFiles.get(j);
                byte[] fileBytes = (byte[]) doc.get("content");
                String parentFolderId = (String) doc.get("ParentId");
                String srcFileId = (String) doc.get("Id");
                String fileName = (String) doc.get("LeafName");
                String srcUrl = SLASH + (String) doc.get("DirName") + SLASH + fileName;

                System.out.println("fileName = " + fileName);

                if (Validator.isNotNull(fileBytes)) {
                    DocumentMap documentMap = _documentMapLocalService.fetchFolderDocumentMaps(_organizationMap.getSrcGroupId(),
                            parentFolderId);


                    if (Validator.isNotNull(documentMap)) {
                        if (_log.isInfoEnabled()) {
                            _log.info(i + "- Converting file with name :  = " + fileName + " and File ID : " + srcFileId + " and Folder ID : " + parentFolderId);
                        }

                        System.out.println("srcFileId = " + srcFileId);

                        _documentMapLocalService.addFileDocumentMap(_organizationMap.getDesGroupId(), documentMap.getDesFolderId(),
                                _organizationMap.getSrcGroupId(),
                                parentFolderId, srcFileId, fileName, "", srcUrl, fileBytes, serviceContext);
                    } else {
                        if (_log.isInfoEnabled()) {
                            _log.info(i + "- SKIP file with name :  = " + fileName + " and File ID : " + srcFileId + " and Folder ID : " + parentFolderId);
                        }
                    }
                }

            }

        }
    }

    private void convertPhotoGalleryFiles(ServiceContext serviceContext, String listId) throws SQLException, ClassNotFoundException, PortalException {
//        int total = _sbuFinder.countAllDocsByL_P_D_T_DIRECTORYNAME(listId, "", "PhotoGallery", _SBU_DOC_KNOWN_EXT, _TYPE_FILE);
//        if (_log.isInfoEnabled()) {
//            _log.info("Converting files in list with id :  = " + listId + " Total Files are : " + total);
//        }

//        if (total > 1) return;
//        int count = total - 50;

        for (int i = 0; i < 100; i+=20) {
            List<HashMap> allFiles = _sbuFinder.findAllDocsByL_P_D_T_DIRECTORYNAME(listId, "", "PhotoGallery", _TYPE_FILE,
                    _SBU_DOC_KNOWN_EXT, "ad.ParentId", i, 20);
            for (int j = 0; j < allFiles.size(); j++) {
                HashMap doc = allFiles.get(j);
                byte[] fileBytes = (byte[]) doc.get("content");
                String parentFolderId = (String) doc.get("ParentId");

//                int countFolderFile = _sbuFinder.countAllDocsByL_P_D_T_DIRECTORYNAME(listId, parentFolderId, "PhotoGallery", _SBU_DOC_KNOWN_EXT, _TYPE_FILE);
                String dirName = (String) doc.get("DirName");

//                System.out.println("countFolderFile = " + countFolderFile);
//                if (countFolderFile > 10){
//                    continue;
//                }

                String srcFileId = (String) doc.get("Id");
                String fileName = (String) doc.get("LeafName");
                String srcUrl = SLASH + dirName + SLASH + fileName;
                System.out.println("srcUrl = " + srcUrl);

                if (Validator.isNotNull(fileBytes)) {
                    DocumentMap documentMap = _documentMapLocalService.fetchFolderDocumentMaps(_organizationMap.getSrcGroupId(),
                            parentFolderId);

                    System.out.println("fetch document map");

                    long desFolderId = ROOT_FOLDER_ID;
                    if (Validator.isNotNull(documentMap)){
                        desFolderId = documentMap.getDesFolderId();
                    }

                    _documentMapLocalService.addFileDocumentMap(_organizationMap.getDesGroupId(), desFolderId,
                            _organizationMap.getSrcGroupId(),
                            parentFolderId, srcFileId, fileName, "", srcUrl, fileBytes, serviceContext);
                    System.err.println("convert one file");
                    /*if (Validator.isNotNull(documentMap)) {
                        if (_log.isInfoEnabled()) {
                            _log.info(i + "- Converting file with name :  = " + fileName + " and File ID : " + srcFileId + " and Folder ID : " + parentFolderId);
                        }
                        try {

                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }

                    } else {
                        if (_log.isInfoEnabled()) {
                            _log.info(i + "- SKIP file with name :  = " + fileName + " and File ID : " + srcFileId + " and Folder ID : " + parentFolderId);
                        }
                    }*/
                }
            }

        }
    }


    private void convertAllFolders(String listId, String srcParentFolderId, String srcFolderId, String folderName,
                                   long desParentFolderId, ServiceContext serviceContext) throws SQLException,
            ClassNotFoundException, PortalException {
//        Exclude hidden folders
        if (folderName.startsWith(StringPool.UNDERLINE)) {
            return;
        }

        DocumentMap documentMap = _documentMapLocalService.fetchFolderDocumentMaps(_organizationMap.getSrcGroupId(), srcFolderId);
        List<HashMap> allChildFolders = _sbuFinder.findAllDocsByL_P_D_T(listId, srcFolderId, "", _TYPE_FOLDER,
                null, StringPool.BLANK, QueryUtil.ALL_POS, QueryUtil.ALL_POS);

        System.out.println("allChildFolders.size() = " + allChildFolders.size());
        if (Validator.isNotNull(folderName) && Validator.isNull(documentMap)) {


            String title = null;
            List<HashMap> hashMapList = _sbuFinder.getUserDataDocument(srcFolderId);
            if (hashMapList.size() == 1){
                title = (String) hashMapList.get(0).get("nvarchar14");
                if (title == null || title.length() == 0){
                    title = (String) hashMapList.get(0).get("nvarchar7");
                }
                if (title == null || title.length() == 0){
                    title = "no-name";
                }
            }

            documentMap = _documentMapLocalService.addFolderDocumentMap(_organizationMap.getDesGroupId(),
                    desParentFolderId, _organizationMap.getSrcGroupId(),
                    srcParentFolderId, srcFolderId, folderName, "", title, serviceContext,serviceContext);
            System.err.println("convert one folder");
        }
        if (Validator.isNotNull(allChildFolders) && allChildFolders.size() > 0) {
            for (int i = 0; i < allChildFolders.size(); i++) {
                HashMap hashMap = allChildFolders.get(i);
                String selFolderId = (String) hashMap.get("Id");
                String selFolderName = (String) hashMap.get("LeafName");
                long parentFolderId = Validator.isNull(folderName) ? desParentFolderId : documentMap.getDesFolderId();
                convertAllFolders(listId, srcFolderId, selFolderId, selFolderName, parentFolderId, serviceContext);
            }
        }
    }

    private String[] getAllDoCTypeListIds() throws SQLException, ClassNotFoundException {
        List<HashMap> hashMapList = _sbuFinder.findAllListsByW_F(_organizationMap.getSrcGroupId(), getFeatureIds());
        String[] results = new String[]{};
        for (int i = 0; i < hashMapList.size(); i++) {
            HashMap hashMap = hashMapList.get(i);
            String listId = (String) hashMap.get("tp_ID");
            System.out.println("listId = " + listId);
            results = ArrayUtil.append(results, listId);
        }
        return results;
    }

    private String getRootFolderId() throws SQLException, ClassNotFoundException {
        String rootFolderId = StringPool.BLANK;
//        List<HashMap> hashMapList = _sbuFinder.findAllDocsByL_P_D_T("", "",
//                "", _TYPE_ROOT_FOLDER, null, StringPool.BLANK, 0, 1);

        List<HashMap> hashMapList = _sbuFinder.getRootWebId(_organizationMap.getSrcGroupId());

        if (hashMapList.size() == 1) {
            rootFolderId = (String) hashMapList.get(0).get("Id");
            System.out.println("rootFolderId = " + rootFolderId);
        }else{
            System.err.println("more than one root folder");
        }

        return rootFolderId;
    }

    /*private String[] getFileExtensions(){
        String fileExtensions = _convertSettingLocalService.getSetting(ConvertSettingConstants.DOCUMENT_SETTING, ConvertSettingConstants.DOCUMENT_FILE_EXTENSIONS);
        return StringUtil.split(fileExtensions);
    }*/

    private String[] getFeatureIds(){
        String featureIds = _convertSettingLocalService.getSetting(ConvertSettingConstants.DOCUMENT_SETTING, ConvertSettingConstants.DOCUMENT_FEATURE_IDS, defaultFeatureIds);
        if (featureIds.contains(",")){
            return StringUtil.split(featureIds, ',');
        }
        System.err.println("I'm sorry ....");
        return StringUtil.split(featureIds, "\n");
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

    private int _DEFAULT_DELTA = 100;
    private long ROOT_FOLDER_ID = 0;

    private String _SBU_DOC_ROOT_FOLDER_PARENT_FOLDER_ID = "00000000-0000-0000-0000-000000000000";

    private String _TYPE_FILE = "0";
    private String _TYPE_FOLDER = "1";
    private String _TYPE_ROOT_FOLDER = "2";
    private final String SLASH = "/";

    private String[] _SBU_DOC_FEATURE_IDS = new String[]{
            "00BFEA71-52D4-45B3-B544-B1C71B620109",
            "00BFEA71-E717-4E80-AA17-D0C71B360101",
            "4BCCCD62-DCAF-46DC-A7D4-E38277EF33F4",
            "00BFEA71-DE22-43B2-A848-C05709900100", // for news
    };

    private String defaultFeatureIds = "00BFEA71-52D4-45B3-B544-B1C71B620109,00BFEA71-E717-4E80-AA17-D0C71B360101,4BCCCD62-DCAF-46DC-A7D4-E38277EF33F4,00BFEA71-DE22-43B2-A848-C05709900100,CF69FF4D-BCCB-461F-A0A0-1602EAF0653B,39141E7D-6924-4A80-BEFA-65D328FAB603,513413AA-2423-4238-9C32-757BBF6FFFD8,1295E529-36C5-4E36-9524-7EAD613A02AB";

    private String[] _SBU_DOC_KNOWN_EXT = new String[]{"jpg", "pdf", "png", "docx", "doc", "swf", "gif", "bmp", "xlsx",
            "rar", "jpeg", "pptx", "zip", "mp3", "xls", "mp4", "flv", "tif", "TTF", "psd", "ppt", "wmv", "ppsx", "xlsm",
            "apk", "pdb", "stp", "svg", "tiff", "avi", "mpg", "m4a", "3gp", "mov", "wma", "exe"};

    private OrganizationMap _organizationMap;

    private SBUFinder _sbuFinder;

    private static final Log _log = LogFactoryUtil.getLog(
            SBUDocumentConvert.class);

    @Reference
    SBUFinderUtils _sbuFinderUtils;

    @Reference
    DocumentMapLocalService _documentMapLocalService;

    @Reference
    ConvertSettingLocalService _convertSettingLocalService;

}
