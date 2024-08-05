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

package ir.sain.cmsimporter.internal.liferay6.configuration;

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
	id = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration",
	localization = "content/Language",
	name = "liferay-6-journal-article-configuration-name"
)
public interface Liferay6JournalArticleConfiguration {

	@Meta.AD(deflt = "-1", name = "max-items", required = false)
	public int maxItems();

	@Meta.AD(
		deflt = "3456@4343", description = "structure-ids-6-to-7",
		name = "structure-ids-6-to-7", required = false
	)
	public String[] structureIds6To7();

}