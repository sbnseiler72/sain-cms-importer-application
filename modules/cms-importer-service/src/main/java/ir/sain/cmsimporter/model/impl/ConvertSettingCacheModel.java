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

package ir.sain.cmsimporter.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import ir.sain.cmsimporter.model.ConvertSetting;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing ConvertSetting in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class ConvertSettingCacheModel
	implements CacheModel<ConvertSetting>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof ConvertSettingCacheModel)) {
			return false;
		}

		ConvertSettingCacheModel convertSettingCacheModel =
			(ConvertSettingCacheModel)object;

		if (convertSettingId == convertSettingCacheModel.convertSettingId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, convertSettingId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(17);

		sb.append("{convertSettingId=");
		sb.append(convertSettingId);
		sb.append(", companyId=");
		sb.append(companyId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", userName=");
		sb.append(userName);
		sb.append(", createDate=");
		sb.append(createDate);
		sb.append(", modifiedDate=");
		sb.append(modifiedDate);
		sb.append(", type=");
		sb.append(type);
		sb.append(", typeSettings=");
		sb.append(typeSettings);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public ConvertSetting toEntityModel() {
		ConvertSettingImpl convertSettingImpl = new ConvertSettingImpl();

		convertSettingImpl.setConvertSettingId(convertSettingId);
		convertSettingImpl.setCompanyId(companyId);
		convertSettingImpl.setUserId(userId);

		if (userName == null) {
			convertSettingImpl.setUserName("");
		}
		else {
			convertSettingImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			convertSettingImpl.setCreateDate(null);
		}
		else {
			convertSettingImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			convertSettingImpl.setModifiedDate(null);
		}
		else {
			convertSettingImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (type == null) {
			convertSettingImpl.setType("");
		}
		else {
			convertSettingImpl.setType(type);
		}

		if (typeSettings == null) {
			convertSettingImpl.setTypeSettings("");
		}
		else {
			convertSettingImpl.setTypeSettings(typeSettings);
		}

		convertSettingImpl.resetOriginalValues();

		return convertSettingImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		convertSettingId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		type = objectInput.readUTF();
		typeSettings = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(convertSettingId);

		objectOutput.writeLong(companyId);

		objectOutput.writeLong(userId);

		if (userName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userName);
		}

		objectOutput.writeLong(createDate);
		objectOutput.writeLong(modifiedDate);

		if (type == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(type);
		}

		if (typeSettings == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(typeSettings);
		}
	}

	public long convertSettingId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String type;
	public String typeSettings;

}