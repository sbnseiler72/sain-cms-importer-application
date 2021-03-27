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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link ir.sain.cmsimporter.service.http.DocumentMapServiceSoap}.
 *
 * @author Nader Jafari
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class DocumentMapSoap implements Serializable {

	public static DocumentMapSoap toSoapModel(DocumentMap model) {
		DocumentMapSoap soapModel = new DocumentMapSoap();

		soapModel.setUuid(model.getUuid());
		soapModel.setDocumentMapId(model.getDocumentMapId());
		soapModel.setCompanyId(model.getCompanyId());
		soapModel.setUserId(model.getUserId());
		soapModel.setUserName(model.getUserName());
		soapModel.setCreateDate(model.getCreateDate());
		soapModel.setModifiedDate(model.getModifiedDate());
		soapModel.setSrcGroupId(model.getSrcGroupId());
		soapModel.setSrcFolderId(model.getSrcFolderId());
		soapModel.setSrcParentFolderId(model.getSrcParentFolderId());
		soapModel.setSrcFileId(model.getSrcFileId());
		soapModel.setSrcName(model.getSrcName());
		soapModel.setDesUrl(model.getDesUrl());
		soapModel.setDesFileEntryId(model.getDesFileEntryId());
		soapModel.setDesFolderId(model.getDesFolderId());
		soapModel.setDesParentFolderId(model.getDesParentFolderId());
		soapModel.setStatus(model.getStatus());
		soapModel.setType(model.getType());
		soapModel.setExtension(model.getExtension());
		soapModel.setContentType(model.getContentType());
		soapModel.setTitle(model.getTitle());
		soapModel.setSrcUrl(model.getSrcUrl());

		return soapModel;
	}

	public static DocumentMapSoap[] toSoapModels(DocumentMap[] models) {
		DocumentMapSoap[] soapModels = new DocumentMapSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static DocumentMapSoap[][] toSoapModels(DocumentMap[][] models) {
		DocumentMapSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new DocumentMapSoap[models.length][models[0].length];
		}
		else {
			soapModels = new DocumentMapSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static DocumentMapSoap[] toSoapModels(List<DocumentMap> models) {
		List<DocumentMapSoap> soapModels = new ArrayList<DocumentMapSoap>(
			models.size());

		for (DocumentMap model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new DocumentMapSoap[soapModels.size()]);
	}

	public DocumentMapSoap() {
	}

	public long getPrimaryKey() {
		return _documentMapId;
	}

	public void setPrimaryKey(long pk) {
		setDocumentMapId(pk);
	}

	public String getUuid() {
		return _uuid;
	}

	public void setUuid(String uuid) {
		_uuid = uuid;
	}

	public long getDocumentMapId() {
		return _documentMapId;
	}

	public void setDocumentMapId(long documentMapId) {
		_documentMapId = documentMapId;
	}

	public long getCompanyId() {
		return _companyId;
	}

	public void setCompanyId(long companyId) {
		_companyId = companyId;
	}

	public long getUserId() {
		return _userId;
	}

	public void setUserId(long userId) {
		_userId = userId;
	}

	public String getUserName() {
		return _userName;
	}

	public void setUserName(String userName) {
		_userName = userName;
	}

	public Date getCreateDate() {
		return _createDate;
	}

	public void setCreateDate(Date createDate) {
		_createDate = createDate;
	}

	public Date getModifiedDate() {
		return _modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		_modifiedDate = modifiedDate;
	}

	public String getSrcGroupId() {
		return _srcGroupId;
	}

	public void setSrcGroupId(String srcGroupId) {
		_srcGroupId = srcGroupId;
	}

	public String getSrcFolderId() {
		return _srcFolderId;
	}

	public void setSrcFolderId(String srcFolderId) {
		_srcFolderId = srcFolderId;
	}

	public String getSrcParentFolderId() {
		return _srcParentFolderId;
	}

	public void setSrcParentFolderId(String srcParentFolderId) {
		_srcParentFolderId = srcParentFolderId;
	}

	public String getSrcFileId() {
		return _srcFileId;
	}

	public void setSrcFileId(String srcFileId) {
		_srcFileId = srcFileId;
	}

	public String getSrcName() {
		return _srcName;
	}

	public void setSrcName(String srcName) {
		_srcName = srcName;
	}

	public String getDesUrl() {
		return _desUrl;
	}

	public void setDesUrl(String desUrl) {
		_desUrl = desUrl;
	}

	public long getDesFileEntryId() {
		return _desFileEntryId;
	}

	public void setDesFileEntryId(long desFileEntryId) {
		_desFileEntryId = desFileEntryId;
	}

	public long getDesFolderId() {
		return _desFolderId;
	}

	public void setDesFolderId(long desFolderId) {
		_desFolderId = desFolderId;
	}

	public long getDesParentFolderId() {
		return _desParentFolderId;
	}

	public void setDesParentFolderId(long desParentFolderId) {
		_desParentFolderId = desParentFolderId;
	}

	public int getStatus() {
		return _status;
	}

	public void setStatus(int status) {
		_status = status;
	}

	public int getType() {
		return _type;
	}

	public void setType(int type) {
		_type = type;
	}

	public String getExtension() {
		return _extension;
	}

	public void setExtension(String extension) {
		_extension = extension;
	}

	public int getContentType() {
		return _contentType;
	}

	public void setContentType(int contentType) {
		_contentType = contentType;
	}

	public String getTitle() {
		return _title;
	}

	public void setTitle(String title) {
		_title = title;
	}

	public String getSrcUrl() {
		return _srcUrl;
	}

	public void setSrcUrl(String srcUrl) {
		_srcUrl = srcUrl;
	}

	private String _uuid;
	private long _documentMapId;
	private long _companyId;
	private long _userId;
	private String _userName;
	private Date _createDate;
	private Date _modifiedDate;
	private String _srcGroupId;
	private String _srcFolderId;
	private String _srcParentFolderId;
	private String _srcFileId;
	private String _srcName;
	private String _desUrl;
	private long _desFileEntryId;
	private long _desFolderId;
	private long _desParentFolderId;
	private int _status;
	private int _type;
	private String _extension;
	private int _contentType;
	private String _title;
	private String _srcUrl;

}