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

package ir.sain.cmsimporter.internal.sbu;

import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.util.database.SQLServerConnector;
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
	property = "cms.importer.source.organization.key=" + SBUSourceOrganizationService.KEY,
	service = SourceOrganizationService.class
)
public class SBUSourceOrganizationService implements SourceOrganizationService {

	public static final String KEY = "sbu";

	@Override
	public List<SourceOrganization> getAllSrcOrganizations()
		throws ClassNotFoundException, SQLException {

		SBUFinder sbuFinder = new SBUFinder(getConnection(), _customSQL);

		List<HashMap> myList = sbuFinder.findAllWebs();

		List<SourceOrganization> sourceOrganizationList = new ArrayList<>(
			myList.size());
		String languageId = LanguageUtil.getLanguageId(LocaleUtil.getDefault());

		for (HashMap hashMap : myList) {
			SourceOrganization sourceOrganization = new SourceOrganizationImpl(
				(String)hashMap.get("Id"), (String)hashMap.get("Title"), "",
				(String)hashMap.get("FullUrl"), languageId);

			sourceOrganizationList.add(sourceOrganization);
		}

		return sourceOrganizationList;
	}

	@Override
	public String getKey() {
		return KEY;
	}

	private DatabaseConnector getConnection() {
		String currentDatabase = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CURRENT_DATABASE_SETTING,
			ConvertSettingConstants.CURRENT_DATABASE, "persian");
		DatabaseConnector sqlServerConnector;

		if (Validator.isNull(currentDatabase)) {
			sqlServerConnector = new SQLServerConnector(
				"sa", "Pass!@#$", "192.168.233.20", "WSS_Content_NewPortal");
		}
		else {
			String username;
			String password;
			String address;
			String name;

			if (currentDatabase.equals("persian")) {
				username = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
					ConvertSettingConstants.PERSIAN_DATABASE_USER_NAME, null);
				password = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
					ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, null);
				address = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
					ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, null);
				name = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
					ConvertSettingConstants.PERSIAN_DATABASE_NAME, null);
			}
			else {
				username = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.ENGLISH_DATABASE_SETTING,
					ConvertSettingConstants.ENGLISH_DATABASE_USER_NAME, null);
				password = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.ENGLISH_DATABASE_SETTING,
					ConvertSettingConstants.ENGLISH_DATABASE_PASSWORD, null);
				address = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.ENGLISH_DATABASE_SETTING,
					ConvertSettingConstants.ENGLISH_DATABASE_ADDRESS, null);
				name = _convertSettingLocalService.getSetting(
					ConvertSettingConstants.ENGLISH_DATABASE_SETTING,
					ConvertSettingConstants.ENGLISH_DATABASE_NAME, null);
			}

			//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "102030", "192.168.10.150", "WSS_Content_PR");
			//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "102030", "192.168.10.150", "WSS_Content_enSite");
			//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "102030", "localhost:1433", "WSS_Content_PR");
			//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "Pass!@#$", "192.168.233.20", "WSS_Content_NewPortal");

			sqlServerConnector = new SQLServerConnector(
				username, password, address, name);
		}

		return sqlServerConnector;
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private CustomSQL _customSQL;

}