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

package ir.sain.cmsimporter.internal.ut.configuration;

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
	id = "ir.sain.cmsimporter.internal.ut.configuration.UTSimpleLinkJournalArticleConvertConfiguration",
	localization = "content/Language",
	name = "ut-simple-link-journal-article-configuration-name"
)
public interface UTSimpleLinkJournalArticleConvertConfiguration {

	@Meta.AD(name = "structure-id", required = false)
	public long structureId();

	@Meta.AD(name = "template-id", required = false)
	public long templateId();

	@Meta.AD(name = "template-id-37465078", required = false)
	public long templateId37465078();

	@Meta.AD(name = "template-id-37830732", required = false)
	public long templateId37830732();

	@Meta.AD(name = "template-id-37831320", required = false)
	public long templateId37831320();

	@Meta.AD(name = "template-id-38023418", required = false)
	public long templateId38023418();

	@Meta.AD(name = "template-id-38882213", required = false)
	public long templateId38882213();

	@Meta.AD(name = "template-id-45572849", required = false)
	public long templateId45572849();

	@Meta.AD(name = "template-id-58765215", required = false)
	public long templateId58765215();

}