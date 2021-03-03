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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link ConvertSetting}.
 * </p>
 *
 * @author Nader Jafari
 * @see ConvertSetting
 * @generated
 */
public class ConvertSettingWrapper
	extends BaseModelWrapper<ConvertSetting>
	implements ConvertSetting, ModelWrapper<ConvertSetting> {

	public ConvertSettingWrapper(ConvertSetting convertSetting) {
		super(convertSetting);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("convertSettingId", getConvertSettingId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("type", getType());
		attributes.put("typeSettings", getTypeSettings());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long convertSettingId = (Long)attributes.get("convertSettingId");

		if (convertSettingId != null) {
			setConvertSettingId(convertSettingId);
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

		String type = (String)attributes.get("type");

		if (type != null) {
			setType(type);
		}

		String typeSettings = (String)attributes.get("typeSettings");

		if (typeSettings != null) {
			setTypeSettings(typeSettings);
		}
	}

	/**
	 * Returns the company ID of this convert setting.
	 *
	 * @return the company ID of this convert setting
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the convert setting ID of this convert setting.
	 *
	 * @return the convert setting ID of this convert setting
	 */
	@Override
	public long getConvertSettingId() {
		return model.getConvertSettingId();
	}

	/**
	 * Returns the create date of this convert setting.
	 *
	 * @return the create date of this convert setting
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the modified date of this convert setting.
	 *
	 * @return the modified date of this convert setting
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this convert setting.
	 *
	 * @return the primary key of this convert setting
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	@Override
	public com.liferay.portal.kernel.util.UnicodeProperties
		getSettingsProperties() {

		return model.getSettingsProperties();
	}

	@Override
	public String getSettingsProperty(String key) {
		return model.getSettingsProperty(key);
	}

	/**
	 * Returns the type of this convert setting.
	 *
	 * @return the type of this convert setting
	 */
	@Override
	public String getType() {
		return model.getType();
	}

	/**
	 * Returns the type settings of this convert setting.
	 *
	 * @return the type settings of this convert setting
	 */
	@Override
	public String getTypeSettings() {
		return model.getTypeSettings();
	}

	/**
	 * Returns the user ID of this convert setting.
	 *
	 * @return the user ID of this convert setting
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this convert setting.
	 *
	 * @return the user name of this convert setting
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this convert setting.
	 *
	 * @return the user uuid of this convert setting
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the company ID of this convert setting.
	 *
	 * @param companyId the company ID of this convert setting
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the convert setting ID of this convert setting.
	 *
	 * @param convertSettingId the convert setting ID of this convert setting
	 */
	@Override
	public void setConvertSettingId(long convertSettingId) {
		model.setConvertSettingId(convertSettingId);
	}

	/**
	 * Sets the create date of this convert setting.
	 *
	 * @param createDate the create date of this convert setting
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the modified date of this convert setting.
	 *
	 * @param modifiedDate the modified date of this convert setting
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this convert setting.
	 *
	 * @param primaryKey the primary key of this convert setting
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	@Override
	public void setSettingsProperties(
		com.liferay.portal.kernel.util.UnicodeProperties settingsProperties) {

		model.setSettingsProperties(settingsProperties);
	}

	/**
	 * Sets the type of this convert setting.
	 *
	 * @param type the type of this convert setting
	 */
	@Override
	public void setType(String type) {
		model.setType(type);
	}

	/**
	 * Sets the type settings of this convert setting.
	 *
	 * @param typeSettings the type settings of this convert setting
	 */
	@Override
	public void setTypeSettings(String typeSettings) {
		model.setTypeSettings(typeSettings);
	}

	/**
	 * Sets the user ID of this convert setting.
	 *
	 * @param userId the user ID of this convert setting
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this convert setting.
	 *
	 * @param userName the user name of this convert setting
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this convert setting.
	 *
	 * @param userUuid the user uuid of this convert setting
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	@Override
	protected ConvertSettingWrapper wrap(ConvertSetting convertSetting) {
		return new ConvertSettingWrapper(convertSetting);
	}

}