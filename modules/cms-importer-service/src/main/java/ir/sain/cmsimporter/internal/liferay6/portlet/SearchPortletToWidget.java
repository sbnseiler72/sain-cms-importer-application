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

import com.liferay.headless.delivery.dto.v1_0.ColumnViewport;
import com.liferay.headless.delivery.dto.v1_0.ColumnViewportDefinition;
import com.liferay.headless.delivery.dto.v1_0.FragmentImage;
import com.liferay.headless.delivery.dto.v1_0.FragmentStyle;
import com.liferay.headless.delivery.dto.v1_0.PageColumnDefinition;
import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.headless.delivery.dto.v1_0.PageRowDefinition;
import com.liferay.headless.delivery.dto.v1_0.PageSectionDefinition;
import com.liferay.headless.delivery.dto.v1_0.PageWidgetInstanceDefinition;
import com.liferay.headless.delivery.dto.v1_0.RowViewport;
import com.liferay.headless.delivery.dto.v1_0.RowViewportDefinition;
import com.liferay.headless.delivery.dto.v1_0.WidgetInstance;
import com.liferay.layout.responsive.ViewportSize;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;

import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;

import java.io.IOException;

import java.util.ArrayList;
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
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration"
	},
	immediate = true,
	property = "liferay6.portlet.key=" + SearchPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class SearchPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY = "3";

	//	public static final String WIDGET_KEY =
	//		"com_liferay_site_navigation_site_map_web_portlet_" +
	//			"SiteNavigationSiteMapPortlet";

	@Override
	public PageElement[] getElementDefinition(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap, Locale locale,
			StringBuffer logBuffer)
		throws IOException, PortalException {

		PageElement[] pageElements = {};

		if (_liferay6Configuration.enablePortletTitle()) {
			pageElements = addTitlePageElement(
				srcPortletPreferences, pageElements, locale);
		}

		PortletPreferences portletPreferences = getPortletPreferences(
			srcPortletPreferences);

		pageElements = ArrayUtil.append(
			pageElements, _getSearchBarPageElement(srcPortletId));
		pageElements = ArrayUtil.append(
			pageElements,
			_getRootPage(
				new PageElement[] {
					_getSortPortletPageElement(srcPortletId),
					_getTypeFacetPortletPageElement(srcPortletId),
					_getCustomFilterPortletPageElement(
						srcPortletId, portletPreferences),
					_getSearchOptionsPortletPageElement(srcPortletId)
				},
				new PageElement[] {_getSearchResultPageElement(srcPortletId)}));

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
		return StringPool.BLANK;
	}

	@Override
	public void postConvert(
		String srcPortletId, String srcPortletPreferences, long sourceCompanyId,
		LayoutMap layoutMap, OrganizationMap organizationMap,
		Map<Long, String> srcClassNameIdMap, long portletPreferencesId,
		StringBuffer logBuffer) {
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		_liferay6JournalArticleConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6JournalArticleConfiguration.class, properties);
		_liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
	}

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private ColumnViewport[] _getColumnViewports() {
		List<ColumnViewport> rowViewports = new ArrayList<ColumnViewport>() {
			{
				add(_toColumnViewport(ViewportSize.MOBILE_LANDSCAPE));
				add(_toColumnViewport(ViewportSize.PORTRAIT_MOBILE));
				add(_toColumnViewport(ViewportSize.TABLET));
			}
		};

		return rowViewports.toArray(new ColumnViewport[0]);
	}

	private PageElement _getCustomFilterPortletPageElement(
			String srcPortletId, PortletPreferences portletPreferences)
		throws PortalException {

		PageElement pageElement = new PageElement();

		String liferay6CategoryIdsString = portletPreferences.getValue(
			"defaultCategoryIds", "");

		String[] liferay6CategoryIds = StringUtil.split(
			liferay6CategoryIdsString);

		WidgetInstance widgetInstance = _getWidgetInstance(
			srcPortletId, pageElement,
			"com_liferay_portal_search_web_internal_custom_filter" +
				"_portlet_CustomFilterPortlet");

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put("filterQueryType", "query_string");
		widgetConfig.put(
			"filterValue",
			_getSearchFilterValue(
				"assetCategoryIds",
				_getLiferay7CategoryIds(liferay6CategoryIds), "OR"));
		widgetConfig.put("invisible", "true");

		widgetInstance.setWidgetConfig(widgetConfig);

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		return pageElement;
	}

	private String[] _getLiferay7CategoryIds(String[] liferay6CategoryIds)
		throws PortalException {

		String[] categoryIds = {};

		for (String queryValue : liferay6CategoryIds) {
			CategoryMap categoryMap = _categoryMapLocalService.getCategoryMap(
				GetterUtil.getLong(queryValue));

			if (categoryMap != null) {
				categoryIds = ArrayUtil.append(
					categoryIds,
					String.valueOf(categoryMap.getDesCategoryId()));
			}
		}

		return categoryIds;
	}

	private PageElement _getPageElement(String type) {
		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create(type));

		FragmentStyle fragmentStyle = new FragmentStyle();

		fragmentStyle.setBackgroundFragmentImage(new FragmentImage());

		return pageElement;
	}

	private PageElement _getRootPage(
		PageElement[] column1PageElements, PageElement[] column2PageElements) {

		PageSectionDefinition pageSectionDefinition =
			new PageSectionDefinition();

		pageSectionDefinition.setFragmentViewports(this::getFragmentViewPorts);

		PageRowDefinition pageRowDefinition = new PageRowDefinition();

		pageRowDefinition.setGutters(true);
		pageRowDefinition.setReverseOrder(false);
		pageRowDefinition.setModulesPerRow(2);
		pageRowDefinition.setNumberOfColumns(2);
		pageRowDefinition.setFragmentViewports(this::getFragmentViewPorts);
		pageRowDefinition.setRowViewports(
			() -> {
				List<RowViewport> rowViewports = new ArrayList<RowViewport>() {
					{
						add(_toRowViewport(ViewportSize.MOBILE_LANDSCAPE));
						add(_toRowViewport(ViewportSize.PORTRAIT_MOBILE));
						add(_toRowViewport(ViewportSize.TABLET));
					}
				};

				return rowViewports.toArray(new RowViewport[0]);
			});

		PageColumnDefinition pageColumnDefinition1 = new PageColumnDefinition();

		pageColumnDefinition1.setSize(3);

		pageColumnDefinition1.setColumnViewports(this::_getColumnViewports);

		PageColumnDefinition pageColumnDefinition2 = new PageColumnDefinition();

		pageColumnDefinition2.setSize(9);
		pageColumnDefinition2.setColumnViewports(this::_getColumnViewports);

		PageElement section = _getPageElement("Section");

		section.setDefinition(pageSectionDefinition);

		PageElement row = _getPageElement("Row");

		row.setDefinition(pageRowDefinition);

		PageElement column1 = _getPageElement("Column");

		column1.setDefinition(pageColumnDefinition1);
		column1.setPageElements(column1PageElements);

		PageElement column2 = _getPageElement("Column");

		column2.setDefinition(pageColumnDefinition2);
		column2.setPageElements(column2PageElements);

		row.setPageElements(new PageElement[] {column1, column2});

		section.setPageElements(new PageElement[] {row});

		return section;
	}

	private PageElement _getSearchBarPageElement(String srcPortletId) {
		PageElement pageElement = new PageElement();

		WidgetInstance widgetInstance = _getWidgetInstance(
			srcPortletId, pageElement,
			"com_liferay_portal_search_web_search_bar" +
				"_portlet_SearchBarPortlet");

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetInstance.setWidgetConfig(widgetConfig);

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		return pageElement;
	}

	private String _getSearchFilterValue(
		String key, String[] values, String operator) {

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < values.length; i++) {
			String value = values[i];

			sb.append(key);
			sb.append(StringPool.COLON);
			sb.append(value);

			if (i < (values.length - 1)) {
				sb.append(StringPool.SPACE);
				sb.append(operator);
				sb.append(StringPool.SPACE);
			}
		}

		if (sb != null) {
			return StringPool.OPEN_PARENTHESIS + sb +
				StringPool.CLOSE_PARENTHESIS;
		}

		return StringPool.BLANK;
	}

	private PageElement _getSearchOptionsPortletPageElement(
		String srcPortletId) {

		PageElement pageElement = new PageElement();

		WidgetInstance widgetInstance = _getWidgetInstance(
			srcPortletId, pageElement,
			"com_liferay_portal_search_web_search_options" +
				"_portlet_SearchOptionsPortlet");

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put("allowEmptySearches", "true");

		widgetInstance.setWidgetConfig(widgetConfig);

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		return pageElement;
	}

	private PageElement _getSearchResultPageElement(String srcPortletId) {
		PageElement pageElement = new PageElement();

		WidgetInstance widgetInstance = _getWidgetInstance(
			srcPortletId, pageElement,
			"com_liferay_portal_search_web_search" +
				"_results_portlet_SearchResultsPortlet");

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetInstance.setWidgetConfig(widgetConfig);

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		return pageElement;
	}

	private PageElement _getSortPortletPageElement(String srcPortletId) {
		PageElement pageElement = new PageElement();

		WidgetInstance widgetInstance = _getWidgetInstance(
			srcPortletId, pageElement,
			"com_liferay_portal_search_web_internal_sort_portlet_SortPortlet");

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetInstance.setWidgetConfig(widgetConfig);

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		return pageElement;
	}

	private PageElement _getTypeFacetPortletPageElement(String srcPortletId) {
		PageElement pageElement = new PageElement();

		WidgetInstance widgetInstance = _getWidgetInstance(
			srcPortletId, pageElement,
			"com_liferay_portal_search_web_" +
				"type_facet_portlet_TypeFacetPortlet");

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put(
			"assetTypes", "com.liferay.journal.model.JournalArticle");

		widgetInstance.setWidgetConfig(widgetConfig);

		PageWidgetInstanceDefinition pageWidgetInstanceDefinition =
			new PageWidgetInstanceDefinition();

		pageWidgetInstanceDefinition.setWidgetInstance(widgetInstance);

		pageElement.setDefinition(pageWidgetInstanceDefinition);

		return pageElement;
	}

	private WidgetInstance _getWidgetInstance(
		String srcPortletId, PageElement pageElement, String widgetKey) {

		pageElement.setType(PageElement.Type.create("Widget"));

		WidgetInstance widgetInstance = new WidgetInstance();

		widgetInstance.setWidgetName(widgetKey);

		widgetInstance.setWidgetInstanceId(getInstanceId(srcPortletId));

		return widgetInstance;
	}

	private ColumnViewport _toColumnViewport(ViewportSize viewportSize) {
		return new ColumnViewport() {
			{
				columnViewportDefinition = new ColumnViewportDefinition();
				id = viewportSize.getViewportSizeId();
			}
		};
	}

	private RowViewport _toRowViewport(ViewportSize viewportSize) {
		return new RowViewport() {
			{
				id = viewportSize.getViewportSizeId();
				rowViewportDefinition = new RowViewportDefinition();
			}
		};
	}

	private static final Log _log = LogFactoryUtil.getLog(
		SearchPortletToWidget.class);

	@Reference
	private CategoryMapLocalService _categoryMapLocalService;

	private volatile Liferay6Configuration _liferay6Configuration;
	private volatile Liferay6JournalArticleConfiguration
		_liferay6JournalArticleConfiguration;

}