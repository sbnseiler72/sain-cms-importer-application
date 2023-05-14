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

package ir.sain.cmsimporter.liferay6.layout.template;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.IOException;

/**
 * @author Nader Jafari
 */
public class BaseLayoutTemplateGridMap {

	protected String getPageDefinition(String key) throws IOException {
		Class<?> clazz = getClass();

		return StringUtil.read(
			clazz.getClassLoader(),
			_PATH + StringPool.SLASH +
				StringUtil.replace(key, StringPool.UNDERLINE, StringPool.DASH) +
					"-definition.json");
	}

	private static final String _PATH =
		"ir/sain/cmsimporter/internal/liferay6/dependencies/layout/template";

}