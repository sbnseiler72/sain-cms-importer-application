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

package ir.sain.cmsimporter.liferay6.portlet;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.liferay.headless.delivery.dto.v1_0.FragmentViewport;
import com.liferay.headless.delivery.dto.v1_0.FragmentViewportStyle;
import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.layout.responsive.ViewportSize;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.PortletPreferences;
import com.liferay.portal.kernel.portlet.PortletPreferencesFactoryUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.PortletPreferencesLocalServiceUtil;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.ListUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PortletKeys;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.OrganizationMapLocalServiceUtil;

import java.io.IOException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * @author Nader Jafari
 */
public class BasePortletToWidgetMap {

	public Map<String, Object> getPortletTitle(String portletPreferences) {
		HashMap<String, Object> result = new HashMap<>();

		for (Locale curLocale : LanguageUtil.getAvailableLocales()) {
			String languageId = LocaleUtil.toLanguageId(curLocale);

			javax.portlet.PortletPreferences preferences =
				getPortletPreferences(portletPreferences);

			Object value = preferences.getValue(
				"portletSetupTitle_" + languageId, "");

			if (Validator.isNotNull(value)) {
				result.put(languageId, value);
			}
		}

		return result;
	}

	protected PageElement[] addTitlePageElement(
			String srcPortletPreferences, PageElement[] pageElements)
		throws IOException, JSONException {

		Map<String, Object> portletTitleMap = getPortletTitle(
			srcPortletPreferences);

		if (!portletTitleMap.isEmpty()) {
			return ArrayUtil.append(
				pageElements,
				getPortletTitleElementDefinition(portletTitleMap));
		}

		return pageElements;
	}

	protected String getBaseElementDefinition(
			String widgetName, String widgetId)
		throws IOException {

		Class<?> clazz = getClass();

		String widgetElement = StringUtil.read(
			clazz.getClassLoader(),
			_WIDGET_PATH + "/widget-base-page-element.json");

		return StringUtil.replace(
			widgetElement, "${", "}",
			HashMapBuilder.put(
				"WIDGET_INSTANCE_ID", widgetId
			).put(
				"WIDGET_NAME", widgetName
			).build());
	}

	protected String getDestLayoutURL(
			String friendlyURL, String desPortalDomain, long desGroupId)
		throws PortalException {

		return _getDestSiteURL(desPortalDomain, desGroupId) + friendlyURL;
	}

	protected long getDisplayStyleGroupId(long companyId, String srcGroupId) {
		if (Validator.isNull(srcGroupId)) {
			return 0;
		}

		OrganizationMap organizationMap =
			OrganizationMapLocalServiceUtil.getOrganizationMapBySrcGroupId(
				companyId, srcGroupId);

		if (organizationMap != null) {
			return organizationMap.getDesGroupId();
		}

		_log.error(
			"Destination Group does not found! source group id: " + srcGroupId);

		return 0;
	}

	protected FragmentViewport[] getFragmentViewPorts() {
		List<FragmentViewport> fragmentViewports = new ArrayList<>();

		FragmentViewport mobileLandscapeFragmentViewportStyle =
			_toFragmentViewportStyle(ViewportSize.MOBILE_LANDSCAPE);

		if (mobileLandscapeFragmentViewportStyle != null) {
			fragmentViewports.add(mobileLandscapeFragmentViewportStyle);
		}

		FragmentViewport portraitMobileFragmentViewportStyle =
			_toFragmentViewportStyle(ViewportSize.PORTRAIT_MOBILE);

		if (portraitMobileFragmentViewportStyle != null) {
			fragmentViewports.add(portraitMobileFragmentViewportStyle);
		}

		FragmentViewport tabletFragmentViewportStyle = _toFragmentViewportStyle(
			ViewportSize.TABLET);

		if (tabletFragmentViewportStyle != null) {
			fragmentViewports.add(tabletFragmentViewportStyle);
		}

		if (ListUtil.isEmpty(fragmentViewports)) {
			return null;
		}

		return fragmentViewports.toArray(new FragmentViewport[0]);
	}

	protected String getInstanceId(String srcPortletId) {
		String[] portletId = StringUtil.split(srcPortletId, "_INSTANCE_");

		if (portletId.length == 2) {
			return portletId[1];
		}

		return StringPool.BLANK;
	}

	protected javax.portlet.PortletPreferences getPortletPreferences(
		String portletPreferences) {

		return PortletPreferencesFactoryUtil.fromDefaultXML(portletPreferences);
	}

	protected javax.portlet.PortletPreferences getPortletPreferences(
		String portletId, Layout layout) {

		PortletPreferences portletPreferences =
			PortletPreferencesLocalServiceUtil.fetchPortletPreferences(
				PortletKeys.PREFS_OWNER_ID_DEFAULT,
				PortletKeys.PREFS_OWNER_TYPE_LAYOUT, layout.getPlid(),
				portletId);

		return PortletPreferencesFactoryUtil.fromDefaultXML(
			portletPreferences.getPreferences());
	}

	protected PageElement getPortletTitleElementDefinition(
			Map<String, Object> portletTitleMap)
		throws IOException, JSONException {

		return _objectMapper.readValue(
			_getPortletTitleElementDefinition(portletTitleMap),
			PageElement.class);
	}

	private JSONObject _createBaseFragmentFieldJSONObject(
		Map<String, Object> valueMap, String fieldName) {

		JSONObject valueJSONObject = JSONFactoryUtil.createJSONObject();

		if (valueMap.isEmpty()) {
			return null;
		}

		for (Map.Entry<String, Object> entry : valueMap.entrySet()) {
			valueJSONObject.put(entry.getKey(), entry.getValue());
		}

		//        return JSONUtil.put("value_i18n",
		//                valueJSONObject
		//        );

		//        JSONArray jsonArray = JSONFactoryUtil.createJSONArray();

		return JSONUtil.put(
			"value",
			JSONUtil.put("text", JSONUtil.put("value_i18n", valueJSONObject))
		).put(
			"id", fieldName
		);
	}

	private String _getDestSiteURL(String desPortalDomain, long desGroupId)
		throws PortalException {

		Group group = GroupLocalServiceUtil.getGroup(desGroupId);

		return "http://" + desPortalDomain + "/web" + group.getFriendlyURL();
	}

	private String _getPortletTitleElementDefinition(
			Map<String, Object> portletTitleMap)
		throws IOException, JSONException {

		Class<?> clazz = getClass();

		String widgetElement = StringUtil.read(
			clazz.getClassLoader(), _FRAGMENT_PATH + "/heading-fragment.json");

		JSONObject baseFragmentFieldJSONObject =
			_createBaseFragmentFieldJSONObject(portletTitleMap, "element-text");

		if (baseFragmentFieldJSONObject == null) {
			return null;
		}

		String content = StringUtil.replace(
			widgetElement, "${", "}",
			HashMapBuilder.put(
				"HEADING_LEVEL", "h3"
			).build());

		JSONObject jsonObject = JSONFactoryUtil.createJSONObject(content);

		jsonObject.getJSONObject(
			"definition"
		).getJSONArray(
			"fragmentFields"
		).put(
			baseFragmentFieldJSONObject
		);

		return jsonObject.toString();
	}

	private FragmentViewport _toFragmentViewportStyle(
		ViewportSize viewportSize) {

		return new FragmentViewport() {
			{
				setId(viewportSize.getViewportSizeId());
				setFragmentViewportStyle(
					() -> new FragmentViewportStyle() {
						{
							marginBottom = "0";
							marginLeft = "0";
							marginRight = "0";
							marginTop = "0";
							paddingBottom = "0";
							paddingLeft = "0";
							paddingRight = "0";
							paddingTop = "0";
						}
					});
			}
		};
	}

	private static final String _FRAGMENT_PATH =
		"ir/sain/cmsimporter/internal/liferay6/dependencies/fragment";

	private static final String _WIDGET_PATH =
		"ir/sain/cmsimporter/internal/liferay6/dependencies/widget";

	private static final Log _log = LogFactoryUtil.getLog(
		BasePortletToWidgetMap.class);

	private static final ObjectMapper _objectMapper = new ObjectMapper();

}