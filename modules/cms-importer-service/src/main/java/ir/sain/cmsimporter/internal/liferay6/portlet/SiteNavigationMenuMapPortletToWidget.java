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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.service.GroupLocalService;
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
	property = "liferay6.portlet.key=" + SiteNavigationMenuMapPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class SiteNavigationMenuMapPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY = "71";

	public static final String WIDGET_KEY =
		"com_liferay_site_navigation_menu_web_portlet_" +
			"SiteNavigationMenuPortlet";

	@Override
	public PageElement[] getElementDefinition(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap, Locale locale,
			StringBuffer logBuffer)
		throws ClassNotFoundException, IOException, PortalException,
			   SQLException {

		PortletPreferences portletPreferences = getPortletPreferences(
			srcPortletPreferences);

		PageElement[] pageElements = {};

		if (_liferay6Configuration.enablePortletTitle()) {
			pageElements = addTitlePageElement(
				srcPortletPreferences, pageElements, locale);
		}

		Group globalGroup = _groupLocalService.getCompanyGroup(
			organizationMap.getCompanyId());

		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create("Widget"));

		String liferay6DisplayStyle = portletPreferences.getValue(
			"displayStyle", "");

		String rootMenuItemType = "relative";
		String rootMenuItemLevel = "1";
		String displayDepth = "1";

		switch (liferay6DisplayStyle) {
			case "from-level-1":
			case "from-level-1-with-title":
			case "from-level-1-to-all-sublevels":

				rootMenuItemType = "absolute";
				rootMenuItemLevel = "1";

				break;
			case "from-level-2-with-title":
				rootMenuItemType = "absolute";
				rootMenuItemLevel = "2";

				break;
			case "from-level-0":
				rootMenuItemType = "absolute";
				rootMenuItemLevel = "0";

				break;
		}

		if (liferay6DisplayStyle.equals("from-level-1-to-all-sublevels")) {
			displayDepth = "0";
		}

		WidgetInstance widgetInstance = new WidgetInstance();

		widgetInstance.setWidgetName(WIDGET_KEY);

		widgetInstance.setWidgetInstanceId(getInstanceId(srcPortletId));

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put("rootMenuItemType", rootMenuItemType);

		widgetConfig.put("rootMenuItemLevel", rootMenuItemLevel);

		widgetConfig.put("displayDepth", displayDepth);

		widgetConfig.put("displayStyle", "ddmTemplate_LIST-MENU-FTL");

		widgetConfig.put(
			"displayStyleGroupId", String.valueOf(globalGroup.getGroupId()));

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
		SiteNavigationMenuMapPortletToWidget.class);

	@Reference
	private GroupLocalService _groupLocalService;

	@Reference
	private LayoutLocalService _layoutLocalService;

	@Reference
	private LayoutMapLocalService _layoutMapLocalService;

	private volatile Liferay6Configuration _liferay6Configuration;
	private volatile Liferay6JournalArticleConfiguration
		_liferay6JournalArticleConfiguration;

}