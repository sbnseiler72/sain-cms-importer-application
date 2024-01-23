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

package ir.sain.cmsimporter.internal.liferay6.layout.template;

import ir.sain.cmsimporter.liferay6.layout.template.BaseLayoutTemplateGridMap;
import ir.sain.cmsimporter.liferay6.layout.template.LayoutTemplateGridMap;

import java.io.IOException;

import org.osgi.service.component.annotations.Component;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = "liferay6.template.key=" + LayoutTemplateBojnordUniversityFacultyGridMap.KEY,
	service = LayoutTemplateGridMap.class
)
public class LayoutTemplateBojnordUniversityFacultyGridMap
	extends BaseLayoutTemplateGridMap implements LayoutTemplateGridMap {

	public static final String[] COLUMN_IDS = {
		"column-1", "column-2", "column-3", "column-4"
	};

	public static final String KEY = "bojnord_university_faculty";

	@Override
	public String[] getColumnIds() {
		return COLUMN_IDS;
	}

	@Override
	public String getKEY() {
		return KEY;
	}

	@Override
	public String getPageDefinition() throws IOException {
		return getPageDefinition(KEY);
	}

}