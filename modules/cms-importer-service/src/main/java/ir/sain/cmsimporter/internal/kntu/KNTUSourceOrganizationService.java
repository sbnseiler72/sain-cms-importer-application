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

package ir.sain.cmsimporter.internal.kntu;

import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import ir.sain.cmsimporter.finders.KNTUFinder;
import ir.sain.cmsimporter.finders.KNTUFinderUtils;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.util.impl.SourceOrganizationImpl;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = "cms.importer.source.organization.key=" + KNTUSourceOrganizationService.KEY,
	service = SourceOrganizationService.class
)
public class KNTUSourceOrganizationService
	implements SourceOrganizationService {

	public static final String JOURNAL_KEY = "kntu-journal";

	public static final String KEY = "kntu";

	@Override
	public List<SourceOrganization> getAllSrcOrganizations()
		throws ClassNotFoundException, SQLException {

		KNTUFinder finder = kntuFinderUtils.getFinder();

		List<HashMap<String, Object>> myList = finder.findAllSubsites();

		List<SourceOrganization> sourceOrganizationList = new ArrayList<>(
			myList.size());

		String languageId = LanguageUtil.getLanguageId(LocaleUtil.getDefault());

		for (HashMap<String, Object> hashMap : myList) {
			SourceOrganization sourceOrganization = new SourceOrganizationImpl(
				String.valueOf(hashMap.get("sub")), (String)hashMap.get("name"),
				(String)hashMap.get("domain"), "", languageId);

			sourceOrganization.setGroupId(String.valueOf(hashMap.get("sub")));

			sourceOrganizationList.add(sourceOrganization);
		}

		return sourceOrganizationList;
	}

	@Override
	public String getKey() {
		return KEY;
	}

	@Reference
	protected KNTUFinderUtils kntuFinderUtils;

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private CustomSQL _customSQL;

}