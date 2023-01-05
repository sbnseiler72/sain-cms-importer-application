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
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.util.impl.SourceOrganizationImpl;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.web.internal.cms.liferay6.configuration.Liferay6Configuration\"",
	immediate = true,
	property = "cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
	service = SourceOrganizationService.class
)
public class Liferay6BaseOrganizationService
	implements SourceOrganizationService {

	public static final String JOURNAL_KEY = "liferay-6-journal";

	public static final String KEY = "liferay-6";

	@Override
	public List<SourceOrganization> getAllSrcOrganizations()
		throws ClassNotFoundException, SQLException {

		List<SourceOrganization> sourceOrganizationList = new ArrayList<>(1);

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();
		long sourceCompanyId = _liferay6Configuration.sourceCompanyId();

		List<HashMap<String, Object>> srcOrganizations =
			liferay6Finder.findOrganizations(
				sourceCompanyId, QueryUtil.ALL_POS);

		String languageId = LanguageUtil.getLanguageId(LocaleUtil.getDefault());

		for (HashMap<String, Object> hashMap : srcOrganizations) {
			String srcFriendlyURL = StringPool.BLANK;
			long srcGroupId = 0;

			long srcOrganizationId = (long)hashMap.get("organizationid");
			String name = (String)hashMap.get("name");

			List<HashMap<String, Object>> srcGroups = liferay6Finder.findGroup(
				sourceCompanyId, srcOrganizationId);

			if (srcGroups != null) {
				HashMap<String, Object> srcGroup = srcGroups.get(0);

				srcFriendlyURL = (String)srcGroup.get("friendlyurl");
				srcGroupId = (long)srcGroup.get("groupid");
			}

			SourceOrganization sourceOrganization = new SourceOrganizationImpl(
				String.valueOf(srcOrganizationId), name, StringPool.BLANK,
				srcFriendlyURL, languageId);

			sourceOrganization.setGroupId(String.valueOf(srcGroupId));

			sourceOrganizationList.add(sourceOrganization);
		}

		return sourceOrganizationList;
	}

	@Override
	public String getKey() {
		return KEY;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		_liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
	}

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private volatile Liferay6Configuration _liferay6Configuration;

}