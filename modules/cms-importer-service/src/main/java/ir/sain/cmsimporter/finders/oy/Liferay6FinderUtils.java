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

import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringUtil;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.util.database.OracleConnector;
import ir.sain.cmsimporter.util.database.PostgresConnector;

import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
	immediate = true, service = Liferay6FinderUtils.class
)
public class Liferay6FinderUtils implements FinderUtils {

	public Liferay6Finder getFinder() {

		//Todo read configuration

		//        local

		String address = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
			ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, null);

		String port = "5432";
		String db_address = address;

		if (address.contains(StringPool.COLON)) {
			String[] s = StringUtil.split(address, StringPool.COLON);

			db_address = s[0];

			port = s[1];
		}

		if (_connector == null) {
			String userName = _convertSettingLocalService.getSetting(
				ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
				ConvertSettingConstants.PERSIAN_DATABASE_USER_NAME, null);
			String password = _convertSettingLocalService.getSetting(
				ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
				ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, null);
			String name = _convertSettingLocalService.getSetting(
				ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
				ConvertSettingConstants.PERSIAN_DATABASE_NAME, null);

			String databaseEngine = _convertSettingLocalService.getSetting(
				ConvertSettingConstants.CURRENT_DATABASE_SETTING,
				ConvertSettingConstants.DATABASE_ENGINE, "");

			if (databaseEngine.equals("postgres")) {
				_connector = new PostgresConnector(
					userName, password, db_address, name, port);
			}
			else if (databaseEngine.equals("oracle")) {
				_connector = new OracleConnector(
					userName, password, db_address, name, port);
			}
			else {
				_log.info("Database engine is not defined");
			}

			_log.warn("Create new connector");
		}
		else {
			_log.debug("Return existing connector ");
		}

		return new Liferay6Finder(
			_connector, _customSQL,
			liferay6Configuration.sourceLiferayVersion());
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
	}

	protected volatile Liferay6Configuration liferay6Configuration;

	private static final Log _log = LogFactoryUtil.getLog(
		Liferay6FinderUtils.class);

	private DatabaseConnector _connector;

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private CustomSQL _customSQL;

}