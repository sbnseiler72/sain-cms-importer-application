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
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.util.ArrayUtil;

import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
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

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = "liferay6.portlet.key=" + DepartmentInformationPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class DepartmentInformationPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY =
		"eduselectdisplay_WAR_edumanagerportlet";

	public static final String WIDGET_KEY =
		"ir_sain_university_people_DepartmentInformationPortlet";

	@Override
	public PageElement[] getElementDefinition(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap, Locale locale)
		throws ClassNotFoundException, IOException, JSONException,
			   SQLException {

		PageElement[] pageElements = addTitlePageElement(
			srcPortletPreferences, new PageElement[0], locale);

		PortletPreferences portletPreferences = getPortletPreferences(
			srcPortletPreferences);

		String eduSelectInfo = portletPreferences.getValue("eduSelectInfo", "");

		String labratoryId = portletPreferences.getValue("labratoryId", "");

		String collegeSubgroupId = portletPreferences.getValue(
			"collegeSubGroupId", "");

		_log.info("Edu Select Info: " + eduSelectInfo);
		_log.info("Edu Select labratoryId: " + labratoryId);
		_log.info("Edu Select collegeSubGroupId: " + collegeSubgroupId);

		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create("Widget"));

		WidgetInstance widgetInstance = new WidgetInstance();

		widgetInstance.setWidgetName(WIDGET_KEY);

		widgetInstance.setWidgetInstanceId(getInstanceId(srcPortletId));

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put("displayfield", eduSelectInfo);
		widgetConfig.put("laboratory", labratoryId);
		widgetConfig.put("uniProgramId", collegeSubgroupId);

		widgetConfig.put(
			"displayStyleGroupId",
			String.valueOf(organizationMap.getDesGroupId()));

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
		Map<Long, String> srcClassNameIdMap, long portletPreferencesId) {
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
		DepartmentInformationPortletToWidget.class);

	@Reference
	private LayoutLocalService _layoutLocalService;

	@Reference
	private LayoutMapLocalService _layoutMapLocalService;

}