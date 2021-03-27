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
public class OrganizationMapSoap implements Serializable {

	public static OrganizationMapSoap toSoapModel(OrganizationMap model) {
		OrganizationMapSoap soapModel = new OrganizationMapSoap();

		soapModel.setUuid(model.getUuid());
		soapModel.setOrganizationMapId(model.getOrganizationMapId());
		soapModel.setCompanyId(model.getCompanyId());
		soapModel.setUserId(model.getUserId());
		soapModel.setUserName(model.getUserName());
		soapModel.setCreateDate(model.getCreateDate());
		soapModel.setModifiedDate(model.getModifiedDate());
		soapModel.setSrcOrganizationId(model.getSrcOrganizationId());
		soapModel.setSrcGroupId(model.getSrcGroupId());
		soapModel.setSrcDomain(model.getSrcDomain());
		soapModel.setSrcURL(model.getSrcURL());
		soapModel.setSrcLanguageId(model.getSrcLanguageId());
		soapModel.setDesOrganizationId(model.getDesOrganizationId());
		soapModel.setDesGroupId(model.getDesGroupId());
		soapModel.setDesLanguageId(model.getDesLanguageId());
		soapModel.setDesDomain(model.getDesDomain());
		soapModel.setTitle(model.getTitle());

		return soapModel;
	}

	public static OrganizationMapSoap[] toSoapModels(OrganizationMap[] models) {
		OrganizationMapSoap[] soapModels =
			new OrganizationMapSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static OrganizationMapSoap[][] toSoapModels(
		OrganizationMap[][] models) {

		OrganizationMapSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels =
				new OrganizationMapSoap[models.length][models[0].length];
		}
		else {
			soapModels = new OrganizationMapSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static OrganizationMapSoap[] toSoapModels(
		List<OrganizationMap> models) {

		List<OrganizationMapSoap> soapModels =
			new ArrayList<OrganizationMapSoap>(models.size());

		for (OrganizationMap model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new OrganizationMapSoap[soapModels.size()]);
	}

	public OrganizationMapSoap() {
	}

	public long getPrimaryKey() {
		return _organizationMapId;
	}

	public void setPrimaryKey(long pk) {
		setOrganizationMapId(pk);
	}

	public String getUuid() {
		return _uuid;
	}

	public void setUuid(String uuid) {
		_uuid = uuid;
	}

	public long getOrganizationMapId() {
		return _organizationMapId;
	}

	public void setOrganizationMapId(long organizationMapId) {
		_organizationMapId = organizationMapId;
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

	public String getSrcOrganizationId() {
		return _srcOrganizationId;
	}

	public void setSrcOrganizationId(String srcOrganizationId) {
		_srcOrganizationId = srcOrganizationId;
	}

	public String getSrcGroupId() {
		return _srcGroupId;
	}

	public void setSrcGroupId(String srcGroupId) {
		_srcGroupId = srcGroupId;
	}

	public String getSrcDomain() {
		return _srcDomain;
	}

	public void setSrcDomain(String srcDomain) {
		_srcDomain = srcDomain;
	}

	public String getSrcURL() {
		return _srcURL;
	}

	public void setSrcURL(String srcURL) {
		_srcURL = srcURL;
	}

	public String getSrcLanguageId() {
		return _srcLanguageId;
	}

	public void setSrcLanguageId(String srcLanguageId) {
		_srcLanguageId = srcLanguageId;
	}

	public long getDesOrganizationId() {
		return _desOrganizationId;
	}

	public void setDesOrganizationId(long desOrganizationId) {
		_desOrganizationId = desOrganizationId;
	}

	public long getDesGroupId() {
		return _desGroupId;
	}

	public void setDesGroupId(long desGroupId) {
		_desGroupId = desGroupId;
	}

	public String getDesLanguageId() {
		return _desLanguageId;
	}

	public void setDesLanguageId(String desLanguageId) {
		_desLanguageId = desLanguageId;
	}

	public String getDesDomain() {
		return _desDomain;
	}

	public void setDesDomain(String desDomain) {
		_desDomain = desDomain;
	}

	public String getTitle() {
		return _title;
	}

	public void setTitle(String title) {
		_title = title;
	}

	private String _uuid;
	private long _organizationMapId;
	private long _companyId;
	private long _userId;
	private String _userName;
	private Date _createDate;
	private Date _modifiedDate;
	private String _srcOrganizationId;
	private String _srcGroupId;
	private String _srcDomain;
	private String _srcURL;
	private String _srcLanguageId;
	private long _desOrganizationId;
	private long _desGroupId;
	private String _desLanguageId;
	private String _desDomain;
	private String _title;

}