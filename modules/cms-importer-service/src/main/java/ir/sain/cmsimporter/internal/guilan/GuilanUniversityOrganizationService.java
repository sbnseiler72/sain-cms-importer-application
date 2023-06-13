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

package ir.sain.cmsimporter.internal.guilan;

import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationService;

import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
	immediate = true,
	property = "cms.importer.source.organization.key=" + GuilanUniversityOrganizationService.KEY,
	service = SourceOrganizationService.class
)
public class GuilanUniversityOrganizationService
	extends Liferay6BaseOrganizationService {

	public static final String JOURNAL_KEY = "guilan-university-journal";

	public static final String KEY = "guilan-university";

	@Override
	public String getKey() {
		return KEY;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		super.activate(properties);
	}

}