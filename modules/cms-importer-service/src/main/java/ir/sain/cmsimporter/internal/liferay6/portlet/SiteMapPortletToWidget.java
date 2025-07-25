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

import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.headless.delivery.dto.v1_0.PageWidgetInstanceDefinition;
import com.liferay.headless.delivery.dto.v1_0.WidgetInstance;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.util.ArrayUtil;

import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.LayoutMapLocalService;

import java.io.IOException;

import java.sql.SQLException;

import java.util.HashMap;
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
	property = "liferay6.portlet.key=" + SiteMapPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class SiteMapPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY = "85";

	public static final String WIDGET_KEY =
		"com_liferay_site_navigation_site_map_web_portlet_" +
			"SiteNavigationSiteMapPortlet";

	@Override
	public PageElement[] getElementDefinition(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap, Locale locale,
			StringBuffer logBuffer)
		throws ClassNotFoundException, IOException, JSONException,
			   SQLException {

		PageElement[] pageElements = {};

		if (_liferay6Configuration.enablePortletTitle()) {
			pageElements = addTitlePageElement(
				srcPortletPreferences, pageElements, locale);
		}

		PortletPreferences portletPreferences = getPortletPreferences(
			srcPortletPreferences);

		String rootLayoutUuid = portletPreferences.getValue(
			"rootLayoutUuid", "");

		String showHiddenPages = portletPreferences.getValue(
			"showHiddenPages", "false");

		_log.info("Root Layout UUID: " + rootLayoutUuid);
		_log.info("Show hidden pages: " + showHiddenPages);

		HashMap<String, Object> srcLayout = liferay6Finder.findLayout(
			sourceCompanyId, organizationMap.getSrcGroupId(), rootLayoutUuid);

		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create("Widget"));

		WidgetInstance widgetInstance = new WidgetInstance();

		widgetInstance.setWidgetName(WIDGET_KEY);

		widgetInstance.setWidgetInstanceId(getInstanceId(srcPortletId));

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put(
			"displayDepth", portletPreferences.getValue("displayDepth", "0"));

		widgetConfig.put("showHiddenPages", showHiddenPages);

		widgetConfig.put(
			"displayStyleGroupId",
			String.valueOf(organizationMap.getDesGroupId()));

		if (srcLayout != null) {
			long srcLayoutGroupId = (long)srcLayout.get("groupid");

			long plid = (long)srcLayout.get("plid");

			try {
				LayoutMap layoutMap1 = _layoutMapLocalService.getLayoutMap(
					String.valueOf(srcLayoutGroupId), plid);

				Layout layout = _layoutLocalService.getLayout(
					layoutMap1.getDesLayoutId());

				widgetConfig.put("rootLayoutUuid", layout.getUuid());
			}
			catch (Exception exception) {
				_log.error("Unable to find root layout UUID");
				_log.error(exception.getMessage());
			}
		}
		else {
			_log.error(
				"Layout was not found for layout uuid: " + rootLayoutUuid);
		}

		widgetInstance.setWidgetConfig(widgetConfig);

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
		liferay6Finder = liferay6FinderUtils.getFinder();
	}

	protected Liferay6Finder liferay6Finder;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private static final Log _log = LogFactoryUtil.getLog(
		SiteMapPortletToWidget.class);

	@Reference
	private LayoutLocalService _layoutLocalService;

	@Reference
	private LayoutMapLocalService _layoutMapLocalService;

	private volatile Liferay6Configuration _liferay6Configuration;
	private volatile Liferay6JournalArticleConfiguration
		_liferay6JournalArticleConfiguration;

}