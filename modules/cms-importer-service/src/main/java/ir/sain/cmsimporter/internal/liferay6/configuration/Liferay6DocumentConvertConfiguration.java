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
	id = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration",
	localization = "content/Language",
	name = "liferay-6-document-convert-configuration-name"
)
public interface Liferay6DocumentConvertConfiguration {

	@Meta.AD(name = "source-document-root-path", required = false)
	public String sourceDocumentRootPath();

	@Meta.AD(name = "fake-file-entry-uuid", required = false)
	public String fakeFileEntryUUID();

	@Meta.AD(deflt = "false", name = "db-store", required = false)
	public boolean dbStore();

}