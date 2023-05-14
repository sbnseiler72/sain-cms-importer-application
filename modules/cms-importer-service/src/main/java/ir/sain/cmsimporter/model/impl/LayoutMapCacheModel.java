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

import ir.sain.cmsimporter.model.LayoutMap;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * The cache model class for representing LayoutMap in entity cache.
 *
 * @author Nader Jafari
 * @generated
 */
public class LayoutMapCacheModel
	implements CacheModel<LayoutMap>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof LayoutMapCacheModel)) {
			return false;
		}

		LayoutMapCacheModel layoutMapCacheModel = (LayoutMapCacheModel)object;

		if (layoutMapId == layoutMapCacheModel.layoutMapId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, layoutMapId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(13);

		sb.append("{layoutMapId=");
		sb.append(layoutMapId);
		sb.append(", srcGroupId=");
		sb.append(srcGroupId);
		sb.append(", srcLayoutId=");
		sb.append(srcLayoutId);
		sb.append(", desGroupId=");
		sb.append(desGroupId);
		sb.append(", desLayoutId=");
		sb.append(desLayoutId);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public LayoutMap toEntityModel() {
		LayoutMapImpl layoutMapImpl = new LayoutMapImpl();

		layoutMapImpl.setLayoutMapId(layoutMapId);

		if (srcGroupId == null) {
			layoutMapImpl.setSrcGroupId("");
		}
		else {
			layoutMapImpl.setSrcGroupId(srcGroupId);
		}

		layoutMapImpl.setSrcLayoutId(srcLayoutId);
		layoutMapImpl.setDesGroupId(desGroupId);
		layoutMapImpl.setDesLayoutId(desLayoutId);
		layoutMapImpl.setStatus(status);

		layoutMapImpl.resetOriginalValues();

		return layoutMapImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		layoutMapId = objectInput.readLong();
		srcGroupId = objectInput.readUTF();

		srcLayoutId = objectInput.readLong();

		desGroupId = objectInput.readLong();

		desLayoutId = objectInput.readLong();

		status = objectInput.readInt();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(layoutMapId);

		if (srcGroupId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(srcGroupId);
		}

		objectOutput.writeLong(srcLayoutId);

		objectOutput.writeLong(desGroupId);

		objectOutput.writeLong(desLayoutId);

		objectOutput.writeInt(status);
	}

	public long layoutMapId;
	public String srcGroupId;
	public long srcLayoutId;
	public long desGroupId;
	public long desLayoutId;
	public int status;

}
