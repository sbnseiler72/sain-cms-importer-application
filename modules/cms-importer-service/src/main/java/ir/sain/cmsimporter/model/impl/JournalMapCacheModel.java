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

import ir.sain.cmsimporter.model.JournalMap;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing JournalMap in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class JournalMapCacheModel
	implements CacheModel<JournalMap>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof JournalMapCacheModel)) {
			return false;
		}

		JournalMapCacheModel journalMapCacheModel =
			(JournalMapCacheModel)object;

		if (journalMapId == journalMapCacheModel.journalMapId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, journalMapId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(15);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", journalMapId=");
		sb.append(journalMapId);
		sb.append(", srcGroupId=");
		sb.append(srcGroupId);
		sb.append(", srcJournalId=");
		sb.append(srcJournalId);
		sb.append(", desJournalId=");
		sb.append(desJournalId);
		sb.append(", type=");
		sb.append(type);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public JournalMap toEntityModel() {
		JournalMapImpl journalMapImpl = new JournalMapImpl();

		if (uuid == null) {
			journalMapImpl.setUuid("");
		}
		else {
			journalMapImpl.setUuid(uuid);
		}

		journalMapImpl.setJournalMapId(journalMapId);

		if (srcGroupId == null) {
			journalMapImpl.setSrcGroupId("");
		}
		else {
			journalMapImpl.setSrcGroupId(srcGroupId);
		}

		if (srcJournalId == null) {
			journalMapImpl.setSrcJournalId("");
		}
		else {
			journalMapImpl.setSrcJournalId(srcJournalId);
		}

		journalMapImpl.setDesJournalId(desJournalId);

		if (type == null) {
			journalMapImpl.setType("");
		}
		else {
			journalMapImpl.setType(type);
		}

		journalMapImpl.setStatus(status);

		journalMapImpl.resetOriginalValues();

		return journalMapImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		journalMapId = objectInput.readLong();
		srcGroupId = objectInput.readUTF();
		srcJournalId = objectInput.readUTF();

		desJournalId = objectInput.readLong();
		type = objectInput.readUTF();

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

		objectOutput.writeLong(journalMapId);

		if (srcGroupId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcGroupId);
		}

		if (srcJournalId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcJournalId);
		}

		objectOutput.writeLong(desJournalId);

		if (type == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(type);
		}

		objectOutput.writeInt(status);
	}

	public String uuid;
	public long journalMapId;
	public String srcGroupId;
	public String srcJournalId;
	public long desJournalId;
	public String type;
	public int status;

}