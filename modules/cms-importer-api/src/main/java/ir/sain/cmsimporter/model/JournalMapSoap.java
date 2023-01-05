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
 * This class is used by SOAP remote services, specifically {@link ir.sain.cmsimporter.service.http.JournalMapServiceSoap}.
 *
 * @author Nader Jafari
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class JournalMapSoap implements Serializable {

	public static JournalMapSoap toSoapModel(JournalMap model) {
		JournalMapSoap soapModel = new JournalMapSoap();

		soapModel.setUuid(model.getUuid());
		soapModel.setJournalMapId(model.getJournalMapId());
		soapModel.setSrcGroupId(model.getSrcGroupId());
		soapModel.setSrcJournalId(model.getSrcJournalId());
		soapModel.setDesJournalId(model.getDesJournalId());
		soapModel.setType(model.getType());
		soapModel.setStatus(model.getStatus());

		return soapModel;
	}

	public static JournalMapSoap[] toSoapModels(JournalMap[] models) {
		JournalMapSoap[] soapModels = new JournalMapSoap[models.length];

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModel(models[i]);
		}

		return soapModels;
	}

	public static JournalMapSoap[][] toSoapModels(JournalMap[][] models) {
		JournalMapSoap[][] soapModels = null;

		if (models.length > 0) {
			soapModels = new JournalMapSoap[models.length][models[0].length];
		}
		else {
			soapModels = new JournalMapSoap[0][0];
		}

		for (int i = 0; i < models.length; i++) {
			soapModels[i] = toSoapModels(models[i]);
		}

		return soapModels;
	}

	public static JournalMapSoap[] toSoapModels(List<JournalMap> models) {
		List<JournalMapSoap> soapModels = new ArrayList<JournalMapSoap>(
			models.size());

		for (JournalMap model : models) {
			soapModels.add(toSoapModel(model));
		}

		return soapModels.toArray(new JournalMapSoap[soapModels.size()]);
	}

	public JournalMapSoap() {
	}

	public long getPrimaryKey() {
		return _journalMapId;
	}

	public void setPrimaryKey(long pk) {
		setJournalMapId(pk);
	}

	public String getUuid() {
		return _uuid;
	}

	public void setUuid(String uuid) {
		_uuid = uuid;
	}

	public long getJournalMapId() {
		return _journalMapId;
	}

	public void setJournalMapId(long journalMapId) {
		_journalMapId = journalMapId;
	}

	public String getSrcGroupId() {
		return _srcGroupId;
	}

	public void setSrcGroupId(String srcGroupId) {
		_srcGroupId = srcGroupId;
	}

	public String getSrcJournalId() {
		return _srcJournalId;
	}

	public void setSrcJournalId(String srcJournalId) {
		_srcJournalId = srcJournalId;
	}

	public long getDesJournalId() {
		return _desJournalId;
	}

	public void setDesJournalId(long desJournalId) {
		_desJournalId = desJournalId;
	}

	public String getType() {
		return _type;
	}

	public void setType(String type) {
		_type = type;
	}

	public int getStatus() {
		return _status;
	}

	public void setStatus(int status) {
		_status = status;
	}

	private String _uuid;
	private long _journalMapId;
	private String _srcGroupId;
	private String _srcJournalId;
	private long _desJournalId;
	private String _type;
	private int _status;

}