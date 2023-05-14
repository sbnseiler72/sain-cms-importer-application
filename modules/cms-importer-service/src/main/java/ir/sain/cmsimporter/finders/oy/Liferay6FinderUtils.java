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

package ir.sain.cmsimporter.finders.oy;

import com.liferay.portal.dao.orm.custom.sql.CustomSQL;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.FinderUtils;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.util.database.PostgresConnector;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(immediate = true, service = Liferay6FinderUtils.class)
public class Liferay6FinderUtils implements FinderUtils {

	public Liferay6Finder getFinder() {

		//Todo read configuration

		//        local

		String userName = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
			ConvertSettingConstants.PERSIAN_DATABASE_USER_NAME, null);
		String password = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
			ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, null);
		String address = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
			ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, null);
		String name = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
			ConvertSettingConstants.PERSIAN_DATABASE_NAME, null);

		DatabaseConnector postgresConnector = new PostgresConnector(
			userName, password, address, name, "5432");

		//		DatabaseConnector postgresConnector = new OracleConnector(
		//			"wportal", "wportal", "192.168.8.141", "devdb", "1521");

		return new Liferay6Finder(postgresConnector, _customSQL);
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private CustomSQL _customSQL;

}