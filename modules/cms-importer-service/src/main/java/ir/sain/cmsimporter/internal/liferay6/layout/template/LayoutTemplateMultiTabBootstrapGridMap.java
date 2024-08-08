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
	property = "liferay6.template.key=" + LayoutTemplateMultiTabBootstrapGridMap.KEY,
	service = LayoutTemplateGridMap.class
)
public class LayoutTemplateMultiTabBootstrapGridMap
	extends BaseLayoutTemplateGridMap implements LayoutTemplateGridMap {

	public static final String[] COLUMN_IDS = {
		"column-1", "column-2", "column-3", "column-4", "column-5", "column-6",
		"column-7", "column-8", "column-9", "column-10"
	};

	public static final String KEY = "multi_tab_bootstrap_pills";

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
		throw new UnsupportedOperationException();
	}

}