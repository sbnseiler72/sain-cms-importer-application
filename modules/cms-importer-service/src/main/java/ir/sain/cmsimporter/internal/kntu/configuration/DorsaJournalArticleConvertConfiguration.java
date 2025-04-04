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

package ir.sain.cmsimporter.internal.kntu.configuration;

import aQute.bnd.annotation.metatype.Meta;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

/**
 * @author Alessio Antonio Rendina
 */
@ExtendedObjectClassDefinition(
	category = "cms-importer",
	scope = ExtendedObjectClassDefinition.Scope.COMPANY
)
@Meta.OCD(
	id = "ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration",
	localization = "content/Language",
	name = "dorsa-journal-article-configuration-name"
)
public interface DorsaJournalArticleConvertConfiguration {

	@Meta.AD(deflt = "0", name = "news-structure-id", required = false)
	public long newsStructureId();

	@Meta.AD(deflt = "0", name = "news-template-id", required = false)
	public long newsTemplateId();

	@Meta.AD(
		deflt = "false", name = "enable-dorsa-news-convert", required = false
	)
	public boolean enableDorsaNewsConvert();

	@Meta.AD(deflt = "0", name = "links-structure-id", required = false)
	public long linksStructureId();

	@Meta.AD(deflt = "0", name = "links-template-id", required = false)
	public long linksTemplateId();

	@Meta.AD(
		deflt = "false", name = "enable-dorsa-links-convert", required = false
	)
	public boolean enableDorsaLinksConvert();

	@Meta.AD(deflt = "0", name = "dorsa-news-structure-id", required = false)
	public long dorsaNewsStructureId();

	@Meta.AD(deflt = "0", name = "dorsa-news-template-id", required = false)
	public long dorsaNewsTemplateId();

	@Meta.AD(deflt = "0", name = "dorsa-html-structure-id", required = false)
	public long dorsaHTMLStructureId();

	@Meta.AD(deflt = "0", name = "dorsa-html-template-id", required = false)
	public long dorsaHTMLTemplateId();

	@Meta.AD(deflt = "", name = "dorsa-data-path", required = false)
	public String dorsaDataPath();

	@Meta.AD(deflt = "", name = "dorsa-user-profile-path", required = false)
	public String dorsaUserProfilePath();

	@Meta.AD(
		deflt = "false", name = "enable-dorsa-gallery-convert", required = false
	)
	public boolean enableDorsaGalleryConvert();

	@Meta.AD(deflt = "false", name = "enable-debug", required = false)
	public boolean enableDebug();

	@Meta.AD(deflt = "fa_IR", name = "lang-1", required = false)
	public String lang1();

	@Meta.AD(deflt = "en_US", name = "lang-2", required = false)
	public String lang2();

	@Meta.AD(deflt = "ar_SA", name = "lang-3", required = false)
	public String lang3();

	@Meta.AD(deflt = "ar_SA", name = "lang-4", required = false)
	public String lang4();

}