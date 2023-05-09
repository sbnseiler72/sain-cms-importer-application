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

package ir.sain.cmsimporter.kub.component;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import org.osgi.service.component.annotations.Component;

import javax.servlet.http.HttpServletRequest;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + KubUniversityOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + KubUniversityBaseJournalConvert.KEY
	},
	service = ConvertProcess.class
)
public class KubUniversityBaseJournalConvert
	extends Liferay6BaseJournalConvert {

	public static final String KEY = "kub-university-journal";

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		System.out.println("KubUniversityBaseJournalConvert.doConvert");
		super.doConvert(organizationMap, httpServletRequest);
	}

	@Override
	protected String getJournalKey() {
		return KubUniversityOrganizationService.JOURNAL_KEY;
	}

}
