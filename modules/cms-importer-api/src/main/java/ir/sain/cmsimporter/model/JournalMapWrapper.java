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
 * This class is a wrapper for {@link JournalMap}.
 * </p>
 *
 * @author Nader Jafari
 * @see JournalMap
 * @generated
 */
public class JournalMapWrapper
	extends BaseModelWrapper<JournalMap>
	implements JournalMap, ModelWrapper<JournalMap> {

	public JournalMapWrapper(JournalMap journalMap) {
		super(journalMap);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("journalMapId", getJournalMapId());
		attributes.put("srcGroupId", getSrcGroupId());
		attributes.put("srcJournalId", getSrcJournalId());
		attributes.put("desJournalId", getDesJournalId());
		attributes.put("type", getType());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long journalMapId = (Long)attributes.get("journalMapId");

		if (journalMapId != null) {
			setJournalMapId(journalMapId);
		}

		String srcGroupId = (String)attributes.get("srcGroupId");

		if (srcGroupId != null) {
			setSrcGroupId(srcGroupId);
		}

		String srcJournalId = (String)attributes.get("srcJournalId");

		if (srcJournalId != null) {
			setSrcJournalId(srcJournalId);
		}

		Long desJournalId = (Long)attributes.get("desJournalId");

		if (desJournalId != null) {
			setDesJournalId(desJournalId);
		}

		String type = (String)attributes.get("type");

		if (type != null) {
			setType(type);
		}

		Integer status = (Integer)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	/**
	 * Returns the des journal ID of this journal map.
	 *
	 * @return the des journal ID of this journal map
	 */
	@Override
	public long getDesJournalId() {
		return model.getDesJournalId();
	}

	/**
	 * Returns the journal map ID of this journal map.
	 *
	 * @return the journal map ID of this journal map
	 */
	@Override
	public long getJournalMapId() {
		return model.getJournalMapId();
	}

	/**
	 * Returns the primary key of this journal map.
	 *
	 * @return the primary key of this journal map
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the src group ID of this journal map.
	 *
	 * @return the src group ID of this journal map
	 */
	@Override
	public String getSrcGroupId() {
		return model.getSrcGroupId();
	}

	/**
	 * Returns the src journal ID of this journal map.
	 *
	 * @return the src journal ID of this journal map
	 */
	@Override
	public String getSrcJournalId() {
		return model.getSrcJournalId();
	}

	/**
	 * Returns the status of this journal map.
	 *
	 * @return the status of this journal map
	 */
	@Override
	public int getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the type of this journal map.
	 *
	 * @return the type of this journal map
	 */
	@Override
	public String getType() {
		return model.getType();
	}

	/**
	 * Returns the uuid of this journal map.
	 *
	 * @return the uuid of this journal map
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
	 * Sets the des journal ID of this journal map.
	 *
	 * @param desJournalId the des journal ID of this journal map
	 */
	@Override
	public void setDesJournalId(long desJournalId) {
		model.setDesJournalId(desJournalId);
	}

	/**
	 * Sets the journal map ID of this journal map.
	 *
	 * @param journalMapId the journal map ID of this journal map
	 */
	@Override
	public void setJournalMapId(long journalMapId) {
		model.setJournalMapId(journalMapId);
	}

	/**
	 * Sets the primary key of this journal map.
	 *
	 * @param primaryKey the primary key of this journal map
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the src group ID of this journal map.
	 *
	 * @param srcGroupId the src group ID of this journal map
	 */
	@Override
	public void setSrcGroupId(String srcGroupId) {
		model.setSrcGroupId(srcGroupId);
	}

	/**
	 * Sets the src journal ID of this journal map.
	 *
	 * @param srcJournalId the src journal ID of this journal map
	 */
	@Override
	public void setSrcJournalId(String srcJournalId) {
		model.setSrcJournalId(srcJournalId);
	}

	/**
	 * Sets the status of this journal map.
	 *
	 * @param status the status of this journal map
	 */
	@Override
	public void setStatus(int status) {
		model.setStatus(status);
	}

	/**
	 * Sets the type of this journal map.
	 *
	 * @param type the type of this journal map
	 */
	@Override
	public void setType(String type) {
		model.setType(type);
	}

	/**
	 * Sets the uuid of this journal map.
	 *
	 * @param uuid the uuid of this journal map
	 */
	@Override
	public void setUuid(String uuid) {
		model.setUuid(uuid);
	}

	@Override
	protected JournalMapWrapper wrap(JournalMap journalMap) {
		return new JournalMapWrapper(journalMap);
	}

}