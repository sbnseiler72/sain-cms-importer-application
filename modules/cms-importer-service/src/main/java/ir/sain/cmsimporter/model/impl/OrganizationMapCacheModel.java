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

import ir.sain.cmsimporter.model.OrganizationMap;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing OrganizationMap in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class OrganizationMapCacheModel
	implements CacheModel<OrganizationMap>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof OrganizationMapCacheModel)) {
			return false;
		}

		OrganizationMapCacheModel organizationMapCacheModel =
			(OrganizationMapCacheModel)object;

		if (organizationMapId == organizationMapCacheModel.organizationMapId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, organizationMapId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(35);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", organizationMapId=");
		sb.append(organizationMapId);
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
		sb.append(", srcOrganizationId=");
		sb.append(srcOrganizationId);
		sb.append(", srcGroupId=");
		sb.append(srcGroupId);
		sb.append(", srcDomain=");
		sb.append(srcDomain);
		sb.append(", srcURL=");
		sb.append(srcURL);
		sb.append(", srcLanguageId=");
		sb.append(srcLanguageId);
		sb.append(", desOrganizationId=");
		sb.append(desOrganizationId);
		sb.append(", desGroupId=");
		sb.append(desGroupId);
		sb.append(", desLanguageId=");
		sb.append(desLanguageId);
		sb.append(", desDomain=");
		sb.append(desDomain);
		sb.append(", title=");
		sb.append(title);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public OrganizationMap toEntityModel() {
		OrganizationMapImpl organizationMapImpl = new OrganizationMapImpl();

		if (uuid == null) {
			organizationMapImpl.setUuid("");
		}
		else {
			organizationMapImpl.setUuid(uuid);
		}

		organizationMapImpl.setOrganizationMapId(organizationMapId);
		organizationMapImpl.setCompanyId(companyId);
		organizationMapImpl.setUserId(userId);

		if (userName == null) {
			organizationMapImpl.setUserName("");
		}
		else {
			organizationMapImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			organizationMapImpl.setCreateDate(null);
		}
		else {
			organizationMapImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			organizationMapImpl.setModifiedDate(null);
		}
		else {
			organizationMapImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (srcOrganizationId == null) {
			organizationMapImpl.setSrcOrganizationId("");
		}
		else {
			organizationMapImpl.setSrcOrganizationId(srcOrganizationId);
		}

		if (srcGroupId == null) {
			organizationMapImpl.setSrcGroupId("");
		}
		else {
			organizationMapImpl.setSrcGroupId(srcGroupId);
		}

		if (srcDomain == null) {
			organizationMapImpl.setSrcDomain("");
		}
		else {
			organizationMapImpl.setSrcDomain(srcDomain);
		}

		if (srcURL == null) {
			organizationMapImpl.setSrcURL("");
		}
		else {
			organizationMapImpl.setSrcURL(srcURL);
		}

		if (srcLanguageId == null) {
			organizationMapImpl.setSrcLanguageId("");
		}
		else {
			organizationMapImpl.setSrcLanguageId(srcLanguageId);
		}

		organizationMapImpl.setDesOrganizationId(desOrganizationId);
		organizationMapImpl.setDesGroupId(desGroupId);

		if (desLanguageId == null) {
			organizationMapImpl.setDesLanguageId("");
		}
		else {
			organizationMapImpl.setDesLanguageId(desLanguageId);
		}

		if (desDomain == null) {
			organizationMapImpl.setDesDomain("");
		}
		else {
			organizationMapImpl.setDesDomain(desDomain);
		}

		if (title == null) {
			organizationMapImpl.setTitle("");
		}
		else {
			organizationMapImpl.setTitle(title);
		}

		organizationMapImpl.resetOriginalValues();

		return organizationMapImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		organizationMapId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		srcOrganizationId = objectInput.readUTF();
		srcGroupId = objectInput.readUTF();
		srcDomain = objectInput.readUTF();
		srcURL = objectInput.readUTF();
		srcLanguageId = objectInput.readUTF();

		desOrganizationId = objectInput.readLong();

		desGroupId = objectInput.readLong();
		desLanguageId = objectInput.readUTF();
		desDomain = objectInput.readUTF();
		title = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(organizationMapId);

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

		if (srcOrganizationId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcOrganizationId);
		}

		if (srcGroupId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcGroupId);
		}

		if (srcDomain == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcDomain);
		}

		if (srcURL == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcURL);
		}

		if (srcLanguageId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcLanguageId);
		}

		objectOutput.writeLong(desOrganizationId);

		objectOutput.writeLong(desGroupId);

		if (desLanguageId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(desLanguageId);
		}

		if (desDomain == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(desDomain);
		}

		if (title == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(title);
		}
	}

	public String uuid;
	public long organizationMapId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String srcOrganizationId;
	public String srcGroupId;
	public String srcDomain;
	public String srcURL;
	public String srcLanguageId;
	public long desOrganizationId;
	public long desGroupId;
	public String desLanguageId;
	public String desDomain;
	public String title;

}