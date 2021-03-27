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
 * This class is used by SOAP remote services, specifically {@link ir.sain.cmsimporter.service.http.ConvertSettingServiceSoap}.
 *
 * @author Nader Jafari
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ConvertSettingSoap implements Serializable {

	public static ConvertSettingSoap toSoapModel(ConvertSetting model) {
		ConvertSettingSoap soapModel = new ConvertSettingSoap();

		soapModel.setConvertSettingId(model.getConvertSettingId());
		soapModel.setCompanyId(model.getCompanyId());
		soapModel.setUserId(model.getUserId());
		soapModel.setUserName(model.getUserName());
		soapModel.setCreateDate(model.getCreateDate());
		soapModel.setModifiedDate(model.getModifiedDate());
		soapModel.setType(model.getType());
		soapModel.setTypeSettings(model.getTypeSettings());

		return soapModel;
	}

	public static ConvertSettingSoap[] toSoapModels(ConvertSetting[] models) {
		ConvertSettingSoap[] soapModels = new ConvertSettingSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static ConvertSettingSoap[][] toSoapModels(
		ConvertSetting[][] models) {

		ConvertSettingSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels =
				new ConvertSettingSoap[models.length][models[0].length];
		}
		else {
			soapModels = new ConvertSettingSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static ConvertSettingSoap[] toSoapModels(
		List<ConvertSetting> models) {

		List<ConvertSettingSoap> soapModels = new ArrayList<ConvertSettingSoap>(
			models.size());

		for (ConvertSetting model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new ConvertSettingSoap[soapModels.size()]);
	}

	public ConvertSettingSoap() {
	}

	public long getPrimaryKey() {
		return _convertSettingId;
	}

	public void setPrimaryKey(long pk) {
		setConvertSettingId(pk);
	}

	public long getConvertSettingId() {
		return _convertSettingId;
	}

	public void setConvertSettingId(long convertSettingId) {
		_convertSettingId = convertSettingId;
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

	public String getType() {
		return _type;
	}

	public void setType(String type) {
		_type = type;
	}

	public String getTypeSettings() {
		return _typeSettings;
	}

	public void setTypeSettings(String typeSettings) {
		_typeSettings = typeSettings;
	}

	private long _convertSettingId;
	private long _companyId;
	private long _userId;
	private String _userName;
	private Date _createDate;
	private Date _modifiedDate;
	private String _type;
	private String _typeSettings;

}