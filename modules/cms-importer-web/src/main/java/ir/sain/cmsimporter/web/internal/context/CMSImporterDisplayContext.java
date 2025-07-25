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

package ir.sain.cmsimporter.web.internal.context;

import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.frontend.taglib.clay.servlet.taglib.util.NavigationItem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.search.EmptyOnClickRowChecker;
import com.liferay.portal.kernel.dao.search.SearchContainer;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.portlet.LiferayPortletResponse;
import com.liferay.portal.kernel.portlet.PortalPreferences;
import com.liferay.portal.kernel.portlet.PortletPreferencesFactoryUtil;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.ResourceBundleUtil;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.model.StructureMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.service.StructureMapLocalServiceUtil;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.web.internal.context.util.CMSImporterRequestHelper;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import javax.servlet.http.HttpServletRequest;

/**
 * @author Alessio Antonio Rendina
 * @author Andrea Di Giorgi
 */
public class CMSImporterDisplayContext {

	public CMSImporterDisplayContext(
		ConvertProcessUtils convertProcessUtils,
		OrganizationService organizationService,
		SourceOrganizationServiceRegistry sourceOrganizationServiceRegistry,
		OrganizationMapLocalService organizationMapLocalService,
		DLAppLocalService dlAppLocalService,
		DocumentMapLocalService documentMapLocalService,
		ConvertSettingLocalService convertSettingLocalService,
		SBUFinderUtils sbuFinderUtils, HttpServletRequest httpServletRequest,
		RenderRequest renderRequest, RenderResponse renderResponse,
		String currentNav) {

		_convertProcessUtils = convertProcessUtils;
		_organizationService = organizationService;
		_sourceOrganizationServiceRegistry = sourceOrganizationServiceRegistry;
		_organizationMapLocalService = organizationMapLocalService;
		_dlAppLocalService = dlAppLocalService;
		_convertSettingLocalService = convertSettingLocalService;
		_sbuFinderUtils = sbuFinderUtils;
		_renderRequest = renderRequest;
		_renderResponse = renderResponse;
		_currentNav = currentNav;

		_docDocumentMapLocalService = documentMapLocalService;

		String cmsType = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CMS_SETTING,
			ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

		_sourceOrganizationService =
			_sourceOrganizationServiceRegistry.getSourceOrganizationService(
				cmsType);

		_sbuFinder = _sbuFinderUtils.getFinder();

		_cmsImporterRequestHelper = new CMSImporterRequestHelper(
			httpServletRequest);

		_portalPreferences = PortletPreferencesFactoryUtil.getPortalPreferences(
			httpServletRequest);
	}

	public String[] getAllConvertProcessesKey() {
		String cmsType = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CMS_SETTING,
			ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

		Map<String, ConvertProcess> convertProcessMap =
			_convertProcessUtils.getConvertProcesses(cmsType);

		String[] results = new String[0];

		if ((convertProcessMap != null) && !convertProcessMap.isEmpty()) {
			Set<String> keySet = convertProcessMap.keySet();

			results = keySet.toArray(new String[0]);
		}

		return results;
	}

	public List<OrganizationMap> getAllOrganizationMaps() {
		return _organizationMapLocalService.getOrganizationMaps(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS);
	}

	public List<SourceOrganization> getAllSourceOrganizations() {
		List<SourceOrganization> sourceOrganizationList = null;

		try {
			sourceOrganizationList =
				_sourceOrganizationService.getAllSrcOrganizations();
		}
		catch (SQLException sqlException) {
			sqlException.printStackTrace();
		}
		catch (ClassNotFoundException classNotFoundException) {
			classNotFoundException.printStackTrace();
		}

		return sourceOrganizationList;
	}

	public ConvertProcess getConvertProcessesKey(String key) {
		String cmsType = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CMS_SETTING,
			ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

		return _convertProcessUtils.getConvertProcess(cmsType, key);
	}

	public ConvertProcess getConvertProcessesKey(
		String sourceOrganizationKey, String key) {

		return _convertProcessUtils.getConvertProcess(
			sourceOrganizationKey, key);
	}

	public List<DocumentMap> getDocumentMaps(
			String srcGroupId, long desParentFolderId, int type, int start,
			int end)
		throws PortalException {

		return _docDocumentMapLocalService.getDocumentMaps(
			srcGroupId, desParentFolderId, type, start, end);
	}

	public List<NavigationItem> getNavigationItems() throws PortalException {
		if (_navigationItems != null) {
			return _navigationItems;
		}

		_navigationItems = new ArrayList<>();

		PortletURL portletURL1 = _renderResponse.createRenderURL();

		NavigationItem navigationItemPersianDatabase = _buildNavigationItem(
			_currentNav.equals("main"), portletURL1.toString(), "main");

		_navigationItems.add(navigationItemPersianDatabase);

		PortletURL portletURL2 = _renderResponse.createRenderURL();

		portletURL2.setParameter("mvcRenderCommandName", "/structure-map");

		NavigationItem navigationItemBankWebPart = _buildNavigationItem(
			_currentNav.equals("structure-map"), portletURL2.toString(),
			"structure-map");

		_navigationItems.add(navigationItemBankWebPart);

		return _navigationItems;
	}

	public OrganizationMap getOrganizationMap() throws PortalException {
		long organizationMapId = ParamUtil.getLong(
			_cmsImporterRequestHelper.getRequest(), "organizationMapId");

		return _organizationMapLocalService.getOrganizationMap(
			organizationMapId);
	}

	public String getOrganizationName(OrganizationMap organizationMap)
		throws PortalException {

		Organization organization = _organizationService.getOrganization(
			organizationMap.getDesOrganizationId());

		return organization.getName();
	}

	public PortletURL getPortletURL() {
		LiferayPortletResponse liferayPortletResponse =
			_cmsImporterRequestHelper.getLiferayPortletResponse();

		return liferayPortletResponse.createRenderURL();
	}

	public SearchContainer<OrganizationMap> getSearchContainer()
		throws PortalException {

		if (_searchContainer != null) {
			return _searchContainer;
		}

		_searchContainer = new SearchContainer<>(
			_cmsImporterRequestHelper.getLiferayPortletRequest(),
			getPortletURL(), null, "no-organization-maps-were-found");

		_searchContainer.setRowChecker(
			new EmptyOnClickRowChecker(
				_cmsImporterRequestHelper.getLiferayPortletResponse()));

		_searchContainer.setTotal(
			_organizationMapLocalService.getOrganizationMapsCount());
		_searchContainer.setResults(
			_organizationMapLocalService.getOrganizationMaps(
				_searchContainer.getStart(), _searchContainer.getEnd()));

		return _searchContainer;
	}

	public SearchContainer<StructureMap> getStructureMapSearchContainer()
		throws PortalException {

		if (_structureMapSearchContainer != null) {
			return _structureMapSearchContainer;
		}

		PortletURL portletURL = getPortletURL();

		portletURL.setParameter("mvcRenderCommandName", "/structure-map");

		_structureMapSearchContainer = new SearchContainer<>(
			_cmsImporterRequestHelper.getLiferayPortletRequest(), portletURL,
			null, "no-structure-maps-were-found");

		_structureMapSearchContainer.setRowChecker(
			new EmptyOnClickRowChecker(
				_cmsImporterRequestHelper.getLiferayPortletResponse()));

		_structureMapSearchContainer.setTotal(
			StructureMapLocalServiceUtil.getStructureMapsCount());
		_structureMapSearchContainer.setResults(
			StructureMapLocalServiceUtil.getStructureMaps(
				_structureMapSearchContainer.getStart(),
				_structureMapSearchContainer.getEnd()));

		return _structureMapSearchContainer;
	}

	public long getWebRootFolderIdByName(long groupId, String name)
		throws PortalException {

		return _docDocumentMapLocalService.getWebRootFolderIdByName(
			groupId, name);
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

	private final CMSImporterRequestHelper _cmsImporterRequestHelper;
	private final ConvertProcessUtils _convertProcessUtils;
	private ConvertSettingLocalService _convertSettingLocalService;
	private final String _currentNav;
	private final DLAppLocalService _dlAppLocalService;
	private final DocumentMapLocalService _docDocumentMapLocalService;
	private List<NavigationItem> _navigationItems;
	private final OrganizationMapLocalService _organizationMapLocalService;
	private final OrganizationService _organizationService;
	private final PortalPreferences _portalPreferences;
	private final RenderRequest _renderRequest;
	private final RenderResponse _renderResponse;
	private final SBUFinder _sbuFinder;
	private final SBUFinderUtils _sbuFinderUtils;
	private SearchContainer<OrganizationMap> _searchContainer;
	private final SourceOrganizationService _sourceOrganizationService;
	private final SourceOrganizationServiceRegistry
		_sourceOrganizationServiceRegistry;
	private SearchContainer<StructureMap> _structureMapSearchContainer;

}