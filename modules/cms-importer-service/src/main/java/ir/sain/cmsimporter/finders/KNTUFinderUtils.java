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

package ir.sain.cmsimporter.finders;

import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.FinderUtils;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.util.database.SQLServerConnector;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(immediate = true, service = KNTUFinderUtils.class)
public class KNTUFinderUtils implements FinderUtils {

	public KNTUFinder getFinder() {
		String currentDatabase = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CURRENT_DATABASE_SETTING,
			ConvertSettingConstants.CURRENT_DATABASE, "persian");

		DatabaseConnector sqlServerConnector;

		if (Validator.isNull(currentDatabase)) {
			sqlServerConnector = new SQLServerConnector(
				"sa", "Pass!@#$", "192.168.233.20", "WSS_Content_NewPortal");
		}
		else {
			String userName;
			String password;
			String address;
			String name;

			if (currentDatabase.equals("persian")) {
				userName = _convertSettingLocalService.getSetting(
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
				userName = _convertSettingLocalService.getSetting(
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

			sqlServerConnector = new SQLServerConnector(
				userName, password, address, name);
		}

		return new KNTUFinder(sqlServerConnector, _customSQL);
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private CustomSQL _customSQL;

}