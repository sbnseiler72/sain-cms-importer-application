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

package ir.sain.cmsimporter.util.impl;

import ir.sain.cmsimporter.source.SourceOrganization;

/**
 * @author Nader Jafari
 */
public class SourceOrganizationImpl implements SourceOrganization {

	public SourceOrganizationImpl(
		String organizationId, String name, String domain, String url,
		String srcLanguageId) {

		_organizationId = organizationId;
		_name = name;
		_domain = domain;
		_url = url;

		_languageId = srcLanguageId;
	}

	@Override
	public String getDestLanguageId() {
		return _destLanguageId;
	}

	@Override
	public String getDomain() {
		return _domain;
	}

	@Override
	public String getGroupId() {
		return _groupId;
	}

	@Override
	public String getLanguageId() {
		return _languageId;
	}

	@Override
	public String getName() {
		return _name;
	}

	@Override
	public String getOrganizationId() {
		return _organizationId;
	}

	@Override
	public String getURL() {
		return _url;
	}

	@Override
	public void setDestLanguageId(String _destLanguageId) {
		this._destLanguageId = _destLanguageId;
	}

	@Override
	public void setDomain(String domain) {
		_domain = domain;
	}

	public void setGroupId(String groupId) {
		_groupId = groupId;
	}

	@Override
	public void setLanguageId(String languageId) {
		_languageId = languageId;
	}

	@Override
	public void setName(String name) {
		_name = name;
	}

	@Override
	public void setOrganizationId(String organizationId) {
		_organizationId = organizationId;
	}

	@Override
	public void setURL(String url) {
		_url = url;
	}

	private String _destLanguageId;
	private String _domain;
	private String _groupId;
	private String _languageId;
	private String _name;
	private String _organizationId;
	private String _url;

}