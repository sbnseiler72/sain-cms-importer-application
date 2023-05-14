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

package ir.sain.cmsimporter.convert;

import ir.sain.cmsimporter.model.OrganizationMap;

import javax.servlet.http.HttpServletRequest;

import org.osgi.annotation.versioning.ProviderType;

/**
 * @author Iván Zaera
 */
@ProviderType
public interface ConvertProcess {

	public static final String CMD_REVERT = "revert";

	public static final String CMD_RUN = "run";

	public void convert(
		OrganizationMap organizationMap, HttpServletRequest httpServletRequest);

	public String getConfigurationMVCRenderCommand();

	//	public String getConfigurationErrorMessage();
	//
	//	public String getDescription();
	//
	//	public String getParameterDescription();
	//
	//	public String[] getParameterNames();
	//
	//	public String getPath();

	public String getKey();

	public boolean isEnabled();

	public void revert(
		OrganizationMap organizationMap, HttpServletRequest httpServletRequest);

	//	public void setParameterValues(String[] values);
	//
	//	public void validate() throws ConvertException;

}