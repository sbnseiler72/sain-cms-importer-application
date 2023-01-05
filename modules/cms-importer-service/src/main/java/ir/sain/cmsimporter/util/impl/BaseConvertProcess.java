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

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringBundler;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.model.OrganizationMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.time.StopWatch;

/**
 * @author Nader Jafari
 */
public abstract class BaseConvertProcess implements ConvertProcess {

	@Override
	public void convert(
		OrganizationMap organizationMap,
		HttpServletRequest httpServletRequest) {

		try {
			StopWatch stopWatch = new StopWatch();

			stopWatch.start();

			if (_log.isInfoEnabled()) {
				Class<?> clazz = getClass();

				_log.info("Starting conversion for " + clazz.getName());
			}

			doConvert(organizationMap, httpServletRequest);

			if (_log.isInfoEnabled()) {
				Class<?> clazz = getClass();

				_log.info(
					StringBundler.concat(
						"Finished conversion for ", clazz.getName(), " in ",
						String.valueOf(stopWatch.getTime()), " ms"));
			}
		}
		catch (Exception exception) {
			_log.error(exception);
		}
		finally {
			if (_log.isInfoEnabled()) {
				Class<?> clazz = getClass();

				_log.info(
					StringBundler.concat(
						"Closed conversion for ", clazz.getName()));
			}
		}
	}

	protected abstract void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception;

	private static final Log _log = LogFactoryUtil.getLog(
		BaseConvertProcess.class);

}