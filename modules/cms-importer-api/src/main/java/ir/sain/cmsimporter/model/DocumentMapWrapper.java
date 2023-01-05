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

package ir.sain.cmsimporter.model;

import com.liferay.exportimport.kernel.lar.StagedModelType;
import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link DocumentMap}.
 * </p>
 *
 * @author Nader Jafari
 * @see DocumentMap
 * @generated
 */
public class DocumentMapWrapper
	extends BaseModelWrapper<DocumentMap>
	implements DocumentMap, ModelWrapper<DocumentMap> {

	public DocumentMapWrapper(DocumentMap documentMap) {
		super(documentMap);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("documentMapId", getDocumentMapId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("srcGroupId", getSrcGroupId());
		attributes.put("srcFolderId", getSrcFolderId());
		attributes.put("srcParentFolderId", getSrcParentFolderId());
		attributes.put("srcFileId", getSrcFileId());
		attributes.put("srcName", getSrcName());
		attributes.put("desUrl", getDesUrl());
		attributes.put("desFileEntryId", getDesFileEntryId());
		attributes.put("desFolderId", getDesFolderId());
		attributes.put("desParentFolderId", getDesParentFolderId());
		attributes.put("type", getType());
		attributes.put("extension", getExtension());
		attributes.put("contentType", getContentType());
		attributes.put("title", getTitle());
		attributes.put("srcUrl", getSrcUrl());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long documentMapId = (Long)attributes.get("documentMapId");

		if (documentMapId != null) {
			setDocumentMapId(documentMapId);
		}

		Long companyId = (Long)attributes.get("companyId");

		if (companyId != null) {
			setCompanyId(companyId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		String userName = (String)attributes.get("userName");

		if (userName != null) {
			setUserName(userName);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}

		Date modifiedDate = (Date)attributes.get("modifiedDate");

		if (modifiedDate != null) {
			setModifiedDate(modifiedDate);
		}

		String srcGroupId = (String)attributes.get("srcGroupId");

		if (srcGroupId != null) {
			setSrcGroupId(srcGroupId);
		}

		String srcFolderId = (String)attributes.get("srcFolderId");

		if (srcFolderId != null) {
			setSrcFolderId(srcFolderId);
		}

		String srcParentFolderId = (String)attributes.get("srcParentFolderId");

		if (srcParentFolderId != null) {
			setSrcParentFolderId(srcParentFolderId);
		}

		String srcFileId = (String)attributes.get("srcFileId");

		if (srcFileId != null) {
			setSrcFileId(srcFileId);
		}

		String srcName = (String)attributes.get("srcName");

		if (srcName != null) {
			setSrcName(srcName);
		}

		String desUrl = (String)attributes.get("desUrl");

		if (desUrl != null) {
			setDesUrl(desUrl);
		}

		Long desFileEntryId = (Long)attributes.get("desFileEntryId");

		if (desFileEntryId != null) {
			setDesFileEntryId(desFileEntryId);
		}

		Long desFolderId = (Long)attributes.get("desFolderId");

		if (desFolderId != null) {
			setDesFolderId(desFolderId);
		}

		Long desParentFolderId = (Long)attributes.get("desParentFolderId");

		if (desParentFolderId != null) {
			setDesParentFolderId(desParentFolderId);
		}

		Integer type = (Integer)attributes.get("type");

		if (type != null) {
			setType(type);
		}

		String extension = (String)attributes.get("extension");

		if (extension != null) {
			setExtension(extension);
		}

		Integer contentType = (Integer)attributes.get("contentType");

		if (contentType != null) {
			setContentType(contentType);
		}

		String title = (String)attributes.get("title");

		if (title != null) {
			setTitle(title);
		}

		String srcUrl = (String)attributes.get("srcUrl");

		if (srcUrl != null) {
			setSrcUrl(srcUrl);
		}

		Integer status = (Integer)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	/**
	 * Returns the company ID of this document map.
	 *
	 * @return the company ID of this document map
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the content type of this document map.
	 *
	 * @return the content type of this document map
	 */
	@Override
	public int getContentType() {
		return model.getContentType();
	}

	/**
	 * Returns the create date of this document map.
	 *
	 * @return the create date of this document map
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the des file entry ID of this document map.
	 *
	 * @return the des file entry ID of this document map
	 */
	@Override
	public long getDesFileEntryId() {
		return model.getDesFileEntryId();
	}

	/**
	 * Returns the des folder ID of this document map.
	 *
	 * @return the des folder ID of this document map
	 */
	@Override
	public long getDesFolderId() {
		return model.getDesFolderId();
	}

	/**
	 * Returns the des parent folder ID of this document map.
	 *
	 * @return the des parent folder ID of this document map
	 */
	@Override
	public long getDesParentFolderId() {
		return model.getDesParentFolderId();
	}

	/**
	 * Returns the des url of this document map.
	 *
	 * @return the des url of this document map
	 */
	@Override
	public String getDesUrl() {
		return model.getDesUrl();
	}

	/**
	 * Returns the document map ID of this document map.
	 *
	 * @return the document map ID of this document map
	 */
	@Override
	public long getDocumentMapId() {
		return model.getDocumentMapId();
	}

	/**
	 * Returns the extension of this document map.
	 *
	 * @return the extension of this document map
	 */
	@Override
	public String getExtension() {
		return model.getExtension();
	}

	/**
	 * Returns the modified date of this document map.
	 *
	 * @return the modified date of this document map
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this document map.
	 *
	 * @return the primary key of this document map
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the src file ID of this document map.
	 *
	 * @return the src file ID of this document map
	 */
	@Override
	public String getSrcFileId() {
		return model.getSrcFileId();
	}

	/**
	 * Returns the src folder ID of this document map.
	 *
	 * @return the src folder ID of this document map
	 */
	@Override
	public String getSrcFolderId() {
		return model.getSrcFolderId();
	}

	/**
	 * Returns the src group ID of this document map.
	 *
	 * @return the src group ID of this document map
	 */
	@Override
	public String getSrcGroupId() {
		return model.getSrcGroupId();
	}

	/**
	 * Returns the src name of this document map.
	 *
	 * @return the src name of this document map
	 */
	@Override
	public String getSrcName() {
		return model.getSrcName();
	}

	/**
	 * Returns the src parent folder ID of this document map.
	 *
	 * @return the src parent folder ID of this document map
	 */
	@Override
	public String getSrcParentFolderId() {
		return model.getSrcParentFolderId();
	}

	/**
	 * Returns the src url of this document map.
	 *
	 * @return the src url of this document map
	 */
	@Override
	public String getSrcUrl() {
		return model.getSrcUrl();
	}

	/**
	 * Returns the status of this document map.
	 *
	 * @return the status of this document map
	 */
	@Override
	public int getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the title of this document map.
	 *
	 * @return the title of this document map
	 */
	@Override
	public String getTitle() {
		return model.getTitle();
	}

	/**
	 * Returns the type of this document map.
	 *
	 * @return the type of this document map
	 */
	@Override
	public int getType() {
		return model.getType();
	}

	/**
	 * Returns the user ID of this document map.
	 *
	 * @return the user ID of this document map
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this document map.
	 *
	 * @return the user name of this document map
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this document map.
	 *
	 * @return the user uuid of this document map
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this document map.
	 *
	 * @return the uuid of this document map
	 */
	@Override
	public String getUuid() {
		return model.getUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the company ID of this document map.
	 *
	 * @param companyId the company ID of this document map
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the content type of this document map.
	 *
	 * @param contentType the content type of this document map
	 */
	@Override
	public void setContentType(int contentType) {
		model.setContentType(contentType);
	}

	/**
	 * Sets the create date of this document map.
	 *
	 * @param createDate the create date of this document map
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the des file entry ID of this document map.
	 *
	 * @param desFileEntryId the des file entry ID of this document map
	 */
	@Override
	public void setDesFileEntryId(long desFileEntryId) {
		model.setDesFileEntryId(desFileEntryId);
	}

	/**
	 * Sets the des folder ID of this document map.
	 *
	 * @param desFolderId the des folder ID of this document map
	 */
	@Override
	public void setDesFolderId(long desFolderId) {
		model.setDesFolderId(desFolderId);
	}

	/**
	 * Sets the des parent folder ID of this document map.
	 *
	 * @param desParentFolderId the des parent folder ID of this document map
	 */
	@Override
	public void setDesParentFolderId(long desParentFolderId) {
		model.setDesParentFolderId(desParentFolderId);
	}

	/**
	 * Sets the des url of this document map.
	 *
	 * @param desUrl the des url of this document map
	 */
	@Override
	public void setDesUrl(String desUrl) {
		model.setDesUrl(desUrl);
	}

	/**
	 * Sets the document map ID of this document map.
	 *
	 * @param documentMapId the document map ID of this document map
	 */
	@Override
	public void setDocumentMapId(long documentMapId) {
		model.setDocumentMapId(documentMapId);
	}

	/**
	 * Sets the extension of this document map.
	 *
	 * @param extension the extension of this document map
	 */
	@Override
	public void setExtension(String extension) {
		model.setExtension(extension);
	}

	/**
	 * Sets the modified date of this document map.
	 *
	 * @param modifiedDate the modified date of this document map
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this document map.
	 *
	 * @param primaryKey the primary key of this document map
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the src file ID of this document map.
	 *
	 * @param srcFileId the src file ID of this document map
	 */
	@Override
	public void setSrcFileId(String srcFileId) {
		model.setSrcFileId(srcFileId);
	}

	/**
	 * Sets the src folder ID of this document map.
	 *
	 * @param srcFolderId the src folder ID of this document map
	 */
	@Override
	public void setSrcFolderId(String srcFolderId) {
		model.setSrcFolderId(srcFolderId);
	}

	/**
	 * Sets the src group ID of this document map.
	 *
	 * @param srcGroupId the src group ID of this document map
	 */
	@Override
	public void setSrcGroupId(String srcGroupId) {
		model.setSrcGroupId(srcGroupId);
	}

	/**
	 * Sets the src name of this document map.
	 *
	 * @param srcName the src name of this document map
	 */
	@Override
	public void setSrcName(String srcName) {
		model.setSrcName(srcName);
	}

	/**
	 * Sets the src parent folder ID of this document map.
	 *
	 * @param srcParentFolderId the src parent folder ID of this document map
	 */
	@Override
	public void setSrcParentFolderId(String srcParentFolderId) {
		model.setSrcParentFolderId(srcParentFolderId);
	}

	/**
	 * Sets the src url of this document map.
	 *
	 * @param srcUrl the src url of this document map
	 */
	@Override
	public void setSrcUrl(String srcUrl) {
		model.setSrcUrl(srcUrl);
	}

	/**
	 * Sets the status of this document map.
	 *
	 * @param status the status of this document map
	 */
	@Override
	public void setStatus(int status) {
		model.setStatus(status);
	}

	/**
	 * Sets the title of this document map.
	 *
	 * @param title the title of this document map
	 */
	@Override
	public void setTitle(String title) {
		model.setTitle(title);
	}

	/**
	 * Sets the type of this document map.
	 *
	 * @param type the type of this document map
	 */
	@Override
	public void setType(int type) {
		model.setType(type);
	}

	/**
	 * Sets the user ID of this document map.
	 *
	 * @param userId the user ID of this document map
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this document map.
	 *
	 * @param userName the user name of this document map
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this document map.
	 *
	 * @param userUuid the user uuid of this document map
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this document map.
	 *
	 * @param uuid the uuid of this document map
	 */
	@Override
	public void setUuid(String uuid) {
		model.setUuid(uuid);
	}

	@Override
	public StagedModelType getStagedModelType() {
		return model.getStagedModelType();
	}

	@Override
	protected DocumentMapWrapper wrap(DocumentMap documentMap) {
		return new DocumentMapWrapper(documentMap);
	}

}