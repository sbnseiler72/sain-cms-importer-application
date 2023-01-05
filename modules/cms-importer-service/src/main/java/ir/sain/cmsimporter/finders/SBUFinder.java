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

import com.liferay.petra.string.StringPool;
import com.liferay.portal.dao.orm.custom.sql.CustomSQL;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.Finder;
import ir.sain.cmsimporter.util.database.FinderImpl;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;

/**
 * @author Nader Jafari
 */
public class SBUFinder extends FinderImpl implements Finder {

	public static String COUNT_ALL_DOCS_BY_L_P_D_T =
		SBUFinder.class.getName() + ".countAllDocsByL_P_D_T";

	public static String COUNT_ALL_DOCS_BY_L_P_D_T_DIRECTORYNAME =
		SBUFinder.class.getName() + ".countAllDocsByL_P_D_T_DIRECTORYNAME";

	public static String COUNT_USERDATA_BY_LIST_ID =
		SBUFinder.class.getName() + ".countUserDataByListId";

	public static String FIND_ALL_DOCS_BY_L_P_D_T =
		SBUFinder.class.getName() + ".findAllDocsByL_P_D_T";

	public static String FIND_ALL_DOCS_BY_L_P_D_T_DIRECTORYNAME =
		SBUFinder.class.getName() + ".findAllDocsByL_P_D_T_DIRECTORYNAME";

	public static String FIND_ALL_WEBS =
		SBUFinder.class.getName() + ".findAllWebs";

	public static String FIND_BY_C_G = SBUFinder.class.getName() + ".findByDN";

	public static String GET_DOC_BY_ID =
		SBUFinder.class.getName() + ".getDocById";

	public static String GET_LIST_CATEGORIES =
		SBUFinder.class.getName() + ".getListCategories";

	public static String GET_ROOT_WEB_ID =
		SBUFinder.class.getName() + ".getRootWebId";

	public static String GET_USERDATA_BY_LIST_ID =
		SBUFinder.class.getName() + ".getUserDataByListId";

	public static String GET_USERDATA_BY_TP_ID =
		SBUFinder.class.getName() + ".getUserDataByTp_ID";

	public static String GET_USERDATA_DOCUMENT =
		SBUFinder.class.getName() + ".getUserDataDocument";

	public static String GET_WEB_PART_BY_PAGE_ID_WEB_ID =
		SBUFinder.class.getName() + ".getWebPartsByPageId_WebId";

	public static String FIND_All_Lists_By_W_F =
		SBUFinder.class.getName() + ".findAllListsByW_F";

	public SBUFinder(DatabaseConnector databaseConnector, CustomSQL customSQL) {
		super(databaseConnector);

		_customSQL = customSQL;
	}

	public int countAllDocsByL_P_D_T(
			String listId, String parentId, String dirName,
			String[] excludedExt, String type)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, COUNT_ALL_DOCS_BY_L_P_D_T);

		sql = getAllDocsByL_P_D_TSql(
			listId, parentId, dirName, type, excludedExt, sql);

		List<HashMap> results = executeQuery(sql);

		return (Integer)results.get(
			0
		).get(
			"SUM_VALUE"
		);
	}

	public int countAllDocsByL_P_D_T_DIRECTORYNAME(
			String listId, String parentId, String dirName,
			String[] excludedExt, String type)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			SBUFinder.class, COUNT_ALL_DOCS_BY_L_P_D_T_DIRECTORYNAME);

		sql = getAllDocsByL_P_D_T_DIRECTORYNAMESql(
			listId, parentId, dirName, type, excludedExt, sql);

		List<HashMap> results = executeQuery(sql);

		return (Integer)results.get(
			0
		).get(
			"SUM_VALUE"
		);
	}

	public int countUserDataByListId(String listId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, COUNT_USERDATA_BY_LIST_ID);

		sql = StringUtil.replace(sql, "[$LIST_ID$]", listId);
		List<HashMap> results = executeQuery(sql);

		return (Integer)results.get(
			0
		).get(
			"SUM_VALUE"
		);
	}

	public List<HashMap> findAllDocsByL_P_D_T(
			String listId, String parentId, String dirName, String type,
			String[] exludedExt, String orderByCol, int start, int delta)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, FIND_ALL_DOCS_BY_L_P_D_T);

		if (Validator.isNull(orderByCol)) {
			orderByCol = "ad.Id";
		}

		sql = getAllDocsByL_P_D_TSql(
			listId, parentId, dirName, type, exludedExt, sql);

		sql = addOrderBy(sql, orderByCol);
		sql = addPagination(sql, start, delta);

		return executeQuery(sql);
	}

	public List<HashMap> findAllDocsByL_P_D_T_DIRECTORYNAME(
			String listId, String parentId, String dirName, String type,
			String[] exludedExt, String orderByCol, int start, int delta)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			SBUFinder.class, FIND_ALL_DOCS_BY_L_P_D_T_DIRECTORYNAME);

		if (Validator.isNull(orderByCol)) {
			orderByCol = "ad.Id";
		}

		sql = getAllDocsByL_P_D_T_DIRECTORYNAMESql(
			listId, parentId, dirName, type, exludedExt, sql);

		sql = addOrderBy(sql, orderByCol);
		sql = addPagination(sql, start, delta);

		return executeQuery(sql);
	}

	public List<HashMap> findAllListsByW_F(String webId, String[] featureIds)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, FIND_All_Lists_By_W_F);

		sql = StringUtil.replace(sql, "[$WEB_ID$]", webId);
		String clause = addMultipleClause(featureIds);

		sql = StringUtil.replace(sql, "[$FEATURE_ID$]", clause);

		return executeQuery(sql);
	}

	public List<HashMap> findAllWebs()
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, FIND_ALL_WEBS);

		//		sql = StringUtil.replace(sql,"[$DIR_NAME$]", dirName);

		return executeQuery(sql);
	}

	public List<HashMap> findByDN(String dirName)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, FIND_BY_C_G);

		sql = StringUtil.replace(sql, "[$DIR_NAME$]", dirName);

		return executeQuery(sql);
	}

	public List<HashMap> getDocById(String docId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, GET_DOC_BY_ID);

		sql = StringUtil.replace(sql, "[$ID$]", docId);

		return executeQuery(sql);
	}

	public List<HashMap> getListCategories(String listId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, GET_LIST_CATEGORIES);

		sql = StringUtil.replace(sql, "[$LIST_ID$]", listId);

		return executeQuery(sql);

		//        return null;

	}

	public List<HashMap> getRootWebId(String webId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, GET_ROOT_WEB_ID);

		sql = StringUtil.replace(sql, "[$WEB_ID$]", webId);

		return executeQuery(sql);
	}

	public List<HashMap> getUserDataByListId(
			String listId, String orderByCol, int start, int delta)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, GET_USERDATA_BY_LIST_ID);

		sql = StringUtil.replace(sql, "[$LIST_ID$]", listId);

		if (Validator.isNull(orderByCol)) {
			orderByCol = "aud.tp_Created";
		}

		sql = addOrderBy(sql, orderByCol);

		if ((start > -1) && (delta > 0)) {
			sql = addPagination(sql, start, delta);
		}

		return executeQuery(sql);
	}

	public List<HashMap> getUserDataByTp_ID(
			String listId, String orderByCol, int start, int delta)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, GET_USERDATA_BY_TP_ID);

		sql = StringUtil.replace(sql, "[$tp_ID$]", listId);

		return executeQuery(sql);
	}

	public List<HashMap> getUserDataDocument(String docId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(SBUFinder.class, GET_USERDATA_DOCUMENT);

		sql = StringUtil.replace(sql, "[$DOC_ID$]", docId);

		return executeQuery(sql);
	}

	public List<HashMap> getWebPartsByPageId_WebId(String pageId, String webId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			SBUFinder.class, GET_WEB_PART_BY_PAGE_ID_WEB_ID);

		sql = StringUtil.replace(sql, "[$PAGE_ID$]", pageId);
		sql = StringUtil.replace(sql, "[$WEB_ID$]", webId);

		return executeQuery(sql);
	}

	private String addMultipleClause(String[] excludedExt) {
		StringBuffer sb = new StringBuffer();

		for (int i = 0; i < excludedExt.length; i++) {
			String ext = excludedExt[i];

			sb.append(
				StringPool.APOSTROPHE
			).append(
				ext
			).append(
				StringPool.APOSTROPHE
			);

			if ((i + 1) < excludedExt.length) {
				sb.append(StringPool.COMMA);
			}
		}

		return sb.toString();
	}

	private String addOrderBy(String sql, String orderByCol) {
		if (Validator.isNotNull(orderByCol)) {
			sql += " ORDER BY " + orderByCol;
		}

		return sql;
	}

	private String addPagination(String sql, int start, int delta) {
		if ((start >= 0) && (delta >= 0)) {
			sql +=
				" OFFSET " + start + " ROWS FETCH NEXT " + delta + " ROWS ONLY";
		}

		return sql;
	}

	private String getAllDocsByL_P_D_T_DIRECTORYNAMESql(
		String listId, String parentId, String dirName, String type,
		String[] excludedExt, String sql) {

		if (Validator.isNotNull(listId)) {
			sql = StringUtil.replace(sql, "[$LIST_ID$]", listId);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.ListId = '[$LIST_ID$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(parentId)) {
			sql = StringUtil.replace(sql, "[$PARENT_ID$]", parentId);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.ParentId = '[$PARENT_ID$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(dirName)) {
			sql = StringUtil.replace(sql, "[$DIR_NAME$]", dirName);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.DirName LIKE '[$DIR_NAME$]'% AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(type)) {
			sql = StringUtil.replace(sql, "[$TYPE$]", type);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.Type = '[$TYPE$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(excludedExt)) {
			String clause = addMultipleClause(excludedExt);

			sql = StringUtil.replace(sql, "[$EXCLUDED_EXT$]", clause);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.Extension IN ([$EXCLUDED_EXT$]) AND",
				StringPool.BLANK);
		}

		return sql;
	}

	private String getAllDocsByL_P_D_TSql(
		String listId, String parentId, String dirName, String type,
		String[] excludedExt, String sql) {

		if (Validator.isNotNull(listId)) {
			sql = StringUtil.replace(sql, "[$LIST_ID$]", listId);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.ListId = '[$LIST_ID$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(parentId)) {
			sql = StringUtil.replace(sql, "[$PARENT_ID$]", parentId);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.ParentId = '[$PARENT_ID$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(dirName)) {
			sql = StringUtil.replace(sql, "[$DIR_NAME$]", dirName);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.DirName = '[$DIR_NAME$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(type)) {
			sql = StringUtil.replace(sql, "[$TYPE$]", type);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.Type = '[$TYPE$]' AND", StringPool.BLANK);
		}

		if (Validator.isNotNull(excludedExt)) {
			String clause = addMultipleClause(excludedExt);

			sql = StringUtil.replace(sql, "[$EXCLUDED_EXT$]", clause);
		}
		else {
			sql = StringUtil.replace(
				sql, "ad.Extension IN ([$EXCLUDED_EXT$]) AND",
				StringPool.BLANK);
		}

		return sql;
	}

	private CustomSQL _customSQL;

}