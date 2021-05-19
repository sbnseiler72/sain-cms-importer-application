package ir.sain.cmsimporter.finders.oy;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.dao.orm.custom.sql.CustomSQLUtil;
import com.liferay.portal.kernel.util.StringUtil;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.Finder;
import ir.sain.cmsimporter.util.database.FinderImpl;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public class Liferay6Finder extends FinderImpl implements Finder {

    public Liferay6Finder(DatabaseConnector databaseConnector) {
        super(databaseConnector);
    }

    public List<HashMap> findSiteGroups(long companyId) throws SQLException, ClassNotFoundException {
        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_SITE_GROUPS_BY_C);
        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        return executeQuery(sql);
    }

    public HashMap findGlobalGroup(long companyId) throws SQLException, ClassNotFoundException {
        List<HashMap> result = null;
        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_GLOBAL_GROUP_BY_C);
        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        result = executeQuery(sql);

        if (result != null) {
            return result.get(0);
        } else {
            return null;
        }
    }

    public List<HashMap> findOrganizations(long companyId, long parentOrganizationId)
            throws SQLException, ClassNotFoundException {
        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_ORGANIZATIONS_BY_C_P);
        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));

        if (parentOrganizationId != -1) {
            sql = StringUtil.replace(sql, "[$PARENT_ORGANIZATION_ID$]", String.valueOf(parentOrganizationId));
        } else {
            sql = StringUtil.replace(sql, "AND parentorganizationid = [$PARENT_ORGANIZATION_ID$]", StringPool.BLANK);
        }

        return executeQuery(sql);
    }

    public List<HashMap> findGroup(long companyId, long classPK)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_GROUP_BY_C_CP);

        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        sql = StringUtil.replace(sql, "[$CLASSPK$]", String.valueOf(classPK));

        return executeQuery(sql);
    }

    public List<HashMap> findDlFolders(long companyId, String groupId, String parentFolderId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_DL_FOLDERS_BYC_G_PF);

        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
        sql = StringUtil.replace(sql, "[$PARENT_FOLDER_ID$]", parentFolderId);

        return executeQuery(sql);
    }

    public List<HashMap> findDlFileEntries(long companyId, String groupId, String folderId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_DL_FILE_ENTRIES_BY_C_G_F);

        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);

        return executeQuery(sql);
    }

    public List<HashMap> findJournalArticle(long companyId, String groupId, String articleId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_JOURNAL_ARTICLE_BY_C_G_A);

        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
        sql = StringUtil.replace(sql, "[$ARTICLE_ID$]", articleId);

        return executeQuery(sql);
    }

    public List<HashMap> findJournalArticles(long companyId, String groupId, String structureId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_JOURNAL_ARTICLES_BY_C_G_S);

        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);
        sql = StringUtil.replace(sql, "[$STRUCTURE_ID$]", structureId);

        return executeQuery(sql);
    }

    public List<HashMap> findAssetVocabulary(long companyId, String groupId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_ASSET_VOCABULARY_BY_C_G);

        sql = StringUtil.replace(sql, "[$COMPANY_ID$]", String.valueOf(companyId));
        sql = StringUtil.replace(sql, "[$GROUP_ID$]", groupId);

        return executeQuery(sql);
    }

    public List<HashMap> findAssetCategory(long vocabularyId, long parentCategoryId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_ASSET_CATEGORY_BY_V_PC);

        sql = StringUtil.replace(sql, "[$VOCABULARY_ID$]", String.valueOf(vocabularyId));
        sql = StringUtil.replace(sql, "[$PARENT_CATEGORY_ID$]", String.valueOf(parentCategoryId));

        return executeQuery(sql);
    }

    public List<HashMap> findAssetEntriesAssetCategories(long classPK)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_ASSET_ENTRIES_ASSET_CATEGORIES_BY_C);

        sql = StringUtil.replace(sql, "[$CLASSPK$]", String.valueOf(classPK));

        return executeQuery(sql);
    }

    public List<HashMap> findAssetEntriesAssetTagsByC(long classPK)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_ASSET_ENTRIES_ASSET_TAGS_BY_C);

        sql = StringUtil.replace(sql, "[$CLASSPK$]", String.valueOf(classPK));

        return executeQuery(sql);
    }

    public HashMap findImageBy(long imageId)
            throws SQLException, ClassNotFoundException {

        String sql = CustomSQLUtil.get(Liferay6Finder.class, FIND_IMAGE_BY_I);

        sql = StringUtil.replace(sql, "[$IMAGEID$]", String.valueOf(imageId));

        List<HashMap> results = executeQuery(sql);

        if (results != null && results.size() > 0) {
            return results.get(0);
        } else {
            return null;
        }

    }


    public static String FIND_SITE_GROUPS_BY_C = Liferay6Finder.class.getName() + ".findSiteGroupsBy_C";
    public static String FIND_GLOBAL_GROUP_BY_C = Liferay6Finder.class.getName() + ".findGlobalGroupBy_C";
    public static String FIND_ORGANIZATIONS_BY_C_P = Liferay6Finder.class.getName() + ".findOrganizationsByC_P";
    public static String FIND_GROUP_BY_C_CP = Liferay6Finder.class.getName() + ".findGroupBy_C_CP";
    public static String FIND_DL_FOLDERS_BYC_G_PF = Liferay6Finder.class.getName() + ".findDlFoldersByC_G_PF";
    public static String FIND_DL_FILE_ENTRIES_BY_C_G_F = Liferay6Finder.class.getName() + ".findDlFileEntriesByC_G";
    public static String FIND_JOURNAL_ARTICLE_BY_C_G_A = Liferay6Finder.class.getName() + ".findJournalArticleByC_G_A";
    public static String FIND_JOURNAL_ARTICLES_BY_C_G_S = Liferay6Finder.class.getName() + ".findJournalArticlesByC_G_S";
    public static String FIND_ASSET_VOCABULARY_BY_C_G = Liferay6Finder.class.getName() + ".findAssetVocabularyByC_G";
    public static String FIND_ASSET_CATEGORY_BY_V_PC = Liferay6Finder.class.getName() + ".findAssetCategoryByV_PC";
    public static String FIND_ASSET_ENTRIES_ASSET_CATEGORIES_BY_C = Liferay6Finder.class.getName() + ".findAssetEntriesAssetCategoriesByC";
    public static String FIND_ASSET_ENTRIES_ASSET_TAGS_BY_C = Liferay6Finder.class.getName() + ".findAssetEntriesAssetTagsByC";
    public static String FIND_IMAGE_BY_I = Liferay6Finder.class.getName() + ".findImageByI";

}