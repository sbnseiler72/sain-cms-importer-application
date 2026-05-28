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

package ir.sain.cmsimporter.internal.oy.configuration;

import aQute.bnd.annotation.metatype.Meta;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

/**
 * @author Nader Jafari
 */
@ExtendedObjectClassDefinition(
	category = "cms-importer",
	scope = ExtendedObjectClassDefinition.Scope.COMPANY
)
@Meta.OCD(
	id = "ir.sain.cmsimporter.internal.oy.configuration.OYGalleryConvertConfiguration",
	localization = "content/Language",
	name = "oy-gallery-convert-configuration-name"
)
public interface OYGalleryConvertConfiguration {

	@Meta.AD(
		deflt = "",
		description = "excluded-src-group-ids-description",
		name = "excluded-src-group-ids",
		required = false
	)
	public String[] excludedSrcGroupIds();

	@Meta.AD(name = "structure-id", required = false)
	public long structureId();

	@Meta.AD(name = "template-id", required = false)
	public long templateId();

}
