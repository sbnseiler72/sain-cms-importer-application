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

import ir.sain.cmsimporter.model.StructureMap;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing StructureMap in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class StructureMapCacheModel
	implements CacheModel<StructureMap>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof StructureMapCacheModel)) {
			return false;
		}

		StructureMapCacheModel structureMapCacheModel =
			(StructureMapCacheModel)object;

		if (structureMapId == structureMapCacheModel.structureMapId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, structureMapId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(25);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", structureMapId=");
		sb.append(structureMapId);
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
		sb.append(", srcStructureId=");
		sb.append(srcStructureId);
		sb.append(", srcGroupId=");
		sb.append(srcGroupId);
		sb.append(", desStructureId=");
		sb.append(desStructureId);
		sb.append(", desGroupId=");
		sb.append(desGroupId);
		sb.append(", title=");
		sb.append(title);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public StructureMap toEntityModel() {
		StructureMapImpl structureMapImpl = new StructureMapImpl();

		if (uuid == null) {
			structureMapImpl.setUuid("");
		}
		else {
			structureMapImpl.setUuid(uuid);
		}

		structureMapImpl.setStructureMapId(structureMapId);
		structureMapImpl.setCompanyId(companyId);
		structureMapImpl.setUserId(userId);

		if (userName == null) {
			structureMapImpl.setUserName("");
		}
		else {
			structureMapImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			structureMapImpl.setCreateDate(null);
		}
		else {
			structureMapImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			structureMapImpl.setModifiedDate(null);
		}
		else {
			structureMapImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (srcStructureId == null) {
			structureMapImpl.setSrcStructureId("");
		}
		else {
			structureMapImpl.setSrcStructureId(srcStructureId);
		}

		if (srcGroupId == null) {
			structureMapImpl.setSrcGroupId("");
		}
		else {
			structureMapImpl.setSrcGroupId(srcGroupId);
		}

		structureMapImpl.setDesStructureId(desStructureId);
		structureMapImpl.setDesGroupId(desGroupId);

		if (title == null) {
			structureMapImpl.setTitle("");
		}
		else {
			structureMapImpl.setTitle(title);
		}

		structureMapImpl.resetOriginalValues();

		return structureMapImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		structureMapId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		srcStructureId = objectInput.readUTF();
		srcGroupId = objectInput.readUTF();

		desStructureId = objectInput.readLong();

		desGroupId = objectInput.readLong();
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

		objectOutput.writeLong(structureMapId);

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

		if (srcStructureId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcStructureId);
		}

		if (srcGroupId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcGroupId);
		}

		objectOutput.writeLong(desStructureId);

		objectOutput.writeLong(desGroupId);

		if (title == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(title);
		}
	}

	public String uuid;
	public long structureMapId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String srcStructureId;
	public String srcGroupId;
	public long desStructureId;
	public long desGroupId;
	public String title;

}