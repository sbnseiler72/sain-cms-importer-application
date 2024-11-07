package ir.sain.cmsimporter.internal.liferay6;


import com.liferay.dynamic.data.mapping.constants.DDMStructureConstants;
import com.liferay.dynamic.data.mapping.constants.DDMTemplateConstants;
import com.liferay.dynamic.data.mapping.model.DDMForm;
import com.liferay.dynamic.data.mapping.model.DDMFormLayout;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalServiceUtil;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalServiceUtil;
import com.liferay.journal.constants.JournalArticleConstants;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ClassNameLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.UnicodeProperties;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalServiceUtil;
import ir.sain.cmsimporter.util.LiferayXmlTransformer;
import ir.sain.cmsimporter.util.XMLParserUtil;
import ir.sain.cmsimporter.util.XSDToDDMFormConverter;
import ir.sain.cmsimporter.util.database.PostgresConnector;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.osgi.service.component.annotations.Component;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Component(
        configurationPid = {
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        immediate = true,
        property = {
                "cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
                "cms.importer.convert.resource.key=" + AutomatedConverter.KEY
        },
        service = ConvertProcess.class
)
public class AutomatedConverter extends BaseConvertProcess {

    public static final String KEY = "liferay-6-automated";
    private final Map<Long, Long> structureIdMap = new HashMap<>();
    private final Map<Long, Long> templateIdMap = new HashMap<>();

    @Override
    protected void doConvert(
            OrganizationMap organizationMap,
            HttpServletRequest httpServletRequest)
            throws ClassNotFoundException, IOException, PortalException,
            SQLException {
        ConvertSetting persianDatabaseSetting =
                ConvertSettingLocalServiceUtil.getConvertSettingByType(
                        ConvertSettingConstants.PERSIAN_DATABASE_SETTING);

        try {
            DatabaseConnector databaseConnector = _getDatabaseConnector(
                    persianDatabaseSetting);

            List<HashMap<String, Object>> structures =
                    databaseConnector.executeQuery(
                            "select * FROM journalstructure WHERE groupid = 10193");

            Connection connection = databaseConnector.getConnection();

            connection.close();

            ServiceContext serviceContext = ServiceContextFactory.getInstance(
                    DDMStructure.class.getName(), httpServletRequest);

            for (HashMap<String, Object> structure : structures) {
                _processStructure(structure, serviceContext, databaseConnector);
            }
        } catch (Exception exception) {
            _log.error(exception.getMessage());
        }
    }

    @Override
    protected void revertConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {

    }

    private DatabaseConnector _getDatabaseConnector(
            ConvertSetting persianDatabaseSetting) {

        UnicodeProperties unicodeProperties =
                persianDatabaseSetting.getSettingsProperties();

        String name = unicodeProperties.getProperty(
                ConvertSettingConstants.PERSIAN_DATABASE_NAME, "");
        String address = unicodeProperties.getProperty(
                ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, "");
        String userName = unicodeProperties.getProperty(
                ConvertSettingConstants.PERSIAN_DATABASE_USER_NAME, "");
        String password = unicodeProperties.getProperty(
                ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, "");

        return new PostgresConnector(userName, password, address, name, "5432");
    }

    private String _getSuccessMessage(
            String type, long id, Map<Locale, String> names, Locale locale) {

        return String.format(
                "Created new %s with ID: %d and Name: %s successfully.", type, id,
                names.get(locale));
    }

    private void _processStructure(
            HashMap<String, Object> structure, ServiceContext serviceContext,
            DatabaseConnector databaseConnector)
            throws Exception {

        long oldStructureId = GetterUtil.getLong(
                String.valueOf(structure.get("structureid")));

        Map<Locale, String> structureName =
                XMLParserUtil.getElementNameToHashMap(
                        String.valueOf(structure.get("name")), "Name");

        Map<Locale, String> structureDescription =
                XMLParserUtil.getElementNameToHashMap(
                        String.valueOf(structure.get("description")), "Description");

        String xsd = String.valueOf(structure.get("xsd"));

        DDMForm ddmForm = XSDToDDMFormConverter.convertXSDToDDMForm(xsd);

        DDMFormLayout ddmFormLayout = new DDMFormLayout();

        ddmFormLayout.setDefaultLocale(LocaleUtil.fromLanguageId("fa_IR"));

        long structureClassId = ClassNameLocalServiceUtil.getClassNameId(
                JournalArticle.class);

        DDMStructure ddmStructure = null;

        try {
            ddmStructure =
                    DDMStructureLocalServiceUtil.addStructure(
                            serviceContext.getUserId(), 37731,
                            DDMStructureConstants.DEFAULT_PARENT_STRUCTURE_ID,
                            structureClassId, null,
                            structureName, structureDescription, ddmForm, ddmFormLayout,
                            "json", DDMStructureConstants.TYPE_DEFAULT, serviceContext);

            structureIdMap.put(ddmStructure.getStructureId(), oldStructureId);

            _log.info(
                    _getSuccessMessage(
                            "DDMStructure", ddmStructure.getStructureId(),
                            structureName, serviceContext.getLocale()));

            _processTemplates(
                    oldStructureId, ddmStructure, structureClassId, serviceContext,
                    databaseConnector);

        } catch (Exception exception) {
            _log.error(
                    exception.getMessage() + " - Liferay6StructureId: " +
                            oldStructureId);
        }
    }

    private void _processTemplates(
            long oldStructureId, DDMStructure ddmStructure,
            long structureClassId, ServiceContext serviceContext,
            DatabaseConnector databaseConnector)
            throws Exception {

        List<HashMap<String, Object>> templates =
                databaseConnector.executeQuery(
                        "select * FROM journaltemplate WHERE groupid = 10193 AND " +
                                "structureid = '" + oldStructureId + "'");

        for (HashMap<String, Object> template : templates) {
            _processTemplate(
                    template, ddmStructure, structureClassId, serviceContext, databaseConnector);
        }
    }

    private void _processTemplate(
            HashMap<String, Object> template, DDMStructure ddmStructure,
            long structureClassId, ServiceContext serviceContext, DatabaseConnector databaseConnector)
            throws Exception {

        long templateClassId = ClassNameLocalServiceUtil.getClassNameId(
                DDMStructure.class);

        Long oldTemplateId = GetterUtil.getLong(String.valueOf(template.get("templateid")));

        Map<Locale, String> templateName =
                XMLParserUtil.getElementNameToHashMap(
                        String.valueOf(template.get("name")), "Name");

        Map<Locale, String> templateDescription =
                XMLParserUtil.getElementNameToHashMap(
                        String.valueOf(template.get("description")), "Description");

        String xsl = String.valueOf(template.get("xsl"));

        Map<String, String> fieldsName =
                XSDToDDMFormConverter.getAllFieldsName();

        for (Map.Entry<String, String> entry : fieldsName.entrySet()) {
            xsl = xsl.replace(entry.getKey(), entry.getValue());
        }

        try {
            DDMTemplate ddmTemplate = DDMTemplateLocalServiceUtil.addTemplate(
                    serviceContext.getUserId(), 37731, templateClassId,
                    ddmStructure.getStructureId(), structureClassId,
                    null, templateName, templateDescription,
                    DDMTemplateConstants.TEMPLATE_TYPE_DISPLAY, null, "vm", xsl,
                    true, false, null, null, serviceContext);

            templateIdMap.put(ddmTemplate.getTemplateId(), oldTemplateId);

            String successMessage = _getSuccessMessage(
                    "DDMTemplate", ddmTemplate.getTemplateId(), templateName,
                    serviceContext.getLocale());

            //////////////////////////////////////////////////////////////////////////
            Long oldStructureId = structureIdMap.get(ddmStructure.getStructureId());

            List<HashMap<String, Object>> webContents =
                    databaseConnector.executeQuery(
                            "WITH max_versions AS (SELECT articleid, MAX(version) AS max_version FROM public.journalarticle WHERE groupid = " + 10193 + " GROUP BY articleid)" +
                                    "SELECT j.* FROM public.journalarticle j JOIN max_versions mv ON j.articleid = mv.articleid AND j.version = mv.max_version WHERE j.groupid = " + 10193 + " AND structureid = '" + oldStructureId + "' AND templateid = '"+ oldTemplateId +"' ;");

            LiferayXmlTransformer liferayXmlTransformer = new LiferayXmlTransformer();

            for (HashMap<String, Object> webContent : webContents) {

                Map<Locale, String> title = XMLParserUtil.getElementNameToHashMap(
                        webContent.get("title").toString(), "Title");
                Map<Locale, String> description = XMLParserUtil.getElementNameToHashMap(
                        webContent.get("description").toString(), "Description");

                String content = webContent.get("content").toString();

                String friendlyURL = webContent.get("urltitle").toString();
                if (Validator.isNotNull(friendlyURL)) {
                    friendlyURL = JournalArticleConstants.CANONICAL_URL_SEPARATOR;
                }

                System.out.println(content);

                content = liferayXmlTransformer.transformXml(content);

                fieldsName = XSDToDDMFormConverter.getAllFieldsName();

                for (Map.Entry<String, String> fieldName: fieldsName.entrySet()){
                    content = content.replace(fieldName.getKey(), fieldName.getValue());
                }


                JournalArticle journalArticle = JournalArticleLocalServiceUtil.addArticle(
                        serviceContext.getUserId(),
                        37731,
                        0,
                        JournalArticleConstants.CLASS_NAME_ID_DEFAULT,
                        ddmStructure.getStructureId(),
                        null,
                        true,
                        JournalArticleConstants.VERSION_DEFAULT,
                        title,
                        description,
                        content,
                        ddmStructure.getStructureKey(),
                        ddmTemplate.getTemplateKey(),
                        null,
                        1,
                        1,
                        1970,
                        12,
                        31,
                        0,
                        0,
                        0,
                        0,
                        0,
                        true,
                        6,
                        20,
                        2020,
                        9,
                        46,
                        false,
                        true,
                        false,
                        null,
                        null,
                        null,
                        friendlyURL,
                        serviceContext);
            }

            _log.info(successMessage);
        } catch (Exception exception) {
            _log.error(
                    exception.getMessage() + " - Liferay6TemplateId: " +
                            oldTemplateId);
        }
    }

    private static final Log _log = LogFactory.getLog(
            AutomatedConverter.class);

    @Override
    public String getConfigurationMVCRenderCommand() {
        return null;
    }

    @Override
    public String getKey() {
        return KEY;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
