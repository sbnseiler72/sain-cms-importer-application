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

/**
 * @author Nader Jafari
 */
public class SQLServerConnector extends DatabaseConnectorImpl {

	/**
	 * @param userId
	 * @param password
	 * @param serverAddress
	 * @param databaseName
	 */
	public SQLServerConnector(
		String userId, String password, String serverAddress,
		String databaseName) {

		super(userId, password, serverAddress, databaseName, _CLASS_FOR_NAME);
	}

	@Override
	public void destroyDataSource() {
	}

	@Override
	public String getJdbcURL() {
		return "jdbc:sqlserver://" + getServerAddress() + ";databaseName=" +
			getDatabaseName() + ";user=" + getUserId() + ";password=" +
				getPassword();
	}

	private static final String _CLASS_FOR_NAME =
		"com.microsoft.sqlserver.jdbc.SQLServerDriver";

}