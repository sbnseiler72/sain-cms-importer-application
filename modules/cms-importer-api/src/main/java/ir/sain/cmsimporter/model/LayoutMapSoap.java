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
 * This class is used by SOAP remote services, specifically {@link ir.sain.cmsimporter.service.http.LayoutMapServiceSoap}.
 *
 * @author Nader Jafari
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class LayoutMapSoap implements Serializable {

	public static LayoutMapSoap toSoapModel(LayoutMap model) {
		LayoutMapSoap soapModel = new LayoutMapSoap();

		soapModel.setLayoutMapId(model.getLayoutMapId());
		soapModel.setSrcGroupId(model.getSrcGroupId());
		soapModel.setSrcLayoutId(model.getSrcLayoutId());
		soapModel.setDesGroupId(model.getDesGroupId());
		soapModel.setDesLayoutId(model.getDesLayoutId());
		soapModel.setStatus(model.getStatus());

		return soapModel;
	}

	public static LayoutMapSoap[] toSoapModels(LayoutMap[] models) {
		LayoutMapSoap[] soapModels = new LayoutMapSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static LayoutMapSoap[][] toSoapModels(LayoutMap[][] models) {
		LayoutMapSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new LayoutMapSoap[models.length][models[0].length];
		}
		else {
			soapModels = new LayoutMapSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static LayoutMapSoap[] toSoapModels(List<LayoutMap> models) {
		List<LayoutMapSoap> soapModels = new ArrayList<LayoutMapSoap>(
			models.size());

		for (LayoutMap model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new LayoutMapSoap[soapModels.size()]);
	}

	public LayoutMapSoap() {
	}

	public long getPrimaryKey() {
		return _layoutMapId;
	}

	public void setPrimaryKey(long pk) {
		setLayoutMapId(pk);
	}

	public long getLayoutMapId() {
		return _layoutMapId;
	}

	public void setLayoutMapId(long layoutMapId) {
		_layoutMapId = layoutMapId;
	}

	public String getSrcGroupId() {
		return _srcGroupId;
	}

	public void setSrcGroupId(String srcGroupId) {
		_srcGroupId = srcGroupId;
	}

	public long getSrcLayoutId() {
		return _srcLayoutId;
	}

	public void setSrcLayoutId(long srcLayoutId) {
		_srcLayoutId = srcLayoutId;
	}

	public long getDesGroupId() {
		return _desGroupId;
	}

	public void setDesGroupId(long desGroupId) {
		_desGroupId = desGroupId;
	}

	public long getDesLayoutId() {
		return _desLayoutId;
	}

	public void setDesLayoutId(long desLayoutId) {
		_desLayoutId = desLayoutId;
	}

	public int getStatus() {
		return _status;
	}

	public void setStatus(int status) {
		_status = status;
	}

	private long _layoutMapId;
	private String _srcGroupId;
	private long _srcLayoutId;
	private long _desGroupId;
	private long _desLayoutId;
	private int _status;

}
