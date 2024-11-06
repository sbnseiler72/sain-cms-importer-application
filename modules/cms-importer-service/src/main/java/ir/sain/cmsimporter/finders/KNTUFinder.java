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
 *//**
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
import com.liferay.portal.kernel.util.StringUtil;

import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.Finder;
import ir.sain.cmsimporter.util.database.FinderImpl;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;

/**
 * @author Nader Jafari
 */
public class KNTUFinder extends FinderImpl implements Finder {

	public static String FIND_ALL_SUB_SITES =
		KNTUFinder.class.getName() + ".findAllSubSite";

	public static String FIND_NEWS_BY_SUB_ID =
		KNTUFinder.class.getName() + ".findNewsBySubId";

    public static String FIND_DORSA_NEWS_BY_SUB_ID =
		KNTUFinder.class.getName() + ".findDorsaNewsBySubId";

	public KNTUFinder(
		DatabaseConnector databaseConnector, CustomSQL customSQL) {

		super(databaseConnector);

		_customSQL = customSQL;
	}

	public List<HashMap> findAllSubSites()
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_ALL_SUB_SITES);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	public List<HashMap> findNewsBySubId(String subId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_NEWS_BY_SUB_ID);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subId);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}


	public List<HashMap> findDorsaNewsBySubId(String subId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_DORSA_NEWS_BY_SUB_ID);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subId);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	private CustomSQL _customSQL;

}
