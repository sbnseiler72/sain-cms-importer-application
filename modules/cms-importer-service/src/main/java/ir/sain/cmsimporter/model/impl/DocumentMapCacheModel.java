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

import ir.sain.cmsimporter.model.DocumentMap;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing DocumentMap in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class DocumentMapCacheModel
	implements CacheModel<DocumentMap>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof DocumentMapCacheModel)) {
			return false;
		}

		DocumentMapCacheModel documentMapCacheModel =
			(DocumentMapCacheModel)object;

		if (documentMapId == documentMapCacheModel.documentMapId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, documentMapId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(45);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", documentMapId=");
		sb.append(documentMapId);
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
		sb.append(", srcGroupId=");
		sb.append(srcGroupId);
		sb.append(", srcFolderId=");
		sb.append(srcFolderId);
		sb.append(", srcParentFolderId=");
		sb.append(srcParentFolderId);
		sb.append(", srcFileId=");
		sb.append(srcFileId);
		sb.append(", srcName=");
		sb.append(srcName);
		sb.append(", desUrl=");
		sb.append(desUrl);
		sb.append(", desFileEntryId=");
		sb.append(desFileEntryId);
		sb.append(", desFolderId=");
		sb.append(desFolderId);
		sb.append(", desParentFolderId=");
		sb.append(desParentFolderId);
		sb.append(", type=");
		sb.append(type);
		sb.append(", extension=");
		sb.append(extension);
		sb.append(", contentType=");
		sb.append(contentType);
		sb.append(", title=");
		sb.append(title);
		sb.append(", srcUrl=");
		sb.append(srcUrl);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public DocumentMap toEntityModel() {
		DocumentMapImpl documentMapImpl = new DocumentMapImpl();

		if (uuid == null) {
			documentMapImpl.setUuid("");
		}
		else {
			documentMapImpl.setUuid(uuid);
		}

		documentMapImpl.setDocumentMapId(documentMapId);
		documentMapImpl.setCompanyId(companyId);
		documentMapImpl.setUserId(userId);

		if (userName == null) {
			documentMapImpl.setUserName("");
		}
		else {
			documentMapImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			documentMapImpl.setCreateDate(null);
		}
		else {
			documentMapImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			documentMapImpl.setModifiedDate(null);
		}
		else {
			documentMapImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (srcGroupId == null) {
			documentMapImpl.setSrcGroupId("");
		}
		else {
			documentMapImpl.setSrcGroupId(srcGroupId);
		}

		if (srcFolderId == null) {
			documentMapImpl.setSrcFolderId("");
		}
		else {
			documentMapImpl.setSrcFolderId(srcFolderId);
		}

		if (srcParentFolderId == null) {
			documentMapImpl.setSrcParentFolderId("");
		}
		else {
			documentMapImpl.setSrcParentFolderId(srcParentFolderId);
		}

		if (srcFileId == null) {
			documentMapImpl.setSrcFileId("");
		}
		else {
			documentMapImpl.setSrcFileId(srcFileId);
		}

		if (srcName == null) {
			documentMapImpl.setSrcName("");
		}
		else {
			documentMapImpl.setSrcName(srcName);
		}

		if (desUrl == null) {
			documentMapImpl.setDesUrl("");
		}
		else {
			documentMapImpl.setDesUrl(desUrl);
		}

		documentMapImpl.setDesFileEntryId(desFileEntryId);
		documentMapImpl.setDesFolderId(desFolderId);
		documentMapImpl.setDesParentFolderId(desParentFolderId);
		documentMapImpl.setType(type);

		if (extension == null) {
			documentMapImpl.setExtension("");
		}
		else {
			documentMapImpl.setExtension(extension);
		}

		documentMapImpl.setContentType(contentType);

		if (title == null) {
			documentMapImpl.setTitle("");
		}
		else {
			documentMapImpl.setTitle(title);
		}

		if (srcUrl == null) {
			documentMapImpl.setSrcUrl("");
		}
		else {
			documentMapImpl.setSrcUrl(srcUrl);
		}

		documentMapImpl.setStatus(status);

		documentMapImpl.resetOriginalValues();

		return documentMapImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		documentMapId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		srcGroupId = objectInput.readUTF();
		srcFolderId = objectInput.readUTF();
		srcParentFolderId = objectInput.readUTF();
		srcFileId = objectInput.readUTF();
		srcName = objectInput.readUTF();
		desUrl = objectInput.readUTF();

		desFileEntryId = objectInput.readLong();

		desFolderId = objectInput.readLong();

		desParentFolderId = objectInput.readLong();

		type = objectInput.readInt();
		extension = objectInput.readUTF();

		contentType = objectInput.readInt();
		title = objectInput.readUTF();
		srcUrl = objectInput.readUTF();

		status = objectInput.readInt();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(documentMapId);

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

		if (srcGroupId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcGroupId);
		}

		if (srcFolderId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcFolderId);
		}

		if (srcParentFolderId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcParentFolderId);
		}

		if (srcFileId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcFileId);
		}

		if (srcName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcName);
		}

		if (desUrl == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(desUrl);
		}

		objectOutput.writeLong(desFileEntryId);

		objectOutput.writeLong(desFolderId);

		objectOutput.writeLong(desParentFolderId);

		objectOutput.writeInt(type);

		if (extension == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(extension);
		}

		objectOutput.writeInt(contentType);

		if (title == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(title);
		}

		if (srcUrl == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcUrl);
		}

		objectOutput.writeInt(status);
	}

	public String uuid;
	public long documentMapId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String srcGroupId;
	public String srcFolderId;
	public String srcParentFolderId;
	public String srcFileId;
	public String srcName;
	public String desUrl;
	public long desFileEntryId;
	public long desFolderId;
	public long desParentFolderId;
	public int type;
	public String extension;
	public int contentType;
	public String title;
	public String srcUrl;
	public int status;

}