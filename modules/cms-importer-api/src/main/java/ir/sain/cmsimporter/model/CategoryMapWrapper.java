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
 * This class is a wrapper for {@link CategoryMap}.
 * </p>
 *
 * @author Nader Jafari
 * @see CategoryMap
 * @generated
 */
public class CategoryMapWrapper
	extends BaseModelWrapper<CategoryMap>
	implements CategoryMap, ModelWrapper<CategoryMap> {

	public CategoryMapWrapper(CategoryMap categoryMap) {
		super(categoryMap);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("categoryMapId", getCategoryMapId());
		attributes.put("srcGroupId", getSrcGroupId());
		attributes.put("desGroupId", getDesGroupId());
		attributes.put("srcTpID", getSrcTpID());
		attributes.put("desCategoryId", getDesCategoryId());
		attributes.put("title", getTitle());
		attributes.put("vocabulary", getVocabulary());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long categoryMapId = (Long)attributes.get("categoryMapId");

		if (categoryMapId != null) {
			setCategoryMapId(categoryMapId);
		}

		String srcGroupId = (String)attributes.get("srcGroupId");

		if (srcGroupId != null) {
			setSrcGroupId(srcGroupId);
		}

		Long desGroupId = (Long)attributes.get("desGroupId");

		if (desGroupId != null) {
			setDesGroupId(desGroupId);
		}

		Long srcTpID = (Long)attributes.get("srcTpID");

		if (srcTpID != null) {
			setSrcTpID(srcTpID);
		}

		Long desCategoryId = (Long)attributes.get("desCategoryId");

		if (desCategoryId != null) {
			setDesCategoryId(desCategoryId);
		}

		String title = (String)attributes.get("title");

		if (title != null) {
			setTitle(title);
		}

		String vocabulary = (String)attributes.get("vocabulary");

		if (vocabulary != null) {
			setVocabulary(vocabulary);
		}

		Integer status = (Integer)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	/**
	 * Returns the category map ID of this category map.
	 *
	 * @return the category map ID of this category map
	 */
	@Override
	public long getCategoryMapId() {
		return model.getCategoryMapId();
	}

	/**
	 * Returns the des category ID of this category map.
	 *
	 * @return the des category ID of this category map
	 */
	@Override
	public long getDesCategoryId() {
		return model.getDesCategoryId();
	}

	/**
	 * Returns the des group ID of this category map.
	 *
	 * @return the des group ID of this category map
	 */
	@Override
	public long getDesGroupId() {
		return model.getDesGroupId();
	}

	/**
	 * Returns the primary key of this category map.
	 *
	 * @return the primary key of this category map
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the src group ID of this category map.
	 *
	 * @return the src group ID of this category map
	 */
	@Override
	public String getSrcGroupId() {
		return model.getSrcGroupId();
	}

	/**
	 * Returns the src tp ID of this category map.
	 *
	 * @return the src tp ID of this category map
	 */
	@Override
	public long getSrcTpID() {
		return model.getSrcTpID();
	}

	/**
	 * Returns the status of this category map.
	 *
	 * @return the status of this category map
	 */
	@Override
	public int getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the title of this category map.
	 *
	 * @return the title of this category map
	 */
	@Override
	public String getTitle() {
		return model.getTitle();
	}

	/**
	 * Returns the vocabulary of this category map.
	 *
	 * @return the vocabulary of this category map
	 */
	@Override
	public String getVocabulary() {
		return model.getVocabulary();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the category map ID of this category map.
	 *
	 * @param categoryMapId the category map ID of this category map
	 */
	@Override
	public void setCategoryMapId(long categoryMapId) {
		model.setCategoryMapId(categoryMapId);
	}

	/**
	 * Sets the des category ID of this category map.
	 *
	 * @param desCategoryId the des category ID of this category map
	 */
	@Override
	public void setDesCategoryId(long desCategoryId) {
		model.setDesCategoryId(desCategoryId);
	}

	/**
	 * Sets the des group ID of this category map.
	 *
	 * @param desGroupId the des group ID of this category map
	 */
	@Override
	public void setDesGroupId(long desGroupId) {
		model.setDesGroupId(desGroupId);
	}

	/**
	 * Sets the primary key of this category map.
	 *
	 * @param primaryKey the primary key of this category map
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the src group ID of this category map.
	 *
	 * @param srcGroupId the src group ID of this category map
	 */
	@Override
	public void setSrcGroupId(String srcGroupId) {
		model.setSrcGroupId(srcGroupId);
	}

	/**
	 * Sets the src tp ID of this category map.
	 *
	 * @param srcTpID the src tp ID of this category map
	 */
	@Override
	public void setSrcTpID(long srcTpID) {
		model.setSrcTpID(srcTpID);
	}

	/**
	 * Sets the status of this category map.
	 *
	 * @param status the status of this category map
	 */
	@Override
	public void setStatus(int status) {
		model.setStatus(status);
	}

	/**
	 * Sets the title of this category map.
	 *
	 * @param title the title of this category map
	 */
	@Override
	public void setTitle(String title) {
		model.setTitle(title);
	}

	/**
	 * Sets the vocabulary of this category map.
	 *
	 * @param vocabulary the vocabulary of this category map
	 */
	@Override
	public void setVocabulary(String vocabulary) {
		model.setVocabulary(vocabulary);
	}

	@Override
	protected CategoryMapWrapper wrap(CategoryMap categoryMap) {
		return new CategoryMapWrapper(categoryMap);
	}

}