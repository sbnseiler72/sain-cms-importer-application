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

package ir.sain.cmsimporter.internal.liferay6.portlet;

import com.liferay.asset.kernel.model.AssetEntry;
import com.liferay.asset.kernel.service.AssetEntryLocalServiceUtil;
import com.liferay.dynamic.data.mapping.constants.DDMTemplateConstants;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalServiceUtil;
import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.headless.delivery.dto.v1_0.PageWidgetInstanceDefinition;
import com.liferay.headless.delivery.dto.v1_0.WidgetInstance;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.service.ClassNameLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.service.PortletPreferencesLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.template.TemplateConstants;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Portal;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;
import com.liferay.portlet.display.template.PortletDisplayTemplate;

import ir.sain.cmsimporter.constants.JournalMapConstants;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalServiceUtil;
import ir.sain.cmsimporter.util.CSVReportUtil;

import java.io.IOException;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.portlet.PortletPreferences;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	configurationPid = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration",
//	enabled = false,
	property = "liferay6.portlet.key=" + AssetPublisherPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class AssetPublisherPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY = "101";

	public static final String WIDGET_KEY =
		"com_liferay_asset_publisher_web_portlet_AssetPublisherPortlet";

	@Override
	public PageElement[] getElementDefinition(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap, Locale locale)
		throws IOException, JSONException {

		PageElement[] pageElements = addTitlePageElement(
			srcPortletPreferences, new PageElement[0], locale);

		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create("Widget"));

		WidgetInstance widgetInstance = new WidgetInstance();

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put("selectionStyle", "dynamic");

		widgetInstance.setWidgetName(WIDGET_KEY);

		widgetInstance.setWidgetConfig(widgetConfig);

		widgetInstance.setWidgetInstanceId(getInstanceId(srcPortletId));

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		pageElements = ArrayUtil.append(pageElements, pageElement);

		for (PageElement element : pageElements) {
			_log.info(element.toString());
		}

		return pageElements;
	}

	@Override
	public String getKEY() {
		return PORTLET_KEY;
	}

	@Override
	public String getWidgetKey() {
		return WIDGET_KEY;
	}

	@Override
	public void postConvert(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap,
			Map<Long, String> srcClassNameIdMap, long portletPreferencesId)
		throws Exception {

		_log.info("Post Convert " + WIDGET_KEY);

		com.liferay.portal.kernel.model.PortletPreferences
			liferay7PortletPreferences =
				PortletPreferencesLocalServiceUtil.getPortletPreferences(
					portletPreferencesId);

		_log.info("Source portlet preferences: " + srcPortletPreferences);

		PortletPreferences liferay6Preferences = getPortletPreferences(
			srcPortletPreferences);

		PortletPreferences liferay7Preferences = getPortletPreferences(
			liferay7PortletPreferences.getPreferences());

		Group globalGroup = _groupLocalService.getCompanyGroup(
			organizationMap.getCompanyId());

		String anyAssetType = liferay6Preferences.getValue(
			"anyAssetType", "true");

		String anyClassTypeJournalArticleAssetRendererFactory =
			liferay6Preferences.getValue(
				"anyClassTypeJournalArticleAssetRendererFactory", "true");

		String selectionStyle = liferay6Preferences.getValue(
			"selectionStyle", "dynamic");

		if (selectionStyle.equals("manual")) {
			String[] assetEntryXml = liferay6Preferences.getValues(
				"assetEntryXml", new String[0]);

			if ((assetEntryXml != null) && (assetEntryXml.length > 0)) {
				String[] liferay7AssetEntryXML = new String[0];

				Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

				for (String s : assetEntryXml) {
					_log.info("entry EXM = " + s);

					Document document = SAXReaderUtil.read(s);

					Element rootElement = document.getRootElement();

					String assetEntryUuid = rootElement.elementText(
						"asset-entry-uuid");

					String assetEntryType = rootElement.elementText(
						"asset-entry-type");

					if (assetEntryType.equals(
							"com.liferay.portlet.journal.model." +
								"JournalArticle")) {

						HashMap<String, Object> assetEntry =
							liferay6Finder.findAssetEntryByClassUUID(
								assetEntryUuid);

						if ((assetEntry != null) && !assetEntry.isEmpty()) {
							long classPK = (Long)assetEntry.get("classpk");

							List<JournalMap> journalMapList =
								_journalMapLocalService.getJournalMapBYSJ_S(
									String.valueOf(classPK),
									JournalMapConstants.STATUS_CONVERTED);

							if ((journalMapList != null) &&
								!journalMapList.isEmpty()) {

								JournalMap journalMap = journalMapList.get(0);

								AssetEntry assetEntry1 =
									AssetEntryLocalServiceUtil.fetchEntry(
										"com.liferay.journal.model." +
											"JournalArticle",
										journalMap.getDesJournalId());

								if (assetEntry1 != null) {
									String assetEntryXMLLiferay7 =
										_getAssetEntryXml(
											"com.liferay.journal.model." +
												"JournalArticle",
											assetEntry1.getClassUuid());

									liferay7AssetEntryXML = ArrayUtil.append(
										liferay7AssetEntryXML,
										assetEntryXMLLiferay7);
								}
							}
						}
					}
				}

				liferay7Preferences.setValues(
					"assetEntryXml", liferay7AssetEntryXML);
			}
		}

		String delta = liferay6Preferences.getValue("delta", "20");
		String paginationType = liferay6Preferences.getValue(
			"paginationType", "none");
		String displayStyle = liferay6Preferences.getValue(
			"displayStyle", "title-list");

		String classTypeIdsJournalArticleAssetRendererFactory =
			liferay6Preferences.getValue(
				"classTypeIdsJournalArticleAssetRendererFactory", "");

		String[] classNameIds = liferay6Preferences.getValues(
			"classNameIds", new String[0]);

		String orderByColumn1 = liferay6Preferences.getValue(
			"orderByColumn1", "modifiedDate");
		String orderByType1 = liferay6Preferences.getValue(
			"orderByType1", "DESC");

		String orderByColumn2 = liferay6Preferences.getValue(
			"orderByColumn2", "title");
		String orderByType2 = liferay6Preferences.getValue(
			"orderByType2", "ASC");

		String[] scopeIds = liferay6Preferences.getValues(
			"scopeIds", new String[0]);

		DDMTemplate ddmTemplate = _addORGetDDMTemplate(
			displayStyle, globalGroup);

		if (ddmTemplate != null) {
			Layout layout = _layoutLocalService.getLayout(
				layoutMap.getDesLayoutId());

			String destLayoutURL = getDestLayoutURL(
				layout.getFriendlyURL(LocaleUtil.getDefault()),
				"old.guilan.ac.ir", layout.getGroupId());

			_log.info(
				CSVReportUtil.createHyperLink(destLayoutURL) +
					StringPool.COMMA_AND_SPACE +
						layout.getName(LocaleUtil.getDefault()) +
							StringPool.COMMA_AND_SPACE +
								ddmTemplate.getTemplateKey());
		}

		String[] liferay7ClassNameIds = _liferay7ClassNameIds(
			srcClassNameIdMap, classNameIds);

		if (anyAssetType.equals("true")) {
			liferay7Preferences.setValue("anyAssetType", "true");
		}
		else {
			liferay7Preferences.setValue(
				"anyAssetType",
				_liferay7ClassNameId(
					"com.liferay.journal.model.JournalArticle"));
		}

		liferay7Preferences.setValue("selectionStyle", selectionStyle);
		liferay7Preferences.setValue("orderByColumn1", orderByColumn1);
		liferay7Preferences.setValue("orderByType1", orderByType1);
		liferay7Preferences.setValue("orderByColumn2", orderByColumn2);
		liferay7Preferences.setValue("orderByType2", orderByType2);
		liferay7Preferences.setValue("delta", delta);
		liferay7Preferences.setValue("paginationType", paginationType);

		liferay7Preferences.setValue(
			"displayStyle", "ddmTemplate_" + ddmTemplate.getTemplateKey());
		liferay7Preferences.setValue(
			"displayStyleGroupId", String.valueOf(globalGroup.getGroupId()));

		if ((liferay7ClassNameIds != null) &&
			(liferay7ClassNameIds.length > 0)) {

			liferay7Preferences.setValues("classNameIds", liferay7ClassNameIds);
		}

		String[] liferay7ScopeIds = {};

		for (String scopeId : scopeIds) {
			String stringScopeId = StringUtil.removeSubstring(
				scopeId, "Group_");

			OrganizationMap scopeOrganizationMap =
				OrganizationMapLocalServiceUtil.getOrganizationMapBySrcGroupId(
					organizationMap.getCompanyId(), stringScopeId);

			if (scopeOrganizationMap != null) {
				liferay7ScopeIds = ArrayUtil.append(
					liferay7ScopeIds,
					"Group_" + scopeOrganizationMap.getDesGroupId());
			}
		}

		if ((liferay7ScopeIds != null) && (liferay7ScopeIds.length > 0)) {
			liferay7Preferences.setValues("scopeIds", liferay7ScopeIds);
		}

		for (int i = 0; i < 10; i++) {
			String[] queryValues = liferay6Preferences.getValues(
				"queryValues" + i, null);

			if (queryValues == null) {
				continue;
			}

			String queryName = liferay6Preferences.getValue(
				"queryName" + i, "");

			_log.info("Query Name " + i + " " + queryName);

			String queryAndOperator = liferay6Preferences.getValue(
				"queryAndOperator" + i, "");

			String queryContains = liferay6Preferences.getValue(
				"queryContains" + i, "");

			liferay7Preferences.setValue("queryName" + i, queryName);
			liferay7Preferences.setValue(
				"queryAndOperator" + i, queryAndOperator);
			liferay7Preferences.setValue("queryContains" + i, queryContains);

			if (queryName.equals("assetCategories")) {
				String[] categoryIds = _getLiferay7CategoryIds(queryValues);

				liferay7Preferences.setValues("queryValues" + i, categoryIds);
			}
			else {
				liferay7Preferences.setValues("queryValues" + i, queryValues);
			}
		}

		String[] liferay7ClassTypeIds = _getClassTypeIds(
			classTypeIdsJournalArticleAssetRendererFactory);

		if ((liferay7ClassTypeIds != null) &&
			(liferay7ClassTypeIds.length > 0)) {

			for (String liferay7ClassTypeId : liferay7ClassTypeIds) {
				System.out.println(
					"liferay7ClassTypeId = " + liferay7ClassTypeId);
			}

			liferay7Preferences.setValue(
				"classTypeIdsJournalArticleAssetRendererFactory",
				StringUtil.merge(liferay7ClassTypeIds));
			liferay7Preferences.setValues("classTypeIds", liferay7ClassTypeIds);
		}

		liferay7Preferences.setValue(
			"anyClassTypeJournalArticleAssetRendererFactory",
			anyClassTypeJournalArticleAssetRendererFactory);

		Layout layout = _layoutLocalService.getLayout(
			liferay7PortletPreferences.getPlid());

		Layout draftLayout = layout.fetchDraftLayout();

		PortletPreferencesLocalServiceUtil.updatePreferences(
			liferay7PortletPreferences.getOwnerId(),
			liferay7PortletPreferences.getOwnerType(),
			liferay7PortletPreferences.getPlid(),
			liferay7PortletPreferences.getPortletId(), liferay7Preferences);

		if (draftLayout != null) {
			PortletPreferencesLocalServiceUtil.updatePreferences(
				liferay7PortletPreferences.getOwnerId(),
				liferay7PortletPreferences.getOwnerType(),
				draftLayout.getPlid(),
				liferay7PortletPreferences.getPortletId(), liferay7Preferences);
		}
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		_liferay6JournalArticleConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6JournalArticleConfiguration.class, properties);
	}

	@Reference(unbind = "-")
	protected void setJournalMapLocalService(
		JournalMapLocalService journalMapLocalService) {

		_journalMapLocalService = journalMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
	}

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private DDMTemplate _addORGetDDMTemplate(
			String displayStyle, Group globalGroup)
		throws Exception {

		DDMTemplate ddmTemplate = DDMTemplateLocalServiceUtil.fetchTemplate(
			globalGroup.getGroupId(),
			_portal.getClassNameId(AssetEntry.class.getName()), displayStyle);

		if (ddmTemplate == null) {
			Class<?> clazz = getClass();

			String defaultDDMTemplate = StringUtil.read(
				clazz.getClassLoader(),
				"ir/sain/cmsimporter/internal/liferay6/dependencies" +
					"/ddm.template/default-asset-publisher-template.ftl");

			ddmTemplate = DDMTemplateLocalServiceUtil.addTemplate(
				_userLocalService.getDefaultUserId(globalGroup.getCompanyId()),
				globalGroup.getGroupId(),
				_portal.getClassNameId(AssetEntry.class.getName()), 0,
				_portal.getClassNameId(PortletDisplayTemplate.class.getName()),
				displayStyle,
				HashMapBuilder.put(
					LocaleUtil.getSiteDefault(), displayStyle
				).build(),
				null, DDMTemplateConstants.TEMPLATE_TYPE_DISPLAY, null,
				TemplateConstants.LANG_TYPE_FTL, defaultDDMTemplate, false,
				false, null, null,
				_createServiceContext(globalGroup.getGroupId()));
		}

		return ddmTemplate;
	}

	private ServiceContext _createServiceContext(long groupId)
		throws Exception {

		ServiceContext serviceContext = new ServiceContext();

		serviceContext.setAddGroupPermissions(true);
		serviceContext.setAddGuestPermissions(true);

		Locale locale = LocaleUtil.getSiteDefault();

		serviceContext.setLanguageId(LanguageUtil.getLanguageId(locale));

		serviceContext.setScopeGroupId(groupId);

		User user = _userLocalService.getUser(PrincipalThreadLocal.getUserId());

		serviceContext.setTimeZone(user.getTimeZone());
		serviceContext.setUserId(user.getUserId());

		return serviceContext;
	}

	private String _getAssetEntryXml(String className, String uuid) {
		StringBuilder sb = new StringBuilder(6);

		sb.append("<?xml version=\"1.0\"?><asset-entry>");
		sb.append("<asset-entry-type>");
		sb.append(className);
		sb.append("</asset-entry-type><asset-entry-uuid>");
		sb.append(uuid);
		sb.append("</asset-entry-uuid></asset-entry>");

		return sb.toString();
	}

	private String[] _getClassTypeIds(String liferay6ClassTypeIds) {
		if (Validator.isNull(liferay6ClassTypeIds)) {
			return new String[0];
		}

		String[] liferay6ClassTypeIdsArray = StringUtil.split(
			liferay6ClassTypeIds);
		String[] liferay7ClassTypeIdsArray = {};

		String[] structureIds6To7 =
			_liferay6JournalArticleConfiguration.structureIds6To7();

		for (String liferay6ClassType : liferay6ClassTypeIdsArray) {
			for (String structureId6To7 : structureIds6To7) {
				String[] split = StringUtil.split(
					structureId6To7, StringPool.AT);

				if ((split.length == 2) && split[0].equals(liferay6ClassType)) {
					liferay7ClassTypeIdsArray = ArrayUtil.append(
						liferay7ClassTypeIdsArray, split[1]);
				}
			}
		}

		return liferay7ClassTypeIdsArray;
	}

	private String[] _getLiferay7CategoryIds(String[] queryValues)
		throws Exception {

		String[] categoryIds = new String[0];

		for (String queryValue : queryValues) {
			_log.info("Source category Id: " + queryValue);

			CategoryMap categoryMap = _categoryMapLocalService.getCategoryMap(
				Long.valueOf(queryValue));

			if (categoryMap != null) {
				_log.info(
					"Dest category Id: " + categoryMap.getDesCategoryId());

				categoryIds = ArrayUtil.append(
					categoryIds,
					String.valueOf(categoryMap.getDesCategoryId()));
			}
			else {
				_log.warn("Category does not found for " + queryValue);
			}
		}

		return categoryIds;
	}

	private String _liferay7ClassNameId(String liferay6ClassName) {
		if (Validator.isNull(liferay6ClassName)) {
			return StringPool.BLANK;
		}

		long liferay7ClassNameId = ClassNameLocalServiceUtil.getClassNameId(
			liferay6ClassName);

		if (liferay7ClassNameId > 0) {
			return String.valueOf(liferay7ClassNameId);
		}

		return StringPool.BLANK;
	}

	private String[] _liferay7ClassNameIds(
		Map<Long, String> srcClassNameIdMap, String[] classNameIds) {

		if ((classNameIds == null) || (classNameIds.length == 0)) {
			return new String[0];
		}

		String[] liferay7ClassNameIds = new String[0];

		for (String classNameId : classNameIds) {
			String liferay6ClassName = srcClassNameIdMap.get(
				Long.valueOf(classNameId));

			long liferay7ClassNameId = ClassNameLocalServiceUtil.getClassNameId(
				liferay6ClassName);

			liferay7ClassNameIds = ArrayUtil.append(
				liferay7ClassNameIds, String.valueOf(liferay7ClassNameId));
		}

		return liferay7ClassNameIds;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		AssetPublisherPortletToWidget.class);

	@Reference
	private CategoryMapLocalService _categoryMapLocalService;

	@Reference
	private GroupLocalService _groupLocalService;

	private JournalMapLocalService _journalMapLocalService;

	@Reference
	private LayoutLocalService _layoutLocalService;

	private volatile Liferay6JournalArticleConfiguration
		_liferay6JournalArticleConfiguration;

	@Reference
	private Portal _portal;

	@Reference
	private UserLocalService _userLocalService;

}