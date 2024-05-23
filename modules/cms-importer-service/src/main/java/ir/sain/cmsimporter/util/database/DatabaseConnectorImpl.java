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

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import ir.sain.cmsimporter.database.DatabaseConnector;

import java.math.BigDecimal;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author Nader Jafari
 */
public abstract class DatabaseConnectorImpl implements DatabaseConnector {

	/**
	 * @param userId
	 * @param password
	 * @param serverAddress
	 * @param databaseName
	 * @param classForName
	 */
	public DatabaseConnectorImpl(
		String userId, String password, String serverAddress,
		String databaseName, String classForName) {

		_userId = userId;
		_password = password;
		_serverAddress = serverAddress;
		_databaseName = databaseName;
		_classForName = classForName;
	}

	public abstract void destroyDataSource();

	@Override
	public List<HashMap<String, Object>> executeQuery(String sql)
		throws Exception {

		long startTime = System.currentTimeMillis();

		try (Connection connection = getConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(
				_normalizeQuery(sql, connection))) {

			ResultSetMetaData md = resultSet.getMetaData();

			int columns = md.getColumnCount();

			ArrayList<HashMap<String, Object>> list = new ArrayList(50);

			while (resultSet.next()) {
				HashMap<String, Object> row = new HashMap(columns);

				for (int i = 1; i <= columns; ++i) {
					if (resultSet.getObject(i) != null) {
						if (resultSet.getObject(i) instanceof BigDecimal) {
							ResultSetMetaData resultSetMetaData = md;

							Object resultSetObject = resultSet.getObject(i);

							String columnName = resultSetMetaData.getColumnName(
								i);

							BigDecimal bigDecimal = (BigDecimal)resultSetObject;

							row.put(
								columnName.toLowerCase(),
								bigDecimal.longValue());
						}
						else {
							Object resultSetObject = resultSet.getObject(i);

							Class<?> resultSetObjectClass =
								resultSetObject.getClass();

							String resultSetObjectClassName =
								resultSetObjectClass.getName();

							if (resultSetObjectClassName.equals(
									"oracle.sql.CLOB")) {

								String columnName = md.getColumnName(i);

								row.put(
									columnName.toLowerCase(),
									resultSet.getString(i));
							}
							else {
								String columnName = md.getColumnName(i);

								row.put(
									columnName.toLowerCase(),
									resultSet.getObject(i));
							}
						}
					}
					else {
						String columnName = md.getColumnName(i);

						row.put(
							columnName.toLowerCase(), resultSet.getObject(i));
					}
				}

				list.add(row);
			}

			long endTime = System.currentTimeMillis();

			connection.close();
			statement.close();
			resultSet.close();

			destroyDataSource();

			if (_log.isDebugEnabled()) {
				_log.debug("The query is: " + sql);
				_log.debug(
					"Query executed in " + (endTime - startTime) +
						" ms and connection closed successfully.");
			}

			return list;
		}
	}

	public String getClassForName() {
		return _classForName;
	}

	@Override
	public Connection getConnection() throws Exception {
		Class.forName(_classForName);

		Connection connection = DriverManager.getConnection(getJdbcURL());

		if (_log.isDebugEnabled()) {
			DatabaseMetaData metaObj = connection.getMetaData();

			_log.debug(
				"Driver Name?= " + metaObj.getDriverName() +
					", Driver Version?= " + metaObj.getDriverVersion() +
						", Product Name?= " + metaObj.getDatabaseProductName() +
							", Product Version?= " +
								metaObj.getDatabaseProductVersion());
		}

		return connection;
	}

	public String getDatabaseName() {
		return _databaseName;
	}

	public String getPassword() {
		return _password;
	}

	public String getServerAddress() {
		return _serverAddress;
	}

	public String getUserId() {
		return _userId;
	}

	private String _normalizeQuery(String sql, Connection connection) {
		DatabaseMetaData metaData = null;

		try {
			metaData = connection.getMetaData();

			String driverName = metaData.getDriverName();

			if (driverName.contains("Oracle")) {
				sql = sql.replace("[$TRUE$]", "1");
				sql = sql.replace("[$FALSE$]", "0");
				sql = sql.replace("true", "1");
				sql = sql.replace("false", "0");
			}
		}
		catch (SQLException sqlException) {
			throw new RuntimeException(sqlException);
		}

		return sql;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		DatabaseConnectorImpl.class);

	private String _classForName;
	private String _databaseName;
	private String _password;
	private String _serverAddress;
	private String _userId;

}