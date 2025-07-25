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
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalServiceUtil;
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
	property = "liferay6.portlet.key=" + ImageGalleryPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class ImageGalleryPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY = "31";

	public static final String WIDGET_KEY =
		"com_liferay_document_library_web_portlet_IGDisplayPortlet";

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

		String rootFolderId = portletPreferences.getValue("rootFolderId", "");

		_log.info("IGDisplay Root Folder Id: " + rootFolderId);

		String destRootFolderId = "";

		if (Validator.isNotNull(rootFolderId)) {
			DocumentMap documentMap =
				DocumentMapLocalServiceUtil.fetchFolderDocumentMaps(
					organizationMap.getSrcGroupId(), rootFolderId);

			if (documentMap != null) {
				destRootFolderId = String.valueOf(documentMap.getDesFolderId());
			}
		}

		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create("Widget"));

		WidgetInstance widgetInstance = new WidgetInstance();

		widgetInstance.setWidgetName(WIDGET_KEY);

		widgetInstance.setWidgetInstanceId(getInstanceId(srcPortletId));

		Map<String, Object> widgetConfig = new HashMap<>();

		widgetConfig.put("rootFolderId", destRootFolderId);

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
		ImageGalleryPortletToWidget.class);

	@Reference
	private LayoutLocalService _layoutLocalService;

	@Reference
	private LayoutMapLocalService _layoutMapLocalService;

	private volatile Liferay6Configuration _liferay6Configuration;
	private volatile Liferay6JournalArticleConfiguration
		_liferay6JournalArticleConfiguration;

}