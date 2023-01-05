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

package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.FileUtil;

import java.io.File;
import java.io.IOException;

/**
 * @author Nader Jafari
 */
public class Liferay6Util {

	public static File getImageFile(
		String rootFolder, String fullImageName, String type) {

		File smallImageFile = null;

		String filePath =
			rootFolder + StringPool.SLASH + 0 + StringPool.SLASH + 0 +
				StringPool.SLASH + fullImageName + "/1.0";

		File file = new File(filePath);

		if ((file != null) && file.exists()) {
			smallImageFile = FileUtil.createTempFile(type);

			try {
				FileUtil.write(smallImageFile, FileUtil.getBytes(file));
			}
			catch (IOException ioException) {
				_log.error(ioException);
			}
		}

		return smallImageFile;
	}

	private static final Log _log = LogFactoryUtil.getLog(Liferay6Util.class);

}