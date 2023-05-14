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

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link LayoutMap}.
 * </p>
 *
 * @author Nader Jafari
 * @see LayoutMap
 * @generated
 */
public class LayoutMapWrapper
	extends BaseModelWrapper<LayoutMap>
	implements LayoutMap, ModelWrapper<LayoutMap> {

	public LayoutMapWrapper(LayoutMap layoutMap) {
		super(layoutMap);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("layoutMapId", getLayoutMapId());
		attributes.put("srcGroupId", getSrcGroupId());
		attributes.put("srcLayoutId", getSrcLayoutId());
		attributes.put("desGroupId", getDesGroupId());
		attributes.put("desLayoutId", getDesLayoutId());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long layoutMapId = (Long)attributes.get("layoutMapId");

		if (layoutMapId != null) {
			setLayoutMapId(layoutMapId);
		}

		String srcGroupId = (String)attributes.get("srcGroupId");

		if (srcGroupId != null) {
			setSrcGroupId(srcGroupId);
		}

		Long srcLayoutId = (Long)attributes.get("srcLayoutId");

		if (srcLayoutId != null) {
			setSrcLayoutId(srcLayoutId);
		}

		Long desGroupId = (Long)attributes.get("desGroupId");

		if (desGroupId != null) {
			setDesGroupId(desGroupId);
		}

		Long desLayoutId = (Long)attributes.get("desLayoutId");

		if (desLayoutId != null) {
			setDesLayoutId(desLayoutId);
		}

		Integer status = (Integer)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	/**
	 * Returns the des group ID of this layout map.
	 *
	 * @return the des group ID of this layout map
	 */
	@Override
	public long getDesGroupId() {
		return model.getDesGroupId();
	}

	/**
	 * Returns the des layout ID of this layout map.
	 *
	 * @return the des layout ID of this layout map
	 */
	@Override
	public long getDesLayoutId() {
		return model.getDesLayoutId();
	}

	/**
	 * Returns the layout map ID of this layout map.
	 *
	 * @return the layout map ID of this layout map
	 */
	@Override
	public long getLayoutMapId() {
		return model.getLayoutMapId();
	}

	/**
	 * Returns the primary key of this layout map.
	 *
	 * @return the primary key of this layout map
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the src group ID of this layout map.
	 *
	 * @return the src group ID of this layout map
	 */
	@Override
	public String getSrcGroupId() {
		return model.getSrcGroupId();
	}

	/**
	 * Returns the src layout ID of this layout map.
	 *
	 * @return the src layout ID of this layout map
	 */
	@Override
	public long getSrcLayoutId() {
		return model.getSrcLayoutId();
	}

	/**
	 * Returns the status of this layout map.
	 *
	 * @return the status of this layout map
	 */
	@Override
	public int getStatus() {
		return model.getStatus();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the des group ID of this layout map.
	 *
	 * @param desGroupId the des group ID of this layout map
	 */
	@Override
	public void setDesGroupId(long desGroupId) {
		model.setDesGroupId(desGroupId);
	}

	/**
	 * Sets the des layout ID of this layout map.
	 *
	 * @param desLayoutId the des layout ID of this layout map
	 */
	@Override
	public void setDesLayoutId(long desLayoutId) {
		model.setDesLayoutId(desLayoutId);
	}

	/**
	 * Sets the layout map ID of this layout map.
	 *
	 * @param layoutMapId the layout map ID of this layout map
	 */
	@Override
	public void setLayoutMapId(long layoutMapId) {
		model.setLayoutMapId(layoutMapId);
	}

	/**
	 * Sets the primary key of this layout map.
	 *
	 * @param primaryKey the primary key of this layout map
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the src group ID of this layout map.
	 *
	 * @param srcGroupId the src group ID of this layout map
	 */
	@Override
	public void setSrcGroupId(String srcGroupId) {
		model.setSrcGroupId(srcGroupId);
	}

	/**
	 * Sets the src layout ID of this layout map.
	 *
	 * @param srcLayoutId the src layout ID of this layout map
	 */
	@Override
	public void setSrcLayoutId(long srcLayoutId) {
		model.setSrcLayoutId(srcLayoutId);
	}

	/**
	 * Sets the status of this layout map.
	 *
	 * @param status the status of this layout map
	 */
	@Override
	public void setStatus(int status) {
		model.setStatus(status);
	}

	@Override
	protected LayoutMapWrapper wrap(LayoutMap layoutMap) {
		return new LayoutMapWrapper(layoutMap);
	}

}
