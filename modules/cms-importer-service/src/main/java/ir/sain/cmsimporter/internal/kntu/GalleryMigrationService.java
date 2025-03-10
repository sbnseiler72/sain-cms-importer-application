package ir.sain.cmsimporter.internal.kntu;

import com.liferay.document.library.kernel.exception.DuplicateFileEntryException;
import com.liferay.document.library.kernel.exception.NoSuchFileEntryException;
import com.liferay.document.library.kernel.exception.NoSuchFolderException;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.kernel.util.DLValidatorUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.jdbc.DataAccess;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.File;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

/**
 * Gallery Migration Service
 *
 * This service migrates gallery data from SQL Server tables to Liferay Document Library.
 * It preserves the hierarchical structure, metadata, and file organization.
 */
@Component(
	immediate = true, property = "gallery.migration.executor=true",
	service = GalleryMigrationService.class
)
public class GalleryMigrationService {

	/**
	 * Main migration method
	 *
	 * @param groupId Liferay site group ID
	 * @param userId Liferay user ID
	 * @param subId Filter by Sub ID (typically '1')
	 * @param con Database connection
	 * @param dataFilePath Path to gallery files on disk
	 * @return Number of items migrated
	 */
	public int migrateGalleryData(
		long groupId, long userId, String subId, Connection con,
		String dataFilePath) {

		_log.info(
			"Starting migration process for gallery data with subId: " + subId);

		int totalMigrated = 0;

		try {
			ServiceContext serviceContext = new ServiceContext();

			serviceContext.setAddGroupPermissions(true);
			serviceContext.setAddGuestPermissions(true);

			// Step 1: Create gallery folders and track them
			//            Map<Long, Folder> galleryFolders = createGalleryFolders(con, groupId, userId, subId, serviceContext);

			// Step 2: Create group folders under each gallery

			Map<Long, Folder> groupFolders = createGroupFolders(
				con, groupId, userId, subId, serviceContext);

			// Step 3: Migrate items

			_log.info(
				"Starting item migration for subId: " + subId + " to " +
					groupFolders.size() + " group folders");
			totalMigrated = migrateItems(
				con, groupId, userId, subId, dataFilePath, groupFolders,
				serviceContext);

			_log.info(
				"Migration completed successfully. Total items migrated: " +
					totalMigrated);
		}
		catch (Exception e) {
			_log.error("Error during gallery migration: " + e.getMessage(), e);
		}

		return totalMigrated;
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
				"SELECT COUNT(*) AS total FROM GLY_Item WHERE Sub = ? AND IsActive = 1");
			ps.setString(1, subId);
			rs = ps.executeQuery();

			if (rs.next()) {
				count = rs.getInt("total");
			}

			_log.info("Found " + count + " items with subId: " + subId);
		}
		catch (Exception e) {
			_log.error("Error running gallery query: " + e.getMessage(), e);
		}
		finally {
			DataAccess.cleanUp(con, ps, rs);
		}

		return count;
	}

	/**
	 * Assign gallery IDs to groups based on items
	 *
	 * @param con Database connection
	 * @param groups Map of group IDs to GroupInfo objects
	 * @param subId The subsite ID filter
	 * @throws SQLException If a database error occurs
	 */
	private void assignGalleryIdsToGroups(
			Connection con, Map<Long, GroupInfo> groups, String subId)
		throws SQLException {

		_log.info(
			"Assigning gallery IDs to " + groups.size() +
				" groups for subId: " + subId);
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			// Query to get gallery IDs for groups based on items with specified subId

			ps = con.prepareStatement(
				"SELECT DISTINCT gi.GLY_Group_ID, i.GLY_Gallery_ID " +
					"FROM GLY_Group_Item gi " +
						"JOIN GLY_Item i ON gi.GLY_Item_ID = i.ID " +
							"WHERE i.IsActive = 1 AND i.Sub = ?");
			ps.setString(1, subId);
			rs = ps.executeQuery();

			while (rs.next()) {
				long groupId = rs.getLong("GLY_Group_ID");
				long galleryId = rs.getLong("GLY_Gallery_ID");

				GroupInfo groupInfo = groups.get(groupId);

				if (groupInfo != null) {
					groupInfo.galleryId = galleryId;
				}
			}
		}
		finally {
			DataAccess.cleanUp(ps, rs);
		}
	}

	/**
	 * Creates top-level gallery folders
	 */
	private Map<Long, Folder> createGalleryFolders(
			Connection con, long groupId, long userId, String subId,
			ServiceContext serviceContext)
		throws PortalException, SQLException {

		_log.info("Creating gallery folders for subId: " + subId);
		Map<Long, Folder> galleryFolders = new HashMap<>();

		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			// Get only galleries with items for the specified subId

			ps = con.prepareStatement(
				"SELECT DISTINCT g.ID, g.Title, g.Description " +
					"FROM GLY_Gallery g " +
						"JOIN GLY_Item i ON g.ID = i.GLY_Gallery_ID " +
							"WHERE g.IsActive = 1 AND i.Sub = ? " +
								"ORDER BY g.ID");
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

				_log.info("Creating gallery folder: " + title);

				try {

					// Check if folder already exists

					Folder folder = DLAppLocalServiceUtil.getFolder(
						groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
						title);

					galleryFolders.put(galleryId, folder);
					_log.info("Gallery folder already exists: " + title);
				}
				catch (NoSuchFolderException nsfe) {

					// Create new folder

					Folder folder = DLAppLocalServiceUtil.addFolder(
						userId, groupId,
						DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, title,
						description, serviceContext);

					galleryFolders.put(galleryId, folder);
					_log.info("Created gallery folder: " + title);
				}
			}

			if (galleryFolders.isEmpty()) {
				_log.warn("No galleries found for subId: " + subId);
			}
			else {
				_log.info(
					"Created " + galleryFolders.size() + " gallery folders");
			}
		}
		finally {
			DataAccess.cleanUp(ps, rs);
		}

		return galleryFolders;
	}

	/**
	 * Creates group folders under each gallery, handling hierarchical structure
	 */
	private Map<Long, Folder> createGroupFolders(
			Connection con, long groupId, long userId, String subId,
			ServiceContext serviceContext)
		throws PortalException, SQLException {

		_log.info(
			"Creating group folders with hierarchical structure for subId: " +
				subId);
		Map<Long, Folder> groupFolders = new HashMap<>();

		// Get all groups

		Map<Long, GroupInfo> allGroups = getAllGroups(con, subId);

		// Assign gallery IDs to groups - ensure all groups get assigned

		assignGalleryIdsToGroups(con, allGroups, subId);

		_log.info("Group hierarchy:");

		for (GroupInfo group : allGroups.values()) {
			_log.info(
				"Group ID: " + group.id + ", Title: " + group.title +
					", ParentID: " + group.parentGroupId + ", GalleryID: " +
						group.galleryId);
		}

		Folder folder = null;

		try {

			// Check if folder already exists

			folder = DLAppLocalServiceUtil.getFolder(
				groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, "Gallery");

			_log.info("Gallery folder already exists: Gallery");
		}
		catch (NoSuchFolderException nsfe) {

			// Create new folder

			folder = DLAppLocalServiceUtil.addFolder(
				userId, groupId, DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
				"Gallery", "Gallery Dorsa", serviceContext);

			_log.info("Created gallery folder.");
		}

		for (GroupInfo groupInfo : allGroups.values()) {
			if (groupInfo.parentGroupId == 0) {

				// This is a root group for this gallery

				_log.info(
					"Creating hierarchy for root group: " + groupInfo.title +
						" (ID: " + groupInfo.id + ")");
				createGroupHierarchy(
					groupId, userId, folder, groupInfo, allGroups, groupFolders,
					serviceContext);
			}
		}

		return groupFolders;
	}

	/**
	 * Recursively creates a group and all its children
	 */
	private void createGroupHierarchy(
			long groupId, long userId, Folder parentFolder, GroupInfo groupInfo,
			Map<Long, GroupInfo> allGroups, Map<Long, Folder> groupFolders,
			ServiceContext serviceContext)
		throws PortalException {

		// Skip if this group is already processed

		if (groupFolders.containsKey(groupInfo.id)) {
			_log.debug("Skipping already created group: " + groupInfo.title);

			return;
		}

		String title = sanitizeFolderName(groupInfo.title);
		String description = groupInfo.description;
		long groupInfoId = groupInfo.id;

		if (Validator.isNull(title)) {
			title = "Group " + groupInfoId;
		}

		if (Validator.isNull(description)) {
			description = StringPool.BLANK;
		}

		_log.info(
			"Creating group folder: " + title + " under parent folder: " +
				parentFolder.getName());

		Folder groupFolder;

		try {

			// Check if folder already exists

			groupFolder = DLAppLocalServiceUtil.getFolder(
				groupId, parentFolder.getFolderId(), title);

			_log.info("Group folder already exists: " + title);
		}
		catch (NoSuchFolderException nsfe) {

			// Create new folder

			groupFolder = DLAppLocalServiceUtil.addFolder(
				userId, groupId, parentFolder.getFolderId(), title, description,
				serviceContext);

			_log.info("Created group folder: " + title);
		}

		// Store in our map

		groupFolders.put(groupInfoId, groupFolder);

		// Find all children that should be under this group

		List<GroupInfo> children = new ArrayList<>();

		for (GroupInfo potentialChild : allGroups.values()) {
			if (potentialChild.parentGroupId == groupInfoId) {
				children.add(potentialChild);
			}
		}

		if (!children.isEmpty()) {
			_log.info(
				"Creating " + children.size() + " child folders under " +
					title);

			// Recursively create child groups

			for (GroupInfo childInfo : children) {
				createGroupHierarchy(
					groupId, userId, groupFolder, childInfo, allGroups,
					groupFolders, serviceContext);
			}
		}
	}

	/**
	 * Gets all groups related to items with specified subId and their parent hierarchy
	 */
	private Map<Long, GroupInfo> getAllGroups(Connection con, String subId)
		throws SQLException {

		Map<Long, GroupInfo> groups = new HashMap<>();

		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			// First, get ALL groups regardless of subId to ensure we have the complete hierarchy

			ps = con.prepareStatement(
				"SELECT ID, ParentID, Title, Description, SortOrder " +
					"FROM GLY_Group " + "WHERE IsActive = 1 " + "AND Sub = ? " +
						"ORDER BY SortOrder");

			ps.setString(1, subId);

			rs = ps.executeQuery();

			while (rs.next()) {
				GroupInfo groupInfo = new GroupInfo();

				groupInfo.id = rs.getLong("ID");
				groupInfo.title = rs.getString("Title");
				groupInfo.description = rs.getString("Description");
				groupInfo.parentGroupId = rs.getLong("ParentID");

				if (rs.wasNull()) {
					groupInfo.parentGroupId = 0; // Handle NULL values
				}

				groupInfo.sortOrder = rs.getInt("SortOrder");
				groupInfo.galleryId = 0; // Will be set later

				// Store all groups to ensure full hierarchy

				groups.put(groupInfo.id, groupInfo);
			}

			DataAccess.cleanUp(ps, rs);
		}
		finally {
			DataAccess.cleanUp(ps, rs);
		}

		return groups;
	}

	/**
	 * Migrates a single file to Document Library
	 */
	private boolean migrateFile(
		long userId, long groupId, long folderId, long itemId, String title,
		String description, String fileName, String filesPath,
		Timestamp createdDate, ServiceContext serviceContext) {

		_log.info("Migrating file: " + fileName);

		// Ensure filesPath ends with a separator

		if (!filesPath.endsWith(File.separator)) {
			filesPath = filesPath + File.separator;
		}

		String fullFilePath = filesPath + fileName;

		_log.info("Full file path: " + fullFilePath);

		File file = CaseInsensitivePathFinder.findFile(fullFilePath);

		_log.info("Looking for file at: " + file.getAbsolutePath());

		if (!file.exists()) {
			_log.error("File not found: " + file.getAbsolutePath());

			if (!file.exists()) {
				return false;
			}
		}

		try {

			// Set the file's mime type

			String mimeType = MimeTypesUtil.getContentType(file);

			// Check if file already exists

			try {
				DLAppLocalServiceUtil.getFileEntry(groupId, folderId, fileName);
				_log.warn("File already exists: " + fileName);

				return true;
			}
			catch (NoSuchFileEntryException nsfee) {

				// File doesn't exist, continue with upload

			}

			try {
				DLAppLocalServiceUtil.getFileEntry(
					groupId, folderId, itemId + fileName);
				_log.warn("File already exists: " + fileName);

				return true;
			}
			catch (NoSuchFileEntryException nsfee) {

				// File doesn't exist, continue with upload

			}

			// Add the file to document library

			FileEntry fileEntry = null;

			fileName = DLValidatorUtil.fixName(fileName);
			title = DLValidatorUtil.fixName(title);

			try {
				fileEntry = DLAppLocalServiceUtil.addFileEntry(
					userId, groupId, folderId, fileName, mimeType, title,
					description, StringPool.BLANK, file, serviceContext);
			}
			catch (DuplicateFileEntryException duplicateFileEntryException) {
				fileEntry = DLAppLocalServiceUtil.addFileEntry(
					userId, groupId, folderId, itemId + fileName, mimeType,
					title + itemId, description, StringPool.BLANK, file,
					serviceContext);
			}

			// Update creation date if specified

			if (createdDate != null) {
				updateFileEntryCreateDate(fileEntry, createdDate);
			}

			_log.debug("Successfully migrated file: " + fileName);

			return true;
		}
		catch (Exception e) {
			_log.error(
				"Error migrating file: " + fileName + " - " + e.getMessage(),
				e);

			return false;
		}
	}

	/**
	 * Migrates items to Document Library
	 */
	private int migrateItems(
			Connection con, long groupId, long userId, String subId,
			String filesPath, Map<Long, Folder> groupFolders,
			ServiceContext serviceContext)
		throws PortalException, SQLException {

		_log.info("Migrating items with subId: " + subId);

		if (groupFolders.isEmpty()) {
			_log.error(
				"No group folders available for migration. Cannot proceed with file migration.");

			return 0;
		}

		if ((filesPath == null) ||
			filesPath.trim(
			).isEmpty()) {

			_log.error(
				"Files path is empty or null. Cannot proceed with file migration.");

			return 0;
		}

		// Verify if files path directory exists

		String galleryBasePath =
			filesPath + "/Data/Sub_" + subId + "/File/Gallery/image";

		//        File filesDir = new File(galleryBasePath);

		File filesDir = new File(galleryBasePath);

		if (!filesDir.exists() || !filesDir.isDirectory()) {
			_log.error(
				"Files path does not exist or is not a directory: " +
					galleryBasePath);

			return 0;
		}

		_log.info("Files path for migration: " + galleryBasePath);
		int count = 0;

		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			ps = con.prepareStatement(
				"SELECT i.ID, i.Title, i.Description, i.FileName, i.Thumbnail, " +
					"i.CreatedDate, i.Lang, gi.GLY_Group_ID, gi.GLY_Item_Rank " +
						"FROM GLY_Item i " +
							"JOIN GLY_Group_Item gi ON i.ID = gi.GLY_Item_ID " +
								"WHERE i.Sub = ? AND i.IsActive = 1 " +
									"ORDER BY i.SortOrder, gi.GLY_Item_Rank");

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

				if ((targetFolder != null) && Validator.isNotNull(fileName)) {
					try {

						// Migrate main file

						boolean mainFileMigrated = migrateFile(
							userId, groupId, targetFolder.getFolderId(), itemId,
							title, description, fileName, galleryBasePath,
							createdDate, serviceContext);



						if (mainFileMigrated) {
							count++;
						}
					}
					catch (Exception e) {
						_log.error(
							"Error migrating item ID: " + itemId + " - " +
								e.getMessage(),
							e);
					}
				}
				else {
					if (targetFolder == null) {
						_log.warn(
							"Target folder not found for item: " + title +
								" (ID: " + itemId + ")");
					}

					if (Validator.isNull(fileName)) {
						_log.warn(
							"Filename is empty for item: " + title + " (ID: " +
								itemId + ")");
					}
				}
			}
		}
		finally {
			DataAccess.cleanUp(ps, rs);
		}

		return count;
	}

	/**
	 * Sanitize folder name to comply with Liferay DL folder naming requirements
	 */
	private String sanitizeFolderName(String folderName) {
		if (Validator.isNull(folderName)) {
			return "Unnamed Folder";
		}

		// Replace characters that might cause issues

		String sanitized = folderName.replace(
			'\\', '_'
		).replace(
			'/', '_'
		).replace(
			':', '_'
		).replace(
			'*', '_'
		).replace(
			'?', '_'
		).replace(
			'"', '_'
		).replace(
			'<', '_'
		).replace(
			'>', '_'
		).replace(
			'|', '_'
		).trim();

		// Ensure it's not just spaces or just "picture" which seems to be a reserved word

		if (sanitized.isEmpty() || sanitized.equalsIgnoreCase("picture")) {
			sanitized = "folder_" + sanitized;
		}

		return sanitized;
	}

	/**
	 * Updates file entry creation date
	 */
	private void updateFileEntryCreateDate(
		FileEntry fileEntry, Timestamp createDate) {

		// Custom SQL to update createDate in the database

		Connection con = null;
		PreparedStatement ps = null;

		try {
			con = DataAccess.getConnection();
			ps = con.prepareStatement(
				"UPDATE DLFileEntry SET createDate = ? WHERE fileEntryId = ?");
			ps.setTimestamp(1, createDate);
			ps.setLong(2, fileEntry.getFileEntryId());
			ps.executeUpdate();

			_log.debug(
				"Updated creation date for file: " + fileEntry.getFileName() +
					" to " + createDate);
		}
		catch (Exception e) {
			_log.error(
				"Error updating file creation date: " + e.getMessage(), e);
		}
		finally {
			DataAccess.cleanUp(con, ps);
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(
		GalleryMigrationService.class);

	/**
	 * Helper class to track group information
	 */
	private static class GroupInfo {

		public String description;
		public long galleryId;
		public long id;
		public long parentGroupId;
		public int sortOrder;
		public String title;

	}

}
