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
 * This class is used by SOAP remote services.
 *
 * @author Nader Jafari
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class StructureMapSoap implements Serializable {

	public static StructureMapSoap toSoapModel(StructureMap model) {
		StructureMapSoap soapModel = new StructureMapSoap();

		soapModel.setUuid(model.getUuid());
		soapModel.setStructureMapId(model.getStructureMapId());
		soapModel.setCompanyId(model.getCompanyId());
		soapModel.setUserId(model.getUserId());
		soapModel.setUserName(model.getUserName());
		soapModel.setCreateDate(model.getCreateDate());
		soapModel.setModifiedDate(model.getModifiedDate());
		soapModel.setSrcStructureId(model.getSrcStructureId());
		soapModel.setSrcGroupId(model.getSrcGroupId());
		soapModel.setDesStructureId(model.getDesStructureId());
		soapModel.setDesGroupId(model.getDesGroupId());
		soapModel.setTitle(model.getTitle());

		return soapModel;
	}

	public static StructureMapSoap[] toSoapModels(StructureMap[] models) {
		StructureMapSoap[] soapModels = new StructureMapSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static StructureMapSoap[][] toSoapModels(StructureMap[][] models) {
		StructureMapSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new StructureMapSoap[models.length][models[0].length];
		}
		else {
			soapModels = new StructureMapSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static StructureMapSoap[] toSoapModels(List<StructureMap> models) {
		List<StructureMapSoap> soapModels = new ArrayList<StructureMapSoap>(
			models.size());

		for (StructureMap model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new StructureMapSoap[soapModels.size()]);
	}

	public StructureMapSoap() {
	}

	public long getPrimaryKey() {
		return _structureMapId;
	}

	public void setPrimaryKey(long pk) {
		setStructureMapId(pk);
	}

	public String getUuid() {
		return _uuid;
	}

	public void setUuid(String uuid) {
		_uuid = uuid;
	}

	public long getStructureMapId() {
		return _structureMapId;
	}

	public void setStructureMapId(long structureMapId) {
		_structureMapId = structureMapId;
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

	public String getSrcStructureId() {
		return _srcStructureId;
	}

	public void setSrcStructureId(String srcStructureId) {
		_srcStructureId = srcStructureId;
	}

	public String getSrcGroupId() {
		return _srcGroupId;
	}

	public void setSrcGroupId(String srcGroupId) {
		_srcGroupId = srcGroupId;
	}

	public long getDesStructureId() {
		return _desStructureId;
	}

	public void setDesStructureId(long desStructureId) {
		_desStructureId = desStructureId;
	}

	public long getDesGroupId() {
		return _desGroupId;
	}

	public void setDesGroupId(long desGroupId) {
		_desGroupId = desGroupId;
	}

	public String getTitle() {
		return _title;
	}

	public void setTitle(String title) {
		_title = title;
	}

	private String _uuid;
	private long _structureMapId;
	private long _companyId;
	private long _userId;
	private String _userName;
	private Date _createDate;
	private Date _modifiedDate;
	private String _srcStructureId;
	private String _srcGroupId;
	private long _desStructureId;
	private long _desGroupId;
	private String _title;

}