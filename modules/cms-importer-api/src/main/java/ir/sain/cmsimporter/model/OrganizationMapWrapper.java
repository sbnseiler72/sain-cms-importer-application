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
 * This class is a wrapper for {@link OrganizationMap}.
 * </p>
 *
 * @author Nader Jafari
 * @see OrganizationMap
 * @generated
 */
public class OrganizationMapWrapper
	extends BaseModelWrapper<OrganizationMap>
	implements ModelWrapper<OrganizationMap>, OrganizationMap {

	public OrganizationMapWrapper(OrganizationMap organizationMap) {
		super(organizationMap);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("organizationMapId", getOrganizationMapId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("srcOrganizationId", getSrcOrganizationId());
		attributes.put("srcGroupId", getSrcGroupId());
		attributes.put("srcDomain", getSrcDomain());
		attributes.put("srcURL", getSrcURL());
		attributes.put("srcLanguageId", getSrcLanguageId());
		attributes.put("desOrganizationId", getDesOrganizationId());
		attributes.put("desGroupId", getDesGroupId());
		attributes.put("desLanguageId", getDesLanguageId());
		attributes.put("desDomain", getDesDomain());
		attributes.put("title", getTitle());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long organizationMapId = (Long)attributes.get("organizationMapId");

		if (organizationMapId != null) {
			setOrganizationMapId(organizationMapId);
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

		String srcOrganizationId = (String)attributes.get("srcOrganizationId");

		if (srcOrganizationId != null) {
			setSrcOrganizationId(srcOrganizationId);
		}

		String srcGroupId = (String)attributes.get("srcGroupId");

		if (srcGroupId != null) {
			setSrcGroupId(srcGroupId);
		}

		String srcDomain = (String)attributes.get("srcDomain");

		if (srcDomain != null) {
			setSrcDomain(srcDomain);
		}

		String srcURL = (String)attributes.get("srcURL");

		if (srcURL != null) {
			setSrcURL(srcURL);
		}

		String srcLanguageId = (String)attributes.get("srcLanguageId");

		if (srcLanguageId != null) {
			setSrcLanguageId(srcLanguageId);
		}

		Long desOrganizationId = (Long)attributes.get("desOrganizationId");

		if (desOrganizationId != null) {
			setDesOrganizationId(desOrganizationId);
		}

		Long desGroupId = (Long)attributes.get("desGroupId");

		if (desGroupId != null) {
			setDesGroupId(desGroupId);
		}

		String desLanguageId = (String)attributes.get("desLanguageId");

		if (desLanguageId != null) {
			setDesLanguageId(desLanguageId);
		}

		String desDomain = (String)attributes.get("desDomain");

		if (desDomain != null) {
			setDesDomain(desDomain);
		}

		String title = (String)attributes.get("title");

		if (title != null) {
			setTitle(title);
		}
	}

	/**
	 * Returns the company ID of this organization map.
	 *
	 * @return the company ID of this organization map
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this organization map.
	 *
	 * @return the create date of this organization map
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the des domain of this organization map.
	 *
	 * @return the des domain of this organization map
	 */
	@Override
	public String getDesDomain() {
		return model.getDesDomain();
	}

	/**
	 * Returns the des group ID of this organization map.
	 *
	 * @return the des group ID of this organization map
	 */
	@Override
	public long getDesGroupId() {
		return model.getDesGroupId();
	}

	/**
	 * Returns the des language ID of this organization map.
	 *
	 * @return the des language ID of this organization map
	 */
	@Override
	public String getDesLanguageId() {
		return model.getDesLanguageId();
	}

	/**
	 * Returns the des organization ID of this organization map.
	 *
	 * @return the des organization ID of this organization map
	 */
	@Override
	public long getDesOrganizationId() {
		return model.getDesOrganizationId();
	}

	/**
	 * Returns the modified date of this organization map.
	 *
	 * @return the modified date of this organization map
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the organization map ID of this organization map.
	 *
	 * @return the organization map ID of this organization map
	 */
	@Override
	public long getOrganizationMapId() {
		return model.getOrganizationMapId();
	}

	/**
	 * Returns the primary key of this organization map.
	 *
	 * @return the primary key of this organization map
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the src domain of this organization map.
	 *
	 * @return the src domain of this organization map
	 */
	@Override
	public String getSrcDomain() {
		return model.getSrcDomain();
	}

	/**
	 * Returns the src group ID of this organization map.
	 *
	 * @return the src group ID of this organization map
	 */
	@Override
	public String getSrcGroupId() {
		return model.getSrcGroupId();
	}

	/**
	 * Returns the src language ID of this organization map.
	 *
	 * @return the src language ID of this organization map
	 */
	@Override
	public String getSrcLanguageId() {
		return model.getSrcLanguageId();
	}

	/**
	 * Returns the src organization ID of this organization map.
	 *
	 * @return the src organization ID of this organization map
	 */
	@Override
	public String getSrcOrganizationId() {
		return model.getSrcOrganizationId();
	}

	/**
	 * Returns the src url of this organization map.
	 *
	 * @return the src url of this organization map
	 */
	@Override
	public String getSrcURL() {
		return model.getSrcURL();
	}

	/**
	 * Returns the title of this organization map.
	 *
	 * @return the title of this organization map
	 */
	@Override
	public String getTitle() {
		return model.getTitle();
	}

	/**
	 * Returns the user ID of this organization map.
	 *
	 * @return the user ID of this organization map
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this organization map.
	 *
	 * @return the user name of this organization map
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this organization map.
	 *
	 * @return the user uuid of this organization map
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this organization map.
	 *
	 * @return the uuid of this organization map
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
	 * Sets the company ID of this organization map.
	 *
	 * @param companyId the company ID of this organization map
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this organization map.
	 *
	 * @param createDate the create date of this organization map
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the des domain of this organization map.
	 *
	 * @param desDomain the des domain of this organization map
	 */
	@Override
	public void setDesDomain(String desDomain) {
		model.setDesDomain(desDomain);
	}

	/**
	 * Sets the des group ID of this organization map.
	 *
	 * @param desGroupId the des group ID of this organization map
	 */
	@Override
	public void setDesGroupId(long desGroupId) {
		model.setDesGroupId(desGroupId);
	}

	/**
	 * Sets the des language ID of this organization map.
	 *
	 * @param desLanguageId the des language ID of this organization map
	 */
	@Override
	public void setDesLanguageId(String desLanguageId) {
		model.setDesLanguageId(desLanguageId);
	}

	/**
	 * Sets the des organization ID of this organization map.
	 *
	 * @param desOrganizationId the des organization ID of this organization map
	 */
	@Override
	public void setDesOrganizationId(long desOrganizationId) {
		model.setDesOrganizationId(desOrganizationId);
	}

	/**
	 * Sets the modified date of this organization map.
	 *
	 * @param modifiedDate the modified date of this organization map
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the organization map ID of this organization map.
	 *
	 * @param organizationMapId the organization map ID of this organization map
	 */
	@Override
	public void setOrganizationMapId(long organizationMapId) {
		model.setOrganizationMapId(organizationMapId);
	}

	/**
	 * Sets the primary key of this organization map.
	 *
	 * @param primaryKey the primary key of this organization map
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the src domain of this organization map.
	 *
	 * @param srcDomain the src domain of this organization map
	 */
	@Override
	public void setSrcDomain(String srcDomain) {
		model.setSrcDomain(srcDomain);
	}

	/**
	 * Sets the src group ID of this organization map.
	 *
	 * @param srcGroupId the src group ID of this organization map
	 */
	@Override
	public void setSrcGroupId(String srcGroupId) {
		model.setSrcGroupId(srcGroupId);
	}

	/**
	 * Sets the src language ID of this organization map.
	 *
	 * @param srcLanguageId the src language ID of this organization map
	 */
	@Override
	public void setSrcLanguageId(String srcLanguageId) {
		model.setSrcLanguageId(srcLanguageId);
	}

	/**
	 * Sets the src organization ID of this organization map.
	 *
	 * @param srcOrganizationId the src organization ID of this organization map
	 */
	@Override
	public void setSrcOrganizationId(String srcOrganizationId) {
		model.setSrcOrganizationId(srcOrganizationId);
	}

	/**
	 * Sets the src url of this organization map.
	 *
	 * @param srcURL the src url of this organization map
	 */
	@Override
	public void setSrcURL(String srcURL) {
		model.setSrcURL(srcURL);
	}

	/**
	 * Sets the title of this organization map.
	 *
	 * @param title the title of this organization map
	 */
	@Override
	public void setTitle(String title) {
		model.setTitle(title);
	}

	/**
	 * Sets the user ID of this organization map.
	 *
	 * @param userId the user ID of this organization map
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this organization map.
	 *
	 * @param userName the user name of this organization map
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this organization map.
	 *
	 * @param userUuid the user uuid of this organization map
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this organization map.
	 *
	 * @param uuid the uuid of this organization map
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
	protected OrganizationMapWrapper wrap(OrganizationMap organizationMap) {
		return new OrganizationMapWrapper(organizationMap);
	}

}