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

import ir.sain.cmsimporter.source.SourceJournalArticle;

import java.util.Date;
import java.util.Map;

/**
 * @author Nader Jafari
 */
public class SourceJournalArticleImpl implements SourceJournalArticle {

	public SourceJournalArticleImpl(
		Map<String, String> title, String articleId,
		String externalReferenceCode, String content, String languageId,
		String smallImageURL, long smallImageId, Date modifiedDate,
		Map<String, String> description, long[] categoryIds, String[] tagNames,
		String templateId, String structureId) {

		_title = title;
		_articleId = articleId;
		_externalReferenceCode = externalReferenceCode;
		_content = content;
		_languageId = languageId;
		_smallImageURL = smallImageURL;
		_smallImageId = smallImageId;
		_modifiedDate = modifiedDate;
		_description = description;
		_categoryIds = categoryIds;
		_tagNames = tagNames;
		_templateId = templateId;
		_structureId = structureId;
	}

	@Override
	public String getArticleId() {
		return _articleId;
	}

	@Override
	public long[] getCategoryIds() {
		return _categoryIds;
	}

	@Override
	public String getContent() {
		return _content;
	}

	@Override
	public Map<String, String> getDescriptionMap() {
		return _description;
	}

	@Override
	public String getExternalReferenceCode() {
		return _externalReferenceCode;
	}

	@Override
	public String getLanguageId() {
		return _languageId;
	}

	@Override
	public Date getModifiedDate() {
		return _modifiedDate;
	}

	@Override
	public long getSmallImageId() {
		return _smallImageId;
	}

	@Override
	public String getSmallImageURL() {
		return _smallImageURL;
	}

	public String getStructureId() {
		return _structureId;
	}

	@Override
	public String[] getTagNames() {
		return _tagNames;
	}

	public String getTemplateId() {
		return _templateId;
	}

	@Override
	public Map<String, String> getTitleMap() {
		return _title;
	}

	public void setStructureId(String structureId) {
		_structureId = structureId;
	}

	public void setTemplateId(String templateId) {
		_templateId = templateId;
	}

	private String _articleId;
	private long[] _categoryIds;
	private String _content;
	private Map<String, String> _description;
	private String _externalReferenceCode;
	private String _languageId;
	private Date _modifiedDate;
	private long _smallImageId;
	private String _smallImageURL;
	private String _structureId;
	private String[] _tagNames;
	private String _templateId;
	private Map<String, String> _title;

}