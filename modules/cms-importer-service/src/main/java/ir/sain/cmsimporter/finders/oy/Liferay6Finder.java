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
public class Liferay6Finder extends FinderImpl implements Finder {

	public static final String FIND_ALL_CLASS_NAMES =
		Liferay6Finder.class.getName() + ".findAllClassNames";

	public static final String FIND_ALL_JOURNAL_STRUCTURE_62_BY_GROUP_ID =
		Liferay6Finder.class.getName() + ".findAllJournalStructure62ByGroupId";

	public static final String FIND_ALL_JOURNAL_STRUCTURE_BY_GROUP_ID =
		Liferay6Finder.class.getName() + ".findAllJournalStructureByGroupId";

	public static final String FIND_ASSET_CATEGORY_BY_V_PC =
		Liferay6Finder.class.getName() + ".findAssetCategoryByV_PC";

	public static final String FIND_ASSET_ENTRIES_ASSET_CATEGORIES_BY_C =
		Liferay6Finder.class.getName() + ".findAssetEntriesAssetCategoriesByC";

	public static final String FIND_ASSET_ENTRIES_ASSET_TAGS_BY_C =
		Liferay6Finder.class.getName() + ".findAssetEntriesAssetTagsByC";

	public static final String FIND_ASSET_ENTRY_BY_CLASSUUID =
		Liferay6Finder.class.getName() + ".findAssetEntryByClassUUID";

	public static final String FIND_ASSET_TAG_BY_ID =
		Liferay6Finder.class.getName() + ".findAssetTagById";

	public static final String FIND_ASSET_VOCABULARY_BY_C_G =
		Liferay6Finder.class.getName() + ".findAssetVocabularyByC_G";

	public static final String FIND_CLASS_NAME_BY_VALUE =
		Liferay6Finder.class.getName() + ".findClassNameByValue";

	public static final String FIND_DL_CONTENT_BY_R_P_V =
		Liferay6Finder.class.getName() + ".findDlContentByR_P_V";

	public static final String FIND_DL_FILE_ENTRIES_BY_C_G_F =
		Liferay6Finder.class.getName() + ".findDlFileEntriesByC_G";

	public static final String FIND_DL_FILE_ENTRIES_BY_NAME =
		Liferay6Finder.class.getName() + ".findDlFileEntriesByName";

	public static final String FIND_DL_FOLDERS_BYC_G_PF =
		Liferay6Finder.class.getName() + ".findDlFoldersByC_G_PF";

	public static final String FIND_EDU_TEACHER_BY_ID =
		Liferay6Finder.class.getName() + ".findEduTeacherById";

	public static final String FIND_GLOBAL_GROUP_BY_C =
		Liferay6Finder.class.getName() + ".findGlobalGroupBy_C";

	public static final String FIND_GROUP_BY_C_CP =
		Liferay6Finder.class.getName() + ".findGroupBy_C_CP";

	public static final String FIND_IMAGE_BY_I =
		Liferay6Finder.class.getName() + ".findImageById";

	public static final String FIND_JOURNAL_ARTICLE_BY_C_G_A =
		Liferay6Finder.class.getName() + ".findJournalArticleByC_G_A";

	public static final String FIND_JOURNAL_ARTICLES_BY_C_G_S =
		Liferay6Finder.class.getName() + ".findJournalArticlesByC_G_S";

	public static final String FIND_JOURNAL_TEMPLATE_BY_G_S =
		Liferay6Finder.class.getName() +
			".findJournalTemplateByGroupIdAndStructureId";

	public static final String FIND_LAYOUT_BY_C_G_L =
		Liferay6Finder.class.getName() + ".findLayoutBy_C_G_L";

	public static final String FIND_LAYOUT_BY_C_G_PL =
		Liferay6Finder.class.getName() + ".findLayoutBy_C_G_PL";

	public static final String FIND_LAYOUT_BY_UUID =
		Liferay6Finder.class.getName() + ".findLayoutBy_UUID";

	public static final String FIND_LAYOUTS_BY_C_G_T =
		Liferay6Finder.class.getName() + ".findLayoutsBy_C_G_T";

	public static final String FIND_ORGANIZATIONS_BY_C_P =
		Liferay6Finder.class.getName() + ".findOrganizationsByC_P";

	public static final String FIND_PORTLET_PREFERENCES_BY_PL_P =
		Liferay6Finder.class.getName() + ".findPortletPreferencesByPL_P";

	public static final String FIND_SITE_GROUPS_BY_C =
		Liferay6Finder.class.getName() + ".findSiteGroupsBy_C";

	public static final String FIND_USER_GROUP_BY_C =
		Liferay6Finder.class.getName() + ".findUserGroupBy_C";

	public static final String FIND_GALLERIES_BY_GROUP_ID =
		Liferay6Finder.class.getName() + ".findGalleriesByGroupId";

	public static final String FIND_GALLERY_FILES_BY_GALLERY_ID =
		Liferay6Finder.class.getName() + ".findGalleryFilesByGalleryId";

	public Liferay6Finder(
		DatabaseConnector databaseConnector, CustomSQL customSQL,
		double sourceLiferayVersion) {

		super(databaseConnector);

		_customSQL = customSQL;
		_sourceLiferayVersion = sourceLiferayVersion;
	}

	public List<HashMap<String, Object>> findAllClassNames()
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_ALL_CLASS_NAMES);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findAssetCategory(
			long vocabularyId, long parentCategoryId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_ASSET_CATEGORY_BY_V_PC);

		sql = StringUtil.replace(
			sql, "[$VOCABULARY_ID$]", String.valueOf(vocabularyId));
		sql = StringUtil.replace(
			sql, "[$PARENT_CATEGORY_ID$]", String.valueOf(parentCategoryId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findAssetEntriesAssetCategories(
			long classPK)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_ASSET_ENTRIES_ASSET_CATEGORIES_BY_C);

		sql = StringUtil.replace(sql, "[$CLASSPK$]", String.valueOf(classPK));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findAssetEntriesAssetTagsByC(
			long classPK)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_ASSET_ENTRIES_ASSET_TAGS_BY_C);

		sql = StringUtil.replace(sql, "[$CLASSPK$]", String.valueOf(classPK));

		return executeQuery(sql);
	}

	public HashMap<String, Object> findAssetEntryByClassUUID(String classUUID)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_ASSET_ENTRY_BY_CLASSUUID);

		sql = StringUtil.replace(sql, "[$CLASSUUID$]", classUUID);

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return (HashMap<String, Object>)results.get(0);
		}

		return null;
	}

	public HashMap<String, Object> findAssetTagById(String tagId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_ASSET_TAG_BY_ID);

		sql = StringUtil.replace(sql, "[$TAG_ID$]", tagId);

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return (HashMap<String, Object>)results.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findAssetVocabulary(
			long companyId, String groupId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_ASSET_VOCABULARY_BY_C_G);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);

		return executeQuery(sql);
	}

	public HashMap<String, Object> findClassName(String value)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_CLASS_NAME_BY_VALUE);

		sql = StringUtil.replace(sql, "[$VALUE$]", value);

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return (HashMap<String, Object>)results.get(0);
		}

		return null;
	}

	public HashMap<String, Object> findDLContent(
			String groupId, String path, String version)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_DL_CONTENT_BY_R_P_V);

		sql = StringUtil.replace(sql, "[$REPOSITORY_ID$]", groupId);
		sql = StringUtil.replace(sql, "[$PATH_$]", path);
		sql = StringUtil.replace(sql, "[$VERSION$]", String.valueOf(version));

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return (HashMap<String, Object>)results.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findDlFileEntries(
			long companyId, String groupId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_DL_FILE_ENTRIES_BY_C_G_F);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);

		return executeQuery(sql);
	}

	public HashMap<String, Object> findDlFileEntry(String name)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_DL_FILE_ENTRIES_BY_NAME);

		sql = StringUtil.replace(sql, "[$name$]", name);

		List<HashMap<String, Object>> results = executeQuery(sql);

		if ((results != null) && !results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findDlFolders(
			long companyId, String groupId, String parentFolderId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_DL_FOLDERS_BYC_G_PF);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		sql = StringUtil.replace(sql, "[$PARENT_FOLDER_ID$]", parentFolderId);

		return executeQuery(sql);
	}

	public HashMap<String, Object> findEduTeacherById(long teacherId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_EDU_TEACHER_BY_ID);

		sql = StringUtil.replace(
			sql, "[$TEACHER_ID$]", String.valueOf(teacherId));

		List<HashMap<String, Object>> results = executeQuery(sql);

		if ((results != null) && !results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public HashMap<String, Object> findGlobalGroup(long companyId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_GLOBAL_GROUP_BY_C);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));

		List<HashMap<String, Object>> result = executeQuery(sql);

		if (result != null) {
			return result.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findGroup(long companyId, long classPK)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_GROUP_BY_C_CP);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$CLASSPK$]", String.valueOf(classPK));

		return executeQuery(sql);
	}

	public HashMap<String, Object> findImageBy(long imageId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_IMAGE_BY_I);

		sql = StringUtil.replace(sql, "[$IMAGEID$]", String.valueOf(imageId));

		List<HashMap<String, Object>> results = executeQuery(sql);

		if ((results != null) && !results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findJournalArticle(
			long companyId, String groupId, String articleId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_JOURNAL_ARTICLE_BY_C_G_A);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		sql = StringUtil.replace(sql, "[$ARTICLE_ID$]", articleId);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findJournalArticles(
			long companyId, String groupId, String structureId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_JOURNAL_ARTICLES_BY_C_G_S);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));

		if (Validator.isNotNull(groupId)) {
			sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		}
		else {
			sql = StringUtil.replace(sql, "AND groupid = [$GROUP_ID$]", "");
		}

		if (Validator.isNull(structureId)) {
			sql = StringUtil.replace(
				sql, "structureid = '[$STRUCTURE_ID$]'",
				"(structureid = '' OR structureid IS NULL)");
		}

		sql = StringUtil.replace(sql, "[$STRUCTURE_ID$]", structureId);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findJournalStructureByGroupId(
			String groupId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class,
			(getSourceLiferayVersion() == 6.2) ?
				FIND_ALL_JOURNAL_STRUCTURE_62_BY_GROUP_ID :
					FIND_ALL_JOURNAL_STRUCTURE_BY_GROUP_ID);

		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>>
			findJournalTemplateByGroupIdAndStructureId(
				String groupId, long structureId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_JOURNAL_TEMPLATE_BY_G_S);

		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);

		if (getSourceLiferayVersion() == 6.2) {
			sql = StringUtil.replace(sql, "AND structureId", "AND classpk");
		}

		sql = StringUtil.replace(
			sql, "[$STRUCTURE_ID$]", String.valueOf(structureId));

		return executeQuery(sql);
	}

	public HashMap<String, Object> findLayout(
			long companyId, String groupId, long plid)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_LAYOUT_BY_C_G_PL);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		sql = StringUtil.replace(sql, "[$PLID$]", String.valueOf(plid));

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public HashMap<String, Object> findLayout(
			long companyId, String groupId, String uuid)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_LAYOUT_BY_UUID);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		sql = StringUtil.replace(sql, "[$UUID$]", uuid);

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public HashMap<String, Object> findLayoutByLayoutId(
			long companyId, String groupId, long layoutId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_LAYOUT_BY_C_G_L);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		sql = StringUtil.replace(sql, "[$LAYOUTID$]", String.valueOf(layoutId));

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findLayouts(
			long companyId, String groupId, String type, long parentlayoutid)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_LAYOUTS_BY_C_G_T);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));
		sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
		sql = StringUtil.replace(
			sql, "[$PARENT_LAYOUT_ID$]", String.valueOf(parentlayoutid));

		if (Validator.isNull(type)) {
			sql = StringUtil.replace(sql, "AND type_ = '[$TYPE$]'", "");
		}
		else {
			sql = StringUtil.replace(sql, "[$TYPE$]", type);
		}

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findOrganizations(
			long companyId, long parentOrganizationId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_ORGANIZATIONS_BY_C_P);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));

		if (parentOrganizationId != -1) {
			sql = StringUtil.replace(
				sql, "[$PARENT_ORGANIZATION_ID$]",
				String.valueOf(parentOrganizationId));
		}
		else {
			sql = StringUtil.replace(
				sql, "AND parentorganizationid = [$PARENT_ORGANIZATION_ID$]",
				StringPool.BLANK);
		}

		return executeQuery(sql);
	}

	public HashMap<String, Object> findPortletPreferences(
			long plid, String portletId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_PORTLET_PREFERENCES_BY_PL_P);

		sql = StringUtil.replace(sql, "[$PLID$]", String.valueOf(plid));
		sql = StringUtil.replace(sql, "[$PORTLET_ID$]", portletId);

		List<HashMap<String, Object>> results = executeQuery(sql);

		if (!results.isEmpty()) {
			return results.get(0);
		}

		return null;
	}

	public List<HashMap<String, Object>> findSiteGroups(long companyId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_SITE_GROUPS_BY_C);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findUserGroup(long companyId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_USER_GROUP_BY_C);

		sql = StringUtil.replace(
			sql, "[$COMPANY_ID$]", String.valueOf(companyId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findGalleries(long groupId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(Liferay6Finder.class, FIND_GALLERIES_BY_GROUP_ID);

		sql = StringUtil.replace(sql, "[$GROUP_ID$]", String.valueOf(groupId));

		return executeQuery(sql);
	}

	public List<HashMap<String, Object>> findGalleryFilesByGalleryId(
			long galleryId)
		throws ClassNotFoundException, SQLException {

		String sql = _customSQL.get(
			Liferay6Finder.class, FIND_GALLERY_FILES_BY_GALLERY_ID);

		sql = StringUtil.replace(
			sql, "[$GALLERY_ID$]", String.valueOf(galleryId));

		return executeQuery(sql);
	}

	public double getSourceLiferayVersion() {
		return _sourceLiferayVersion;
	}

	private CustomSQL _customSQL;
	private double _sourceLiferayVersion = 6.1;

}