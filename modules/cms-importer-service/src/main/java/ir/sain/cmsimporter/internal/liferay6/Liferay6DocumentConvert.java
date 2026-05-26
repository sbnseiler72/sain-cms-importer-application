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

package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil;
import com.liferay.petra.io.StreamUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.FileUtil;

import ir.sain.cmsimporter.constants.DocumentMapConstants;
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

import java.io.File;
import java.io.IOException;

import java.sql.Blob;
import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + Liferay6DocumentConvert.KEY
	},
	service = ConvertProcess.class
)
public class Liferay6DocumentConvert extends BaseConvertProcess {

	public static final String KEY = "liferay6-document";

	public static final String LIFERAY_DOCUMENTS_URL_PREFIX = "/documents";

	public static final String UUID_POSIX = "-UUID";

	@Override
	public String getConfigurationMVCRenderCommand() {
		return null;
	}

	public String getKey() {
		return KEY;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
		liferay6DocumentConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6DocumentConvertConfiguration.class, properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws ClassNotFoundException, IOException, PortalException,
			   SQLException {

		this.organizationMap = organizationMap;
		liferay6Finder = liferay6FinderUtils.getFinder();

		_log.warn(
			"organizationMap.getSrcURL() = " + organizationMap.getSrcURL());
		_log.warn("organizationMap.getTitle() = " + organizationMap.getTitle());

		ServiceContext serviceContext = ServiceContextFactory.getInstance(
			DocumentMap.class.getName(), httpServletRequest);

		ServiceContext dlFileEntryServiceContext = _getServiceContext(
			DLFileEntry.class.getName(), httpServletRequest);

		long sourceCompanyId = liferay6Configuration.sourceCompanyId();

		long desFolderId = 0;

		//Check if this site is User Group Site ->

		// Create Root folder in Global Site

		ServiceContext dlFolderEntryServiceContext = _getServiceContext(
			Folder.class.getName(), httpServletRequest);

		if (organizationMap.getDesOrganizationId() == 0) {
			DocumentMap documentMap =
				documentMapLocalService.fetchFolderDocumentMaps(
					organizationMap.getSrcGroupId(), String.valueOf(0));

			if (documentMap == null) {
				documentMap = documentMapLocalService.addFolderDocumentMap(
					organizationMap.getDesGroupId(), 0,
					organizationMap.getSrcGroupId(), "0", "0",
					organizationMap.getTitle(), organizationMap.getSrcGroupId(),
					organizationMap.getTitle(), serviceContext,
					dlFolderEntryServiceContext);
			}

			desFolderId = documentMap.getDesFolderId();
		}

		//      Convert all folders from source organization

		_convertAllFolders(
			"0", desFolderId, sourceCompanyId, serviceContext,
			dlFolderEntryServiceContext);

		//      Convert all files from source organization

		_convertAllFiles(
			sourceCompanyId, desFolderId, serviceContext,
			dlFileEntryServiceContext);
	}

	@Override
	protected void revertConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn(
			"Start Revert DocumentMaps for organization: " +
				organizationMap.getTitle() + " By desOrganizationId: " +
					organizationMap.getDesOrganizationId());

		List<DocumentMap> documentMapList =
			documentMapLocalService.getDocumentMapsBySG_T_S(
				organizationMap.getSrcGroupId(), DocumentMapConstants.TYPE_FILE,
				DocumentMapConstants.STATUS_CONVERTED);

		for (DocumentMap documentMap : documentMapList) {
			DLFileEntry dlFileEntry =
				DLFileEntryLocalServiceUtil.fetchDLFileEntry(
					documentMap.getDesFileEntryId());

			if (dlFileEntry != null) {
				DLAppLocalServiceUtil.deleteFileEntry(
					dlFileEntry.getFileEntryId());

				_log.info(
					"Delete successfully documentMap by desFileEntryId: " +
						documentMap.getDesFileEntryId());
			}
			else {
				_log.warn(
					"Not found dlFileEntry by " +
						documentMap.getDesFileEntryId());
			}

			documentMapLocalService.deleteDocumentMap(
				documentMap.getDocumentMapId());
		}

		_log.error("Finished Revert DocumentMaps");
	}

	@Reference(unbind = "-")
	protected void setDocumentMapLocalService(
		DocumentMapLocalService documentMapLocalService) {

		this.documentMapLocalService = documentMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
	}

	@Reference
	protected DLAppLocalService dlAppLocalService;

	@Reference
	protected DocumentMapLocalService documentMapLocalService;

	protected volatile Liferay6Configuration liferay6Configuration;
	protected volatile Liferay6DocumentConvertConfiguration
		liferay6DocumentConvertConfiguration;
	protected Liferay6Finder liferay6Finder;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	//  Todo: replace with configuration

	protected OrganizationMap organizationMap;

	@Reference
	protected SBUFinderUtils sbuFinderUtils;

	private void _convertAllFiles(
			long sourceCompanyId, long desFolderId,
			ServiceContext serviceContext,
			ServiceContext dlFileEntryServiceContext)
		throws ClassNotFoundException, IOException, PortalException,
			   SQLException {

		List<HashMap<String, Object>> allFileEntries =
			liferay6Finder.findDlFileEntries(
				sourceCompanyId, organizationMap.getSrcGroupId());

		_log.warn("Start : Number of files: " + allFileEntries.size());

		for (HashMap<String, Object> fileEntry : allFileEntries) {
			File file = null;
			DocumentMap folderDocumentMap = null;

			long srcFileEntryId = (long)fileEntry.get("fileentryid");
			long srcFolderId = (long)fileEntry.get("folderid");
			String uuid = (String)fileEntry.get("uuid_");
			String srcName = (String)fileEntry.get("name");
			String srcDescription = (String)fileEntry.get("description");
			String srcTitle = (String)fileEntry.get("title");
			String srcMimetype = (String)fileEntry.get("mimetype");
			String srcExtension = (String)fileEntry.get("extension");
			String srcVersion = (String)fileEntry.get("version");

			if (srcFolderId != 0) {
				folderDocumentMap =
					documentMapLocalService.fetchFolderDocumentMaps(
						organizationMap.getSrcGroupId(),
						String.valueOf(srcFolderId));
			}

			byte[] fileInByte = null;

			DocumentMap documentMap =
				documentMapLocalService.fetchFileDocumentMaps(
					organizationMap.getSrcGroupId(),
					String.valueOf(srcFileEntryId));

			String srcURL = _getFileSrcURL(
				String.valueOf(srcFolderId), srcTitle);

			_log.info(
				"Add file entry with srcName: " + srcName + " srcURL: " +
					srcURL + " srcExtension: " + srcExtension +
						" srcMimetype: " + srcMimetype + " srcVersion: " +
							srcVersion);

			if (liferay6DocumentConvertConfiguration.dbStore()) {
				String repositoryId = organizationMap.getSrcGroupId();

				if (folderDocumentMap != null) {
					repositoryId = folderDocumentMap.getSrcFolderId();
				}

				_log.info(
					"RepositoryId: " + repositoryId + "src Name: " + srcName +
						"srcversion: " + srcVersion);

				HashMap<String, Object> dlContent =
					liferay6Finder.findDLContent(
						repositoryId, srcName, srcVersion);

				if (dlContent != null) {
					Blob data = (Blob)dlContent.get("data_");

                    if ((data != null) && (data.length() > 0)) {
                        try {
                            fileInByte = data.getBytes(1, (int) data.length());
                        }
                        catch (SQLException e) {
                            _log.error(
                                    "Failed to materialize BLOB for srcName: " + srcName, e);
                        }
                        finally {
                            try { data.free(); } catch (SQLException ignored) {}
                        }
                    }
					else {
						_log.error("No dl file found for srcName: " + srcName);
					}
				}
				else {
					_log.error("No dlContent found for srcName: " + srcName);
				}
			}
			else {
				if (srcFolderId == 0) {
					file = _getFile(
						String.valueOf(sourceCompanyId),
						String.valueOf(organizationMap.getSrcGroupId()),
						srcName, srcVersion);
				}
				else {
					file = _getFile(
						String.valueOf(sourceCompanyId),
						String.valueOf(srcFolderId), srcName, srcVersion);
				}
			}

			if ((((file != null) && file.exists()) ||
				 ((fileInByte != null) && (fileInByte.length > 0))) &&
				(documentMap == null)) {

				String srcURLWithUUID = _getFileSrcURL(uuid);

				long parentFolderId =
					(folderDocumentMap == null) ? desFolderId :
						folderDocumentMap.getDesFolderId();

				documentMap = documentMapLocalService.addFileDocumentMap(
					organizationMap.getDesGroupId(), parentFolderId,
					organizationMap.getSrcGroupId(),
					String.valueOf(srcFolderId), String.valueOf(srcFileEntryId),
					srcName, srcTitle, srcMimetype, srcExtension,
					srcDescription, srcURL,
					((file != null) && file.exists()) ?
						FileUtil.getBytes(file) : fileInByte,
					0, serviceContext, dlFileEntryServiceContext);

				// Also add document map with UUID

				documentMapLocalService.addFileDocumentMap(
					organizationMap.getDesGroupId(),
					(folderDocumentMap == null) ? 0 :
						folderDocumentMap.getDesFolderId(),
					organizationMap.getSrcGroupId(),
					String.valueOf(srcFolderId),
					String.valueOf(srcFileEntryId) + UUID_POSIX, srcName,
					srcTitle, srcMimetype, srcExtension, srcDescription,
					srcURLWithUUID,
					((file != null) && file.exists()) ?
						FileUtil.getBytes(file) : fileInByte,
					documentMap.getDesFileEntryId(), serviceContext,
					dlFileEntryServiceContext);
			}
			else if (documentMap != null) {
				_log.info(
					"Document map already Exist for File name : " +
						documentMap.getSrcName() + " With src Folder Id: " +
							documentMap.getSrcParentFolderId());
			}
		}

		_log.warn("Complete : Number of files: " + allFileEntries.size());
	}

	private void _convertAllFolders(
			String srcParentFolderId, long desParentFolderId,
			long sourceCompanyId, ServiceContext serviceContext,
			ServiceContext dlFolderServiceContext)
		throws ClassNotFoundException, PortalException, SQLException {

		List<HashMap<String, Object>> allRootFolders =
			liferay6Finder.findDlFolders(
				sourceCompanyId, organizationMap.getSrcGroupId(),
				srcParentFolderId);

		for (HashMap<String, Object> hashMap : allRootFolders) {
			long srcFolderId = (long)hashMap.get("folderid");

            _log.info("Convert src folder id : " + srcFolderId);

			DocumentMap documentMap =
				documentMapLocalService.fetchFolderDocumentMaps(
					organizationMap.getSrcGroupId(),
					String.valueOf(srcFolderId));

			if (documentMap == null) {
				String description = (String)hashMap.get("description");
				String folderName = (String)hashMap.get("name");

				documentMap = documentMapLocalService.addFolderDocumentMap(
					organizationMap.getDesGroupId(), desParentFolderId,
					organizationMap.getSrcGroupId(), srcParentFolderId,
					String.valueOf(srcFolderId), folderName, description,
					folderName, serviceContext, dlFolderServiceContext);
			}
			else {
				_log.info(
					"Document map already Exist for Folder name : " +
						documentMap.getSrcName() + " With src Folder Id: " +
							documentMap.getSrcFolderId());
			}

			_convertAllFolders(
				String.valueOf(srcFolderId), documentMap.getDesFolderId(),
				sourceCompanyId, serviceContext, dlFolderServiceContext);
		}
	}

	private File _getFile(
		String companyId, String folderId, String fileName, String version) {

		String filePath =
			liferay6DocumentConvertConfiguration.sourceDocumentRootPath() +
				StringPool.SLASH + companyId + StringPool.SLASH + folderId +
					StringPool.SLASH + fileName + StringPool.SLASH + version;

		File file = new File(filePath);

		if ((file == null) || !file.exists()) {
			_log.error("File not found: " + filePath);
		}
		else {
			_log.warn(
				"File was found: " + filePath + " with size: " + file.length());
		}

		return file;
	}

	private String _getFileSrcURL(String uuid) {
		String url =
			"/documents/" + organizationMap.getSrcGroupId() + StringPool.SLASH +
				uuid;

		_log.info(
			"File url : https://" + liferay6Configuration.sourcePortalDomain() +
				url);

		return url;
	}

	private String _getFileSrcURL(String folderId, String title) {
		String url =
			"/documents/" + organizationMap.getSrcGroupId() + StringPool.SLASH +
				folderId + StringPool.SLASH + title;

		_log.info(
			"File url : https://" + liferay6Configuration.sourcePortalDomain() +
				url);

		return url;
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

	private static final Log _log = LogFactoryUtil.getLog(
		Liferay6DocumentConvert.class);

}
