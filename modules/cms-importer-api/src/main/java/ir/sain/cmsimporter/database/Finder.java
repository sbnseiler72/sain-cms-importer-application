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

package ir.sain.cmsimporter.database;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;

/**
 * @author Nader Jafari
 */
public interface Finder {

	public default void closeConnection()
		throws ClassNotFoundException, SQLException {

		throw new UnsupportedOperationException();
	}

	public default List<HashMap<String, Object>> executeQuery(String sql)
		throws ClassNotFoundException, SQLException {

		throw new UnsupportedOperationException();
	}


	public default DatabaseConnector getDatabaseConnector()
			throws ClassNotFoundException, SQLException {

		throw new UnsupportedOperationException();
	}


}
