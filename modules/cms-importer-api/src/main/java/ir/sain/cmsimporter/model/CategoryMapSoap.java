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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

/**
 * This class is used by SOAP remote services, specifically {@link ir.sain.cmsimporter.service.http.CategoryMapServiceSoap}.
 *
 * @author Nader Jafari
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class CategoryMapSoap implements Serializable {

	public static CategoryMapSoap toSoapModel(CategoryMap model) {
		CategoryMapSoap soapModel = new CategoryMapSoap();

		soapModel.setCategoryMapId(model.getCategoryMapId());
		soapModel.setSrcGroupId(model.getSrcGroupId());
		soapModel.setSrcCategoryId(model.getSrcCategoryId());
		soapModel.setDesVocabularyId(model.getDesVocabularyId());
		soapModel.setDesGroupId(model.getDesGroupId());
		soapModel.setDesCategoryId(model.getDesCategoryId());
		soapModel.setTitle(model.getTitle());
		soapModel.setStatus(model.getStatus());

		return soapModel;
	}

	public static CategoryMapSoap[] toSoapModels(CategoryMap[] models) {
		CategoryMapSoap[] soapModels = new CategoryMapSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static CategoryMapSoap[][] toSoapModels(CategoryMap[][] models) {
		CategoryMapSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new CategoryMapSoap[models.length][models[0].length];
		}
		else {
			soapModels = new CategoryMapSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static CategoryMapSoap[] toSoapModels(List<CategoryMap> models) {
		List<CategoryMapSoap> soapModels = new ArrayList<CategoryMapSoap>(
			models.size());

		for (CategoryMap model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new CategoryMapSoap[soapModels.size()]);
	}

	public CategoryMapSoap() {
	}

	public long getPrimaryKey() {
		return _categoryMapId;
	}

	public void setPrimaryKey(long pk) {
		setCategoryMapId(pk);
	}

	public long getCategoryMapId() {
		return _categoryMapId;
	}

	public void setCategoryMapId(long categoryMapId) {
		_categoryMapId = categoryMapId;
	}

	public String getSrcGroupId() {
		return _srcGroupId;
	}

	public void setSrcGroupId(String srcGroupId) {
		_srcGroupId = srcGroupId;
	}

	public long getSrcCategoryId() {
		return _srcCategoryId;
	}

	public void setSrcCategoryId(long srcCategoryId) {
		_srcCategoryId = srcCategoryId;
	}

	public long getDesVocabularyId() {
		return _desVocabularyId;
	}

	public void setDesVocabularyId(long desVocabularyId) {
		_desVocabularyId = desVocabularyId;
	}

	public long getDesGroupId() {
		return _desGroupId;
	}

	public void setDesGroupId(long desGroupId) {
		_desGroupId = desGroupId;
	}

	public long getDesCategoryId() {
		return _desCategoryId;
	}

	public void setDesCategoryId(long desCategoryId) {
		_desCategoryId = desCategoryId;
	}

	public String getTitle() {
		return _title;
	}

	public void setTitle(String title) {
		_title = title;
	}

	public int getStatus() {
		return _status;
	}

	public void setStatus(int status) {
		_status = status;
	}

	private long _categoryMapId;
	private String _srcGroupId;
	private long _srcCategoryId;
	private long _desVocabularyId;
	private long _desGroupId;
	private long _desCategoryId;
	private String _title;
	private int _status;

}