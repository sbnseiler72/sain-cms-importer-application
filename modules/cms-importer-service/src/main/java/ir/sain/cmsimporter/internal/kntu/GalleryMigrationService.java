package ir.sain.cmsimporter.internal.kntu;

import com.liferay.document.library.kernel.exception.NoSuchFileEntryException;
import com.liferay.document.library.kernel.exception.NoSuchFolderException;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.jdbc.DataAccess;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.List;
import java.util.ArrayList;

/**
 * Gallery Migration Service
 *
 * This service migrates gallery data from SQL Server tables to Liferay Document Library.
 * It preserves the hierarchical structure, metadata, and file organization.
 *
 * @author Your Name
 */
@Component(
        immediate = true,
        property = {
                "gallery.migration.executor=true"
        },
        service = GalleryMigrationService.class
)
public class GalleryMigrationService {

    private static final Log _log = LogFactoryUtil.getLog(GalleryMigrationService.class);

    /**
     * Main migration method
     *
     * @param groupId Liferay site group ID
     * @param userId Liferay user ID
     * @param subId Filter by Sub ID (typically '1')
     * @param filesPath Path to gallery files on disk
     * @return Number of items migrated
     */
    public int migrateGalleryData(long groupId, long userId, String subId,Connection con, String filesPath) {
        _log.info("Starting migration process for gallery data with subId: " + subId);

        int totalMigrated = 0;
//        Connection con = null;

        try {
            // Centralized connection management - only open connection here
//            con = DataAccess.getConnection();

            ServiceContext serviceContext = new ServiceContext();
            serviceContext.setAddGuestPermissions(true);
            serviceContext.setAddGroupPermissions(true);

            // Step 1: Create gallery folders and track them
            Map<Long, Folder> galleryFolders = createGalleryFolders(con, groupId, userId, serviceContext);

            // Step 2: Create group folders under each gallery
            Map<Long, Folder> groupFolders = createGroupFolders(con, groupId, userId, galleryFolders, serviceContext);

            // Step 3: Migrate items
//            totalMigrated = migrateItems(con, groupId, userId, subId, filesPath, groupFolders, serviceContext);

            _log.info("Migration completed successfully. Total items migrated: " + totalMigrated);

        } catch (Exception e) {
            _log.error("Error during gallery migration: " + e.getMessage(), e);
        } finally {
            // Only close connection here, not in other methods
            DataAccess.cleanUp(con);
        }

        return totalMigrated;
    }

    /**
     * Creates top-level gallery folders
     */
    private Map<Long, Folder> createGalleryFolders(Connection con, long groupId, long userId,
                                                   ServiceContext serviceContext) throws SQLException, PortalException {

        _log.info("Creating gallery folders...");
        Map<Long, Folder> galleryFolders = new HashMap<>();

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = con.prepareStatement("SELECT ID, Title, Description FROM GLY_Gallery WHERE IsActive = 1");
            rs = ps.executeQuery();

            while (rs.next()) {
                long galleryId = rs.getLong("ID");
                String title = rs.getString("Title");
                String description = rs.getString("Description");

                if (Validator.isNull(title)) {
                    title = "Gallery " + galleryId;
                }

                if (Validator.isNull(description)) {
                    description = StringPool.BLANK;
                }

                _log.info("Creating gallery folder: " + title);

                try {
                    // Check if folder already exists
                    Folder folder = DLAppLocalServiceUtil.getFolder(
                            groupId,
                            DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
                            title);

                    galleryFolders.put(galleryId, folder);
                    _log.info("Gallery folder already exists: " + title);

                } catch (NoSuchFolderException nsfe) {
                    // Create new folder
                    Folder folder = DLAppLocalServiceUtil.addFolder(
                            userId,
                            groupId,
                            DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
                            title,
                            description,
                            serviceContext
                    );

                    galleryFolders.put(galleryId, folder);
                    _log.info("Created gallery folder: " + title);
                }
            }
        } finally {
            // Only clean up statement and result set, not connection
            DataAccess.cleanUp(ps, rs);
        }

        return galleryFolders;
    }

    /**
     * Creates group folders under each gallery, handling hierarchical structure
     */
    private Map<Long, Folder> createGroupFolders(Connection con, long groupId, long userId,
                                                 Map<Long, Folder> galleryFolders, ServiceContext serviceContext) throws SQLException, PortalException {

        _log.info("Creating group folders with hierarchical structure...");
        Map<Long, Folder> groupFolders = new HashMap<>();

        // First, identify all root groups (those directly under galleries)
        Map<Long, GroupInfo> allGroups = getAllGroups(con);

        // Process hierarchy to ensure proper parent-child relationships
        processGroupHierarchy(allGroups);

//        for (GroupInfo group : allGroups.values()) {
//            // If this group has a parent, ensure the parent has a galleryId
//            if (group.parentGroupId > 0) {
//                GroupInfo parentGroup = allGroups.get(group.parentGroupId);
//                if (parentGroup != null && parentGroup.galleryId == 0) {
//                    // Parent has no gallery, inherit from child
//                    parentGroup.galleryId = group.galleryId;
//                }
//            }
//        }

        _log.info("Group hierarchy:");
        for (GroupInfo group : allGroups.values()) {
            _log.info("Group ID: " + group.id +
                    ", Title: " + group.title +
                    ", ParentID: " + group.parentGroupId +
                    ", GalleryID: " + group.galleryId);
        }

        // For each gallery, create its group hierarchy
        for (Map.Entry<Long, Folder> galleryEntry : galleryFolders.entrySet()) {
            long galleryId = galleryEntry.getKey();
            Folder galleryFolder = galleryEntry.getValue();

            _log.info("Creating group hierarchy for gallery ID: " + galleryId);

            // Get root groups for this gallery
            for (GroupInfo groupInfo : allGroups.values()) {
                if (groupInfo.galleryId == galleryId && groupInfo.parentGroupId == 0) {
                    // This is a root group for this gallery
                    createGroupHierarchy(con, groupId, userId, galleryFolder, groupInfo,
                            allGroups, groupFolders, serviceContext);
                }
            }
        }

        return groupFolders;
    }

    /**
     * Recursively creates a group and all its children
     */
    private void createGroupHierarchy(Connection con, long groupId, long userId, Folder parentFolder,
                                      GroupInfo groupInfo, Map<Long, GroupInfo> allGroups, Map<Long, Folder> groupFolders,
                                      ServiceContext serviceContext) throws PortalException {

        String title = sanitizeFolderName(groupInfo.title);

        String description = groupInfo.description;
        long groupInfoId = groupInfo.id;

        if (Validator.isNull(title)) {
            title = "Group " + groupInfoId;
        }

        if (Validator.isNull(description)) {
            description = StringPool.BLANK;
        }

        _log.info("Creating group folder: " + title + " under parent folder: " + parentFolder.getName());

        Folder groupFolder;
        try {
            // Check if folder already exists
            groupFolder = DLAppLocalServiceUtil.getFolder(
                    groupId,
                    parentFolder.getFolderId(),
                    title);

            _log.info("Group folder already exists: " + title);

        } catch (NoSuchFolderException nsfe) {
            // Create new folder
            groupFolder = DLAppLocalServiceUtil.addFolder(
                    userId,
                    groupId,
                    parentFolder.getFolderId(),
                    title,
                    description,
                    serviceContext
            );

            _log.info("Created group folder: " + title);
        }

        // Store in our map
        groupFolders.put(groupInfoId, groupFolder);

        // Recursively create child groups
        for (GroupInfo childInfo : allGroups.values()) {
            if (childInfo.parentGroupId == groupInfoId) {
                createGroupHierarchy(con, groupId, userId, groupFolder, childInfo,
                        allGroups, groupFolders, serviceContext);
            }
        }
    }


    /**
     * Sanitize folder name to comply with Liferay DL folder naming requirements
     */
    private String sanitizeFolderName(String folderName) {
        if (Validator.isNull(folderName)) {
            return "Unnamed Folder";
        }

        // Replace characters that might cause issues
        String sanitized = folderName
                .replace('\\', '_')
                .replace('/', '_')
                .replace(':', '_')
                .replace('*', '_')
                .replace('?', '_')
                .replace('"', '_')
                .replace('<', '_')
                .replace('>', '_')
                .replace('|', '_')
                .trim();

        // Ensure it's not just spaces or just "picture" which seems to be a reserved word
        if (sanitized.isEmpty() || sanitized.equalsIgnoreCase("picture")) {
            sanitized = "folder_" + sanitized;
        }

        return sanitized;
    }

    /**
     * Gets all groups with their parent relationships
     */
    private Map<Long, GroupInfo> getAllGroups(Connection con) throws SQLException {
        Map<Long, GroupInfo> groups = new HashMap<>();

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // Updated with correct column names from your table structure
            ps = con.prepareStatement(
                    "SELECT gr.ID, gr.ParentID, gr.Title, gr.Description, " +
                            "gr.SortOrder, gr.IsActive " +
                            "FROM GLY_Group gr " +
                            "WHERE gr.IsActive = 1 " +
                            "ORDER BY gr.SortOrder"
            );

            rs = ps.executeQuery();

            while (rs.next()) {
                GroupInfo groupInfo = new GroupInfo();
                groupInfo.id = rs.getLong("ID");
                groupInfo.title = rs.getString("Title");
                groupInfo.description = rs.getString("Description");
                // ParentID instead of ParentGroupID
                groupInfo.parentGroupId = rs.getLong("ParentID");
                if (rs.wasNull()) {
                    groupInfo.parentGroupId = 0; // Handle NULL values
                }
                groupInfo.sortOrder = rs.getInt("SortOrder");

                // Need to manually set galleryId by running a separate query
                // or from a join if possible
                groupInfo.galleryId = getGalleryIdForGroup(con, groupInfo.id);

                groups.put(groupInfo.id, groupInfo);
            }
        } catch (SQLException e) {
            _log.error("Error getting groups: " + e.getMessage(), e);
            throw e;
        } finally {
            DataAccess.cleanUp(ps, rs);
        }

        return groups;
    }


    /**
     * Get the gallery ID for a group by looking at items in the group
     */
    private long getGalleryIdForGroup(Connection con, long groupId) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        long galleryId = 0;

        try {
            // First try direct assignment from the gallery
            ps = con.prepareStatement(
                    "SELECT Gallery_ID FROM GLY_Group WHERE ID = ?"
            );
            ps.setLong(1, groupId);
            rs = ps.executeQuery();

            if (rs.next()) {
                galleryId = rs.getLong(1);
                if (!rs.wasNull() && galleryId > 0) {
                    return galleryId;
                }
            }

            // If no direct gallery ID, try getting it from a parent group
            DataAccess.cleanUp(ps, rs);
            ps = con.prepareStatement(
                    "SELECT g2.Gallery_ID FROM GLY_Group g1 " +
                            "JOIN GLY_Group g2 ON g1.ParentID = g2.ID " +
                            "WHERE g1.ID = ? AND g2.Gallery_ID IS NOT NULL"
            );
            ps.setLong(1, groupId);
            rs = ps.executeQuery();

            if (rs.next()) {
                galleryId = rs.getLong(1);
                if (!rs.wasNull() && galleryId > 0) {
                    return galleryId;
                }
            }

            // Last resort: get gallery ID from an item associated with this group
            DataAccess.cleanUp(ps, rs);
            ps = con.prepareStatement(
                    "SELECT TOP 1 i.GLY_Gallery_ID " +
                            "FROM GLY_Item i " +
                            "JOIN GLY_Group_Item gi ON i.ID = gi.GLY_Item_ID " +
                            "WHERE gi.GLY_Group_ID = ? AND i.IsActive = 1"
            );
            ps.setLong(1, groupId);
            rs = ps.executeQuery();

            if (rs.next()) {
                galleryId = rs.getLong(1);
            }
        } catch (SQLException e) {
            _log.warn("Could not determine gallery ID for group " + groupId + ": " + e.getMessage());
        } finally {
            DataAccess.cleanUp(ps, rs);
        }

        return galleryId;
    }


    /**
     * Migrates items to Document Library
     */
    private int migrateItems(Connection con, long groupId, long userId, String subId, String filesPath,
                             Map<Long, Folder> groupFolders, ServiceContext serviceContext) throws SQLException, PortalException {

        _log.info("Migrating items with subId: " + subId);
        int count = 0;

        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = con.prepareStatement(
                    "SELECT i.ID, i.Title, i.Description, i.FileName, i.Thumbnail, " +
                            "i.CreatedDate, i.IsDownloadable, i.Lang, gi.GLY_Group_ID, gi.GLY_Item_Rank " +
                            "FROM GLY_Item i " +
                            "JOIN GLY_Group_Item gi ON i.ID = gi.GLY_Item_ID " +
                            "WHERE i.Sub = ? AND i.IsActive = 1 " +
                            "ORDER BY i.SortOrder, gi.GLY_Item_Rank"
            );

            ps.setString(1, subId);
            rs = ps.executeQuery();

            while (rs.next()) {
                long itemId = rs.getLong("ID");
                long itemGroupId = rs.getLong("GLY_Group_ID");
                String title = rs.getString("Title");
                String description = rs.getString("Description");
                String fileName = rs.getString("FileName");
                String thumbnail = rs.getString("Thumbnail");
                Timestamp createdDate = rs.getTimestamp("CreatedDate");

                if (Validator.isNull(title)) {
                    title = "Item " + itemId;
                }

                if (Validator.isNull(description)) {
                    description = StringPool.BLANK;
                }

                Folder targetFolder = groupFolders.get(itemGroupId);

                if (targetFolder != null && Validator.isNotNull(fileName)) {
                    try {
                        // Migrate main file
                        boolean mainFileMigrated = migrateFile(
                                userId, groupId, targetFolder.getFolderId(),
                                title, description, fileName,
                                filesPath, createdDate, serviceContext);

                        // Migrate thumbnail if exists
                        if (mainFileMigrated && Validator.isNotNull(thumbnail)) {
                            migrateFile(
                                    userId, groupId, targetFolder.getFolderId(),
                                    "Thumbnail - " + title, "Thumbnail for " + title,
                                    "thumb_" + thumbnail, filesPath, createdDate, serviceContext);
                        }

                        if (mainFileMigrated) {
                            count++;
                        }
                    } catch (Exception e) {
                        _log.error("Error migrating item ID: " + itemId + " - " + e.getMessage(), e);
                    }
                } else {
                    if (targetFolder == null) {
                        _log.warn("Target folder not found for item: " + title + " (ID: " + itemId + ")");
                    }
                    if (Validator.isNull(fileName)) {
                        _log.warn("Filename is empty for item: " + title + " (ID: " + itemId + ")");
                    }
                }
            }
        } finally {
            // Only clean up statement and result set, not connection
            DataAccess.cleanUp(ps, rs);
        }

        return count;
    }

    /**
     * Migrates a single file to Document Library
     */
    private boolean migrateFile(long userId, long groupId, long folderId,
                                String title, String description, String fileName, String filesPath,
                                Timestamp createdDate, ServiceContext serviceContext) {

        _log.debug("Migrating file: " + fileName);
        File file = new File(filesPath + fileName);

        if (!file.exists()) {
            _log.warn("File not found: " + file.getAbsolutePath());
            return false;
        }

        try {
            // Set the file's mime type
            String mimeType = MimeTypesUtil.getContentType(file);

            // Check if file already exists
            try {
                FileEntry existing = DLAppLocalServiceUtil.getFileEntry(groupId, folderId, fileName);
                _log.debug("File already exists: " + fileName);
                return true;
            } catch (NoSuchFileEntryException nsfee) {
                // File doesn't exist, continue with upload
            }

            // Add the file to document library
            FileEntry fileEntry = DLAppLocalServiceUtil.addFileEntry(
                    userId,
                    groupId,
                    folderId,
                    fileName,
                    mimeType,
                    title,
                    description,
                    StringPool.BLANK,
                    file,
                    serviceContext
            );

            // Update creation date if specified
            if (createdDate != null) {
                updateFileEntryCreateDate(fileEntry, createdDate);
            }

            _log.debug("Successfully migrated file: " + fileName);
            return true;

        } catch (Exception e) {
            _log.error("Error migrating file: " + fileName + " - " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Updates file entry creation date
     */
    private void updateFileEntryCreateDate(FileEntry fileEntry, Timestamp createDate) {
        // This would require custom SQL to update the createDate in the database
        // Implement according to your Liferay version's DB schema
        _log.debug("Setting creation date for file: " + fileEntry.getFileName() + " to " + createDate);
    }

    /**
     * Runs a query to get all galleries by Sub ID
     *
     * @param subId Filter by Sub ID (typically '1')
     * @return Result count
     */
    public int runGalleryQuery(String subId) {
        _log.info("Running gallery query for subId: " + subId);
        int count = 0;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DataAccess.getConnection();
            ps = con.prepareStatement(
                    "SELECT COUNT(*) AS total FROM GLY_Item WHERE Sub = ? AND IsActive = 1"
            );
            ps.setString(1, subId);
            rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt("total");
            }

            _log.info("Found " + count + " items with subId: " + subId);

        } catch (Exception e) {
            _log.error("Error running gallery query: " + e.getMessage(), e);
        } finally {
            // This method manages its own connection, so we close it here
            DataAccess.cleanUp(con, ps, rs);
        }

        return count;
    }

    /**
     * Recursively creates folders based on gallery structure
     *
     * @param groupId Liferay site group ID
     * @param userId Liferay user ID
     * @param parentFolderId Parent folder ID
     * @param subId Filter by Sub ID
     * @return Number of folders created
     */
    public int createFolderStructure(long groupId, long userId, long parentFolderId, String subId) {
        _log.info("Creating folder structure for subId: " + subId);
        int foldersCreated = 0;
        Connection con = null;

        try {
            con = DataAccess.getConnection();
            ServiceContext serviceContext = new ServiceContext();
            serviceContext.setAddGuestPermissions(true);
            serviceContext.setAddGroupPermissions(true);

            // Create gallery folders
            foldersCreated += createGalleriesRecursively(con, groupId, userId, parentFolderId, subId, serviceContext);

            _log.info("Folder structure created successfully. Total folders: " + foldersCreated);

        } catch (Exception e) {
            _log.error("Error creating folder structure: " + e.getMessage(), e);
        } finally {
            // This method manages its own connection, so we close it here
            DataAccess.cleanUp(con);
        }

        return foldersCreated;
    }

    /**
     * Recursively creates gallery and group folders
     */
    private int createGalleriesRecursively(Connection con, long groupId, long userId,
                                           long parentFolderId, String subId, ServiceContext serviceContext) throws SQLException, PortalException {

        int foldersCreated = 0;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = con.prepareStatement(
                    "SELECT DISTINCT g.ID, g.Title, g.Description " +
                            "FROM GLY_Gallery g " +
                            "JOIN GLY_Item i ON i.GLY_Gallery_ID = g.ID " +
                            "WHERE g.IsActive = 1 AND i.Sub = ? " +
                            "ORDER BY g.ID"
            );
            ps.setString(1, subId);
            rs = ps.executeQuery();

            while (rs.next()) {
                long galleryId = rs.getLong("ID");
                String title = rs.getString("Title");
                String description = rs.getString("Description");

                if (Validator.isNull(title)) {
                    title = "Gallery " + galleryId;
                }

                if (Validator.isNull(description)) {
                    description = StringPool.BLANK;
                }

                // Create gallery folder
                Folder galleryFolder;
                try {
                    galleryFolder = DLAppLocalServiceUtil.getFolder(groupId, parentFolderId, title);
                    _log.info("Gallery folder already exists: " + title);
                } catch (NoSuchFolderException nsfe) {
                    galleryFolder = DLAppLocalServiceUtil.addFolder(
                            userId, groupId, parentFolderId, title, description, serviceContext);
                    foldersCreated++;
                    _log.info("Created gallery folder: " + title);
                }

                // Create group folders under this gallery
                foldersCreated += createGroupFoldersRecursively(
                        con, groupId, userId, galleryId, galleryFolder.getFolderId(), subId, serviceContext);
            }
        } finally {
            // Only clean up statement and result set, not connection
            DataAccess.cleanUp(ps, rs);
        }

        return foldersCreated;
    }

    /**
     * Recursively creates group folders under a gallery
     */
    private int createGroupFoldersRecursively(Connection con, long groupId, long userId,
                                              long galleryId, long galleryFolderId, String subId, ServiceContext serviceContext)
            throws SQLException, PortalException {

        int foldersCreated = 0;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = con.prepareStatement(
                    "SELECT DISTINCT gr.ID, gr.Title, gr.Description " +
                            "FROM GLY_Group gr " +
                            "JOIN GLY_Group_Item gi ON gr.ID = gi.GLY_Group_ID " +
                            "JOIN GLY_Item i ON i.ID = gi.GLY_Item_ID " +
                            "WHERE i.Sub = ? AND gr.IsActive = 1 " +
                            "ORDER BY gr.SortOrder"
            );
            ps.setLong(1, galleryId);
            ps.setString(2, subId);
            rs = ps.executeQuery();

            while (rs.next()) {
                long groupInfoId = rs.getLong("ID");
                String title = sanitizeFolderName(rs.getString("Title"));  // Sanitize the folder name
                String description = rs.getString("Description");

                if (Validator.isNull(title)) {
                    title = "Group " + groupInfoId;
                }

                if (Validator.isNull(description)) {
                    description = StringPool.BLANK;
                }

                // Create group folder
                try {
                    DLAppLocalServiceUtil.getFolder(groupId, galleryFolderId, title);
                    _log.info("Group folder already exists: " + title);
                } catch (NoSuchFolderException nsfe) {
                    DLAppLocalServiceUtil.addFolder(
                            userId, groupId, galleryFolderId, title, description, serviceContext);
                    foldersCreated++;
                    _log.info("Created group folder: " + title);
                }
            }

            // Also process groups based on parent-child relationship
            ps = con.prepareStatement(
                    "SELECT gr.ID, gr.Title, gr.Description, gr.ParentID " +
                            "FROM GLY_Group gr " +
                            "WHERE gr.ParentID IS NOT NULL AND gr.IsActive = 1 " +
                            "ORDER BY gr.SortOrder"
            );
            rs = ps.executeQuery();

            Map<Long, Folder> parentFolders = new HashMap<>();

            while (rs.next()) {
                long groupInfoId = rs.getLong("ID");
                long parentId = rs.getLong("ParentID");
                String title = sanitizeFolderName(rs.getString("Title"));
                String description = rs.getString("Description");

                if (Validator.isNull(title)) {
                    title = "Group " + groupInfoId;
                }

                if (Validator.isNull(description)) {
                    description = StringPool.BLANK;
                }

                // If we have the parent folder, create this as a sub-folder
                if (parentFolders.containsKey(parentId)) {
                    Folder parentFolder = parentFolders.get(parentId);

                    try {
                        Folder folder = DLAppLocalServiceUtil.getFolder(groupId, parentFolder.getFolderId(), title);
                        _log.info("Subfolder already exists: " + title + " under " + parentFolder.getName());
                        parentFolders.put(groupInfoId, folder);
                    } catch (NoSuchFolderException nsfe) {
                        Folder folder = DLAppLocalServiceUtil.addFolder(
                                userId, groupId, parentFolder.getFolderId(), title, description, serviceContext);
                        foldersCreated++;
                        _log.info("Created subfolder: " + title + " under " + parentFolder.getName());
                        parentFolders.put(groupInfoId, folder);
                    }
                }
            }
        } finally {
            DataAccess.cleanUp(ps, rs);
        }

        return foldersCreated;
    }

    /**
     * Process parent-child relationships to ensure proper hierarchy
     */
    private void processGroupHierarchy(Map<Long, GroupInfo> groups) {
        _log.info("Processing group hierarchy relationships...");

        // First pass: Sort groups by their parent relationships
        Map<Long, List<GroupInfo>> childGroups = new HashMap<>();

        // Group all children by their parent
        for (GroupInfo group : groups.values()) {
            if (group.parentGroupId > 0) {
                if (!childGroups.containsKey(group.parentGroupId)) {
                    childGroups.put(group.parentGroupId, new ArrayList<>());
                }
                childGroups.get(group.parentGroupId).add(group);
            }
        }

        // Process groups without gallery IDs
        for (GroupInfo group : groups.values()) {
            if (group.galleryId == 0) {
                // Try to inherit gallery ID from parent
                if (group.parentGroupId > 0 && groups.containsKey(group.parentGroupId)) {
                    GroupInfo parent = groups.get(group.parentGroupId);
                    if (parent.galleryId > 0) {
                        group.galleryId = parent.galleryId;
                        _log.info("Group " + group.id + " inherited gallery ID " + group.galleryId +
                                " from parent " + parent.id);
                    }
                }

                // Try to inherit gallery ID from children
                if (group.galleryId == 0 && childGroups.containsKey(group.id)) {
                    for (GroupInfo child : childGroups.get(group.id)) {
                        if (child.galleryId > 0) {
                            group.galleryId = child.galleryId;
                            _log.info("Group " + group.id + " inherited gallery ID " + group.galleryId +
                                    " from child " + child.id);
                            break;
                        }
                    }
                }
            }
        }

        // Ensure all groups have gallery IDs by propagating from parents and children
        boolean changed;
        do {
            changed = false;
            for (GroupInfo group : groups.values()) {
                if (group.galleryId == 0) {
                    // Try parent again
                    if (group.parentGroupId > 0 && groups.containsKey(group.parentGroupId)) {
                        GroupInfo parent = groups.get(group.parentGroupId);
                        if (parent.galleryId > 0) {
                            group.galleryId = parent.galleryId;
                            changed = true;
                        }
                    }

                    // Try children again
                    if (group.galleryId == 0 && childGroups.containsKey(group.id)) {
                        for (GroupInfo child : childGroups.get(group.id)) {
                            if (child.galleryId > 0) {
                                group.galleryId = child.galleryId;
                                changed = true;
                                break;
                            }
                        }
                    }
                }
            }
        } while (changed);

        // Final logging
        int missingGalleryCount = 0;
        for (GroupInfo group : groups.values()) {
            if (group.galleryId == 0) {
                missingGalleryCount++;
                _log.warn("Group " + group.id + " (" + group.title +
                        ") has no gallery ID after processing");
            }
        }

        if (missingGalleryCount > 0) {
            _log.warn(missingGalleryCount + " groups still have no gallery ID");
        }
    }

    /**
     * Helper class to track group information
     */
    private static class GroupInfo {
        public long id;
        public String title;
        public String description;
        public long galleryId;
        public long parentGroupId;
        public int sortOrder;
    }
}
