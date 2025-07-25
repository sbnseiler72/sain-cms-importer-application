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

package ir.sain.cmsimporter.internal.liferay6.configuration;

import aQute.bnd.annotation.metatype.Meta;

import com.liferay.portal.configuration.metatype.annotations.ExtendedObjectClassDefinition;

/**
 * @author Alessio Antonio Rendina
 */
@ExtendedObjectClassDefinition(
	category = "cms-importer",
	scope = ExtendedObjectClassDefinition.Scope.COMPANY
)
@Meta.OCD(
	id = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
	localization = "content/Language", name = "liferay-6-configuration-name"
)
public interface Liferay6Configuration {

	@Meta.AD(name = "source-company-id", required = false)
	public long sourceCompanyId();

	@Meta.AD(name = "source-portal-domain", required = false)
	public String sourcePortalDomain();

	@Meta.AD(name = "report-source-portal-domain", required = false)
	public String reportSourcePortalDomain();

	@Meta.AD(
		deflt = "localhost:8080", name = "destination-portal-domain",
		required = false
	)
	public String destPortalDomain();

	@Meta.AD(
		deflt = "6.1", name = "source-liferay-version",
		optionLabels = {"Liferay 6.1", "Liferay 6.2"},
		optionValues = {"6.1", "6.2"}, required = false
	)
	public double sourceLiferayVersion();

	@Meta.AD(deflt = "true", name = "enable-portlet-title", required = false)
	public boolean enablePortletTitle();

}