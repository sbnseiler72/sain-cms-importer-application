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

	public static final String FIND_ALL_SUBSITES =
		KNTUFinder.class.getName() + ".findAllSubSite";

	public static final String FIND_DORSA_NEWS_BY_S_L =
		KNTUFinder.class.getName() + ".findDorsaNewsByS_L";

	public static final String FIND_E_TOOLS_GROUP_BY_S_L_P =
		KNTUFinder.class.getName() + ".findEToolsGroup_BY_S_L_P";

	public static final String FIND_E_TOOLS_GROUP_ITEM_BY_I =
		KNTUFinder.class.getName() + ".findEToolsGroup_Item_By_I";

	public static final String FIND_E_TOOLS_RELATED_FILES_BY_I =
		KNTUFinder.class.getName() + ".findEToolsRelatedFiles_BY_I";

	public static final String FIND_HTML_CODE_BY_SUBID =
		KNTUFinder.class.getName() + ".findHTMLCodeBySubId";

	public static final String FIND_LINKS_BY_SUBID =
		KNTUFinder.class.getName() + ".findLinksBySubId";


	public static final String FIND_NEW_LINKS_BY_SUBID =
		KNTUFinder.class.getName() + ".findNewLinksBySubId";

	public static final String FIND_NEWS_BY_SUBID =
		KNTUFinder.class.getName() + ".findNewsBySubId";

	public KNTUFinder(
		DatabaseConnector databaseConnector, CustomSQL customSQL) {

		super(databaseConnector);

		_customSQL = customSQL;
	}

	public List<HashMap<String, Object>> findAllSubsites()
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_ALL_SUBSITES);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findDorsaEToolsBy_S_L_P(
			String subid, long langID, long parent)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			KNTUFinder.class, FIND_E_TOOLS_GROUP_BY_S_L_P);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subid);
		sql = StringUtil.replace(sql, "[$LANG$]", String.valueOf(langID));

		if (parent == 0) {
			sql = StringUtil.replace(
				sql, "ETools_Group.parent = [$PARENT$]",
				"ETools_Group.parent IS NULL");
		}
		else {
			sql = StringUtil.replace(sql, "[$PARENT$]", String.valueOf(parent));
		}

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findDorsaNewsBySubid(
			String subid, int langId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_DORSA_NEWS_BY_S_L);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subid);
		sql = StringUtil.replace(sql, "[$LANG_ID$]", String.valueOf(langId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findEToolsGroup_Item_By_I(int itemId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			KNTUFinder.class, FIND_E_TOOLS_GROUP_ITEM_BY_I);

		sql = StringUtil.replace(sql, "[$ITEM_ID$]", String.valueOf(itemId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findEToolsRelatedFiles_BY_I(int itemId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			KNTUFinder.class, FIND_E_TOOLS_RELATED_FILES_BY_I);

		sql = StringUtil.replace(sql, "[$ITEM_ID$]", String.valueOf(itemId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findHTMLCodeBySubid(
			String subid, int langId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_HTML_CODE_BY_SUBID);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subid);
		sql = StringUtil.replace(sql, "[$LANG_ID$]", String.valueOf(langId));

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findLinksBySubid(String subid)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_LINKS_BY_SUBID);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subid);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findNewLinksBySubid(String subid)
			throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_NEW_LINKS_BY_SUBID);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subid);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findNewsBySubid(String subid)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(KNTUFinder.class, FIND_NEWS_BY_SUBID);

		sql = StringUtil.replace(sql, "[$SUB_ID$]", subid);

		System.out.println("sql = " + sql);

		return executeQuery(sql);
	}

	private CustomSQL _customSQL;

}
