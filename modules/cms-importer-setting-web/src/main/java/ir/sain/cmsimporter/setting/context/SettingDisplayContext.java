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

package ir.sain.cmsimporter.setting.context;

import com.liferay.frontend.taglib.clay.servlet.taglib.util.NavigationItem;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.ResourceBundleUtil;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

/**
 * @author Nader Jafari
 */
public class SettingDisplayContext {

	public SettingDisplayContext(
		RenderResponse renderResponse, RenderRequest renderRequest,
		SourceOrganizationServiceRegistry sourceOrganizationServiceRegistry,
		String currentNav) {

		_renderResponse = renderResponse;
		_renderRequest = renderRequest;
		_sourceOrganizationServiceRegistry = sourceOrganizationServiceRegistry;
		_currentNav = currentNav;
	}

	public String[] getAllCMSTypes() {
		Map<String, SourceOrganizationService> sourceOrganizationMap =
			_sourceOrganizationServiceRegistry.getSourceOrganizationServices();

		if ((sourceOrganizationMap != null) ||
			!sourceOrganizationMap.isEmpty()) {

			return ArrayUtil.toStringArray(sourceOrganizationMap.keySet());
		}

		return null;
	}

	public List<NavigationItem> getNavigationItems() throws PortalException {
		if (_navigationItems != null) {
			return _navigationItems;
		}

		_navigationItems = new ArrayList<>();

		boolean persianDatabaseActive = false;
		boolean englishDatabaseActive = false;
		boolean webPartActive = false;
		boolean newsActive = false;
		boolean mainActive = false;
		boolean imageGalleryActive = false;
		boolean documentActive = false;
		boolean currentDatabaseActive = false;
		boolean organizations = false;
		boolean selectStructure = false;

		switch (_currentNav) {
			case "main":
				mainActive = true;

				break;
			case "news":
				newsActive = true;

				break;
			case "web-part":
				webPartActive = true;

				break;
			case "persian-database":
				persianDatabaseActive = true;

				break;
			case "image-gallery":
				imageGalleryActive = true;

				break;
			case "document":
				documentActive = true;

				break;
			case "english-database":
				englishDatabaseActive = true;

				break;
			case "organizations":
				organizations = true;

				break;
			case "select-structure":
				selectStructure = true;

				break;
			default:
				currentDatabaseActive = true;
		}

		PortletURL portletURL = _renderResponse.createRenderURL();

		portletURL.setParameter("mvcRenderCommandName", "editMainSetting");

		NavigationItem navigationItemMain = _buildNavigationItem(
			mainActive, portletURL.toString(), "main");

		_navigationItems.add(navigationItemMain);

		PortletURL portletURL2 = _renderResponse.createRenderURL();

		portletURL2.setParameter("mvcRenderCommandName", "editNewsSetting");

		NavigationItem navigationItemNews = _buildNavigationItem(
			newsActive, portletURL2.toString(), "news");

		_navigationItems.add(navigationItemNews);

		PortletURL portletURL1 = _renderResponse.createRenderURL();

		portletURL1.setParameter("mvcRenderCommandName", "editWebPartSetting");

		NavigationItem navigationItemBankWebPart = _buildNavigationItem(
			webPartActive, portletURL1.toString(), "web-part");

		_navigationItems.add(navigationItemBankWebPart);

		PortletURL portletURL3 = _renderResponse.createRenderURL();

		portletURL3.setParameter(
			"mvcRenderCommandName", "editEnglishDatabaseSetting");

		NavigationItem navigationItemEnglishDatabase = _buildNavigationItem(
			englishDatabaseActive, portletURL3.toString(), "english-database");

		_navigationItems.add(navigationItemEnglishDatabase);

		PortletURL portletURL4 = _renderResponse.createRenderURL();

		portletURL4.setParameter(
			"mvcRenderCommandName", "editImageGallerySetting");

		NavigationItem navigationItemImageGallery = _buildNavigationItem(
			imageGalleryActive, portletURL4.toString(), "image-gallery");

		_navigationItems.add(navigationItemImageGallery);

		PortletURL portletURL5 = _renderResponse.createRenderURL();

		portletURL5.setParameter("mvcRenderCommandName", "editDocumentSetting");

		NavigationItem navigationItemDocument = _buildNavigationItem(
			documentActive, portletURL5.toString(), "document");

		_navigationItems.add(navigationItemDocument);

		PortletURL portletURL6 = _renderResponse.createRenderURL();

		portletURL6.setParameter(
			"mvcRenderCommandName", "editCurrentDatabaseSetting");

		NavigationItem navigationItemCurrentDatabase = _buildNavigationItem(
			currentDatabaseActive, portletURL6.toString(), "current-database");

		_navigationItems.add(navigationItemCurrentDatabase);

		PortletURL portletURL7 = _renderResponse.createRenderURL();

		portletURL7.setParameter("mvcRenderCommandName", "editOrganizations");

		NavigationItem navigationItemOrganizations = _buildNavigationItem(
			organizations, portletURL7.toString(), "organizations");

		_navigationItems.add(navigationItemOrganizations);

		PortletURL portletURL8 = _renderResponse.createRenderURL();

		portletURL8.setParameter(
			"mvcRenderCommandName", "editPersianDatabaseSetting");

		NavigationItem navigationItemPersianDatabase = _buildNavigationItem(
			persianDatabaseActive, portletURL8.toString(), "persian-database");

		_navigationItems.add(navigationItemPersianDatabase);

		PortletURL portletURL9 = _renderResponse.createRenderURL();

		portletURL9.setParameter(
			"mvcRenderCommandName", "editSelectStructureSetting");

		NavigationItem navigationItemSelectStructure = _buildNavigationItem(
			selectStructure, portletURL9.toString(), "select-structure");

		_navigationItems.add(navigationItemSelectStructure);

		return _navigationItems;
	}

	private NavigationItem _buildNavigationItem(
		boolean active, String href, String label) {

		NavigationItem navigationItem = new NavigationItem();

		navigationItem.setActive(active);
		navigationItem.setHref(href);
		navigationItem.setLabel(_translate(label));

		return navigationItem;
	}

	private String _translate(String from) {
		ThemeDisplay themeDisplay = (ThemeDisplay)_renderRequest.getAttribute(
			WebKeys.THEME_DISPLAY);

		ResourceBundle resourceBundle = ResourceBundleUtil.getBundle(
			"content.Language", themeDisplay.getLocale(), getClass());

		return LanguageUtil.get(resourceBundle, from);
	}

	private final String _currentNav;
	private List<NavigationItem> _navigationItems;
	private final RenderRequest _renderRequest;
	private final RenderResponse _renderResponse;
	private final SourceOrganizationServiceRegistry
		_sourceOrganizationServiceRegistry;

}