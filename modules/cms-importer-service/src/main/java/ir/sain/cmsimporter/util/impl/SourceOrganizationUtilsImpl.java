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

import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(immediate = true, service = SourceOrganizationUtils.class)
public class SourceOrganizationUtilsImpl implements SourceOrganizationUtils {

	@Override
	public SourceOrganizationService getSourceOrganizationService(String key) {
		return _sourceOrganizationServiceRegistry.getSourceOrganizationService(
			key);
	}

	@Reference
	private SourceOrganizationServiceRegistry
		_sourceOrganizationServiceRegistry;

}