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

package ir.sain.cmsimporter.util.database;

import com.liferay.portal.kernel.dao.jdbc.DataSourceFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.sql.Connection;

import java.util.Properties;

import javax.sql.DataSource;

/**
 * @author Nader Jafari
 */
public class OracleConnector extends DatabaseConnectorImpl {

	/**
	 * @param userId
	 * @param password
	 * @param serverAddress
	 * @param databaseName
	 */
	public OracleConnector(
		String userId, String password, String serverAddress,
		String databaseName, String port) {

		super(userId, password, serverAddress, databaseName, null);

		_props = new Properties();

		_props.setProperty("driverClassName", "oracle.jdbc.OracleDriver");

		_props.setProperty(
			"url",
			"jdbc:oracle:thin:@//" + serverAddress + ":" + port + "/" +
				databaseName);

		_props.setProperty("username", userId);
		_props.setProperty("password", password);
		_props.setProperty("oracle.jdbc.defaultLobPrefetchSize", "65536");
	}

	@Override
	public void destroyDataSource() {
		try {
			//DataSourceFactoryUtil.destroyDataSource(_dataSource);
		}
		catch (Exception exception) {
			_log.error(exception);
		}
	}

	@Override
	public Connection getConnection() throws Exception {
		if (_dataSource == null) {
			_dataSource = DataSourceFactoryUtil.initDataSource(_props);
			_log.info("Init New DataSource");
		}
		else {
			_log.info("Use Existing DataSource");
		}

		if ((_connection == null) || _connection.isClosed()) {
			_log.info("Create New Connection");
			_connection = _dataSource.getConnection();
		}
		else {
			_log.info("Return Existing Connection");
		}

		return _connection;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		OracleConnector.class);

	private Connection _connection;
	private DataSource _dataSource;
	private Properties _props;

}
