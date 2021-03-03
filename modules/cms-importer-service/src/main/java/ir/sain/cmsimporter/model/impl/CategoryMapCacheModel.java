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

import ir.sain.cmsimporter.model.CategoryMap;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing CategoryMap in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class CategoryMapCacheModel
	implements CacheModel<CategoryMap>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof CategoryMapCacheModel)) {
			return false;
		}

		CategoryMapCacheModel categoryMapCacheModel =
			(CategoryMapCacheModel)object;

		if (categoryMapId == categoryMapCacheModel.categoryMapId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, categoryMapId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(17);

		sb.append("{categoryMapId=");
		sb.append(categoryMapId);
		sb.append(", srcGroupId=");
		sb.append(srcGroupId);
		sb.append(", desGroupId=");
		sb.append(desGroupId);
		sb.append(", srcTpID=");
		sb.append(srcTpID);
		sb.append(", desCategoryId=");
		sb.append(desCategoryId);
		sb.append(", title=");
		sb.append(title);
		sb.append(", vocabulary=");
		sb.append(vocabulary);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public CategoryMap toEntityModel() {
		CategoryMapImpl categoryMapImpl = new CategoryMapImpl();

		categoryMapImpl.setCategoryMapId(categoryMapId);

		if (srcGroupId == null) {
			categoryMapImpl.setSrcGroupId("");
		}
		else {
			categoryMapImpl.setSrcGroupId(srcGroupId);
		}

		categoryMapImpl.setDesGroupId(desGroupId);
		categoryMapImpl.setSrcTpID(srcTpID);
		categoryMapImpl.setDesCategoryId(desCategoryId);

		if (title == null) {
			categoryMapImpl.setTitle("");
		}
		else {
			categoryMapImpl.setTitle(title);
		}

		if (vocabulary == null) {
			categoryMapImpl.setVocabulary("");
		}
		else {
			categoryMapImpl.setVocabulary(vocabulary);
		}

		categoryMapImpl.setStatus(status);

		categoryMapImpl.resetOriginalValues();

		return categoryMapImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		categoryMapId = objectInput.readLong();
		srcGroupId = objectInput.readUTF();

		desGroupId = objectInput.readLong();

		srcTpID = objectInput.readLong();

		desCategoryId = objectInput.readLong();
		title = objectInput.readUTF();
		vocabulary = objectInput.readUTF();

		status = objectInput.readInt();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(categoryMapId);

		if (srcGroupId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcGroupId);
		}

		objectOutput.writeLong(desGroupId);

		objectOutput.writeLong(srcTpID);

		objectOutput.writeLong(desCategoryId);

		if (title == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(title);
		}

		if (vocabulary == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(vocabulary);
		}

		objectOutput.writeInt(status);
	}

	public long categoryMapId;
	public String srcGroupId;
	public long desGroupId;
	public long srcTpID;
	public long desCategoryId;
	public String title;
	public String vocabulary;
	public int status;

}