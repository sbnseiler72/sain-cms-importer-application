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

import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.Finder;

import java.sql.SQLException;

import java.util.List;

/**
 * @author Nader Jafari
 */
public class FinderImpl implements Finder {

	public FinderImpl(DatabaseConnector databaseConnector) {
		_databaseConnector = databaseConnector;
	}

	@Override
	public void closeConnection() throws ClassNotFoundException, SQLException {
		throw new UnsupportedOperationException();
	}

	@Override
	public List executeQuery(String sql)
		throws ClassNotFoundException, SQLException {

		try {
			return _databaseConnector.executeQuery(sql);
		}
		catch (Exception exception) {
			throw new SQLException(exception);
		}
	}



	@Override
	public  DatabaseConnector getDatabaseConnector()
			throws ClassNotFoundException, SQLException {

		return _databaseConnector;
	}

	protected static final String ORDER_BY_ASC = " ASC";

	protected static final String ORDER_BY_ASC_HAS_NEXT = " ASC, ";

	protected static final String ORDER_BY_CLAUSE = " ORDER BY ";

	protected static final String ORDER_BY_DESC = " DESC";

	protected static final String ORDER_BY_DESC_HAS_NEXT = " DESC, ";

	protected static final String WHERE_AND = " AND ";

	protected static final String WHERE_GREATER_THAN = " >= ? ";

	protected static final String WHERE_GREATER_THAN_HAS_NEXT = " >= ? AND ";

	protected static final String WHERE_LESSER_THAN = " <= ? ";

	protected static final String WHERE_LESSER_THAN_HAS_NEXT = " <= ? AND ";

	protected static final String WHERE_OR = " OR ";

	private DatabaseConnector _databaseConnector;

}
