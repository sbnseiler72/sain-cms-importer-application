/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 * <p>
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 * <p>
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package ir.sain.cmsimporter.web.internal.context;


import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.search.EmptyOnClickRowChecker;
import com.liferay.portal.kernel.dao.search.SearchContainer;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.portlet.LiferayPortletResponse;
import com.liferay.portal.kernel.portlet.PortalPreferences;
import com.liferay.portal.kernel.portlet.PortletPreferencesFactoryUtil;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.util.*;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.internal.sbu.SBUSourceOrganizationService;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.web.internal.context.util.CMSImporterRequestHelper;

import javax.portlet.PortletURL;
import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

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
            SBUFinderUtils sbuFinderUtils,
            HttpServletRequest httpServletRequest
//		PortletResourcePermission portletResourcePermission
    ) {

//		_commerceProductPriceCalculation = commerceProductPriceCalculation;
//		_commerceWishListHttpHelper = commerceWishListHttpHelper;
//		_commerceWishListItemService = commerceWishListItemService;
//		_commerceWishListService = commerceWishListService;
//		_cpDefinitionHelper = cpDefinitionHelper;
//		_cpInstanceHelper = cpInstanceHelper;
//		_portletResourcePermission = portletResourcePermission;

        _convertProcessUtils = convertProcessUtils;
        _organizationService = organizationService;
        _sourceOrganizationServiceRegistry = sourceOrganizationServiceRegistry;
        _organizationMapLocalService = organizationMapLocalService;
        _docDocumentMapLocalService =documentMapLocalService;
        _dlAppLocalService = dlAppLocalService;
        _sourceOrganizationService = _sourceOrganizationServiceRegistry.getSourceOrganizationService("sbu");

        _sbuFinderUtils = sbuFinderUtils;
        _sbuFinder = _sbuFinderUtils.getFinder();

        _cmsImporterRequestHelper = new CMSImporterRequestHelper(
                httpServletRequest);
        _portalPreferences = PortletPreferencesFactoryUtil.getPortalPreferences(
                httpServletRequest);
    }

    public List<SourceOrganization> getAllSourceOrganizations() {
        List<SourceOrganization> sourceOrganizationList = null;
        try {
            sourceOrganizationList = _sourceOrganizationService.getAllSrcOrganizations();
            for (int i = 0; i < sourceOrganizationList.size(); i++) {
                SourceOrganization sourceOrganization = sourceOrganizationList.get(i);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return sourceOrganizationList;
    }

    public List<OrganizationMap> getAllOrganizationMaps() {
        return _organizationMapLocalService.getOrganizationMaps(QueryUtil.ALL_POS, QueryUtil.ALL_POS);
    }

    public String getOrganizationName(OrganizationMap organizationMap) throws PortalException {
        Organization organization = _organizationService.getOrganization(organizationMap.getDesOrganizationId());
        return organization.getName();
    }

    public OrganizationMap getOrganizationMap() throws PortalException {
        long organizationMapId = ParamUtil.getLong(_cmsImporterRequestHelper.getRequest(),"organizationMapId");
        System.out.println("organizationMapId = " + organizationMapId);
        return _organizationMapLocalService.getOrganizationMap(organizationMapId);
    }

    public List<DocumentMap> getDocumentMaps(String srcGroupId, long desParentFolderId, int type, int start, int end) throws PortalException {
        return _docDocumentMapLocalService.getDocumentMaps(srcGroupId, desParentFolderId, type, start, end);
    }

    public long getWebRootFolderIdByName(long groupId, String name) throws PortalException {
        return _docDocumentMapLocalService.getWebRootFolderIdByName(groupId, name);
    }

    public String[] getAllConvertProcessesKey() {
		Map<String, ConvertProcess> convertProcessMap = _convertProcessUtils.getConvertProcesses(SBUSourceOrganizationService.KEY);
		String[] results = new String[0];

		if (Validator.isNotNull(convertProcessMap) && convertProcessMap.size() > 0) {
            results = convertProcessMap.keySet().toArray(new String[0]);
		}

        return results;
	}

	public ConvertProcess getConvertProcessesKey(String sourceOrganizationKey,String key) {
        ConvertProcess convertProcess = _convertProcessUtils.getConvertProcess(sourceOrganizationKey, key);
        return convertProcess;
	}

//	public CommerceWishList getCommerceWishList() throws PortalException {
//		if (_commerceWishList != null) {
//			return _commerceWishList;
//		}
//
//		HttpServletRequest httpServletRequest =
//			_cmsImporterRequestHelper.getRequest();
//
//		long commerceWishListId = ParamUtil.getLong(
//			httpServletRequest, "commerceWishListId",
//			getDefaultCommerceWishListId());
//
//		if (commerceWishListId > 0) {
//			try {
//				_commerceWishList =
//					_commerceWishListService.getCommerceWishList(
//						commerceWishListId);
//			}
//			catch (PortalException pe) {
//				if (_log.isDebugEnabled()) {
//					_log.debug(pe, pe);
//				}
//			}
//		}
//		else if (isContentPortlet()) {
//			_commerceWishList =
//				_commerceWishListHttpHelper.getCurrentCommerceWishList(
//					httpServletRequest,
//					_cmsImporterRequestHelper.getResponse());
//		}
//
//		return _commerceWishList;
//	}
//
//	public long getCommerceWishListId() throws PortalException {
//		CommerceWishList commerceWishList = getCommerceWishList();
//
//		if (commerceWishList == null) {
//			return 0;
//		}
//
//		return commerceWishList.getCommerceWishListId();
//	}
//
//	public String getCommerceWishListItemDescription(
//			CommerceWishListItem commerceWishListItem)
//		throws PortalException {
//
//		List<KeyValuePair> keyValuePairs = _cpInstanceHelper.getKeyValuePairs(
//			commerceWishListItem.getJson(),
//			_cmsImporterRequestHelper.getLocale());
//
//		StringBundler sb = new StringBundler(keyValuePairs.size() * 2 - 1);
//
//		boolean first = true;
//
//		for (KeyValuePair keyValuePair : keyValuePairs) {
//			if (!first) {
//				sb.append(StringPool.COMMA_AND_SPACE);
//			}
//			else {
//				first = false;
//			}
//
//			sb.append(keyValuePair.getValue());
//		}
//
//		return sb.toString();
//	}
//
//	public String getCommerceWishListItemPrice(
//			CommerceWishListItem commerceWishListItem)
//		throws PortalException {
//
//		CPInstance cpInstance = commerceWishListItem.fetchCPInstance();
//
//		if (cpInstance == null) {
//			return StringPool.BLANK;
//		}
//
//		CommerceMoney commerceMoney =
//			_commerceProductPriceCalculation.getFinalPrice(
//				cpInstance.getCPInstanceId(), 1,
//				_cmsImporterRequestHelper.getCommerceContext());
//
//		if (commerceMoney == null) {
//			return StringPool.BLANK;
//		}
//
//		return commerceMoney.format(_cmsImporterRequestHelper.getLocale());
//	}
//
//	public SearchContainer<CommerceWishListItem>
//			getCommerceWishListItemsSearchContainer()
//		throws PortalException {
//
//		if (_commerceWishListItemsSearchContainer != null) {
//			return _commerceWishListItemsSearchContainer;
//		}
//
//		_commerceWishListItemsSearchContainer = new SearchContainer<>(
//			_cmsImporterRequestHelper.getLiferayPortletRequest(),
//			getPortletURL(), null, "the-wish-list-is-empty");
//
//		setOrderByColAndType(
//			CommerceWishListItem.class, _commerceWishListItemsSearchContainer,
//			"create-date", "desc");
//
//		OrderByComparator<CommerceWishListItem> orderByComparator =
//			CommerceWishListPortletUtil.
//				getCommerceWishListItemOrderByComparator(
//					_commerceWishListItemsSearchContainer.getOrderByCol(),
//					_commerceWishListItemsSearchContainer.getOrderByType());
//
//		_commerceWishListItemsSearchContainer.setOrderByComparator(
//			orderByComparator);
//
//		CommerceWishList commerceWishList = getCommerceWishList();
//
//		if (commerceWishList == null) {
//			return _commerceWishListItemsSearchContainer;
//		}
//
//		int total = _commerceWishListItemService.getCommerceWishListItemsCount(
//			commerceWishList.getCommerceWishListId());
//
//		_commerceWishListItemsSearchContainer.setTotal(total);
//
//		List<CommerceWishListItem> results =
//			_commerceWishListItemService.getCommerceWishListItems(
//				commerceWishList.getCommerceWishListId(),
//				_commerceWishListItemsSearchContainer.getStart(),
//				_commerceWishListItemsSearchContainer.getEnd(),
//				orderByComparator);
//
//		_commerceWishListItemsSearchContainer.setResults(results);
//
//		return _commerceWishListItemsSearchContainer;
//	}
//
//	public String getCPDefinitionURL(
//			long cpDefinitionId, ThemeDisplay themeDisplay)
//		throws PortalException {
//
//		return _cpDefinitionHelper.getFriendlyURL(cpDefinitionId, themeDisplay);
//	}

    public PortletURL getPortletURL() {
        LiferayPortletResponse liferayPortletResponse =
                _cmsImporterRequestHelper.getLiferayPortletResponse();

        PortletURL portletURL = liferayPortletResponse.createRenderURL();

//		long commerceWishListId = ParamUtil.getLong(
//			_cmsImporterRequestHelper.getRequest(), "commerceWishListId");
//
//		if (commerceWishListId > 0) {
//			portletURL.setParameter(
//				"commerceWishListId", String.valueOf(commerceWishListId));
//		}

        return portletURL;
    }

    public String getRowURL(long commerceWishListId) {
        LiferayPortletResponse liferayPortletResponse =
                _cmsImporterRequestHelper.getLiferayPortletResponse();

        PortletURL rowURL = liferayPortletResponse.createRenderURL();

//		if (CommerceWishListPortletKeys.COMMERCE_WISH_LIST.equals(
//				_cmsImporterRequestHelper.getPortletId())) {
//
//			rowURL.setParameter(
//				"mvcRenderCommandName", "viewCommerceWishListItems");
//			rowURL.setParameter(
//				"redirect", _cmsImporterRequestHelper.getCurrentURL());
//		}

        rowURL.setParameter(
                "commerceWishListId", String.valueOf(commerceWishListId));

        return rowURL.toString();
    }

    //
    public SearchContainer<OrganizationMap> getSearchContainer()
            throws PortalException {

        if (_searchContainer != null) {
            return _searchContainer;
        }

        _searchContainer = new SearchContainer<>(
                _cmsImporterRequestHelper.getLiferayPortletRequest(),
                getPortletURL(), null, "no-organization-maps-were-found");

//		setOrderByColAndType(
//			CommerceWishList.class, _searchContainer, "name", "asc");
//
//		OrderByComparator<CommerceWishList> orderByComparator =
//			CommerceWishListPortletUtil.getCommerceWishListOrderByComparator(
//				_searchContainer.getOrderByCol(),
//				_searchContainer.getOrderByType());

//		_searchContainer.setOrderByComparator(orderByComparator);

        _searchContainer.setRowChecker(
                new EmptyOnClickRowChecker(
                        _cmsImporterRequestHelper.
                                getLiferayPortletResponse()));

        int total = 0;
        List<OrganizationMap> results = null;

        total = _organizationMapLocalService.getOrganizationMapsCount();
        results = _organizationMapLocalService.getOrganizationMaps(
                _searchContainer.getStart(), _searchContainer.getEnd());


        _searchContainer.setTotal(total);
        _searchContainer.setResults(results);

        return _searchContainer;
    }
//
//	public boolean hasManageCommerceWishListsPermission() {
//		return _portletResourcePermission.contains(
//			_cmsImporterRequestHelper.getPermissionChecker(),
//			_cmsImporterRequestHelper.getScopeGroupId(),
//			CommerceWishListActionKeys.MANAGE_COMMERCE_WISH_LISTS);
//	}
//
//	protected long getDefaultCommerceWishListId() throws PortalException {
//		long defaultCommerceWishListId = 0;
//
//		CommerceWishList commerceWishList =
//			_commerceWishListService.fetchCommerceWishList(
//				_cmsImporterRequestHelper.getScopeGroupId(),
//				_cmsImporterRequestHelper.getUserId(), true,
//				new CommerceWishListNameComparator(true));
//
//		if (commerceWishList != null) {
//			defaultCommerceWishListId =
//				commerceWishList.getCommerceWishListId();
//		}
//
//		return defaultCommerceWishListId;
//	}
//
//	protected boolean isContentPortlet() {
//		if (CommerceWishListPortletKeys.COMMERCE_WISH_LIST_CONTENT.equals(
//				_cmsImporterRequestHelper.getPortletId())) {
//
//			return true;
//		}
//
//		return false;
//	}
//
//	protected boolean isControlPanelPortlet() {
//		if (isContentPortlet()) {
//			return false;
//		}
//
//		ThemeDisplay themeDisplay =
//			_cmsImporterRequestHelper.getThemeDisplay();
//
//		Layout layout = themeDisplay.getLayout();
//
//		if (layout.isTypeControlPanel()) {
//			return true;
//		}
//
//		return false;
//	}
//
//	protected <T> void setOrderByColAndType(
//		Class<T> clazz, SearchContainer<T> searchContainer,
//		String defaultOrderByCol, String defaultOrderByType) {
//
//		HttpServletRequest httpServletRequest =
//			_cmsImporterRequestHelper.getRequest();
//
//		String orderByCol = ParamUtil.getString(
//			httpServletRequest, searchContainer.getOrderByColParam());
//		String orderByType = ParamUtil.getString(
//			httpServletRequest, searchContainer.getOrderByTypeParam());
//
//		String namespace = _cmsImporterRequestHelper.getPortletId();
//		String prefix = TextFormatter.format(
//			clazz.getSimpleName(), TextFormatter.K);
//
//		if (Validator.isNotNull(orderByCol) &&
//			Validator.isNotNull(orderByType)) {
//
//			_portalPreferences.setValue(
//				namespace, prefix + "-order-by-col", orderByCol);
//			_portalPreferences.setValue(
//				namespace, prefix + "-order-by-type", orderByType);
//		}
//		else {
//			orderByCol = _portalPreferences.getValue(
//				namespace, prefix + "-order-by-col", defaultOrderByCol);
//			orderByType = _portalPreferences.getValue(
//				namespace, prefix + "-order-by-type", defaultOrderByType);
//		}
//
//		searchContainer.setOrderByCol(orderByCol);
//		searchContainer.setOrderByType(orderByType);
//	}

    private static final Log _log = LogFactoryUtil.getLog(
            CMSImporterDisplayContext.class);
    //
//	private final CommerceProductPriceCalculation
//		_commerceProductPriceCalculation;
//	private CommerceWishList _commerceWishList;
//	private final CommerceWishListHttpHelper _commerceWishListHttpHelper;
//	private final CommerceWishListItemService _commerceWishListItemService;
//	private SearchContainer<CommerceWishListItem>
//		_commerceWishListItemsSearchContainer;
    private final CMSImporterRequestHelper _cmsImporterRequestHelper;
    private final OrganizationService _organizationService;
    private final ConvertProcessUtils _convertProcessUtils;
    private final SourceOrganizationService _sourceOrganizationService;
    private final SourceOrganizationServiceRegistry
            _sourceOrganizationServiceRegistry;
    private final OrganizationMapLocalService
            _organizationMapLocalService;
    private final DocumentMapLocalService
            _docDocumentMapLocalService;
    private final DLAppLocalService
            _dlAppLocalService;
    private final SBUFinder _sbuFinder;
    private final SBUFinderUtils _sbuFinderUtils;
    //	private final CommerceWishListService _commerceWishListService;
//	private final CPDefinitionHelper _cpDefinitionHelper;
//	private final CPInstanceHelper _cpInstanceHelper;
    private final PortalPreferences _portalPreferences;
    //	private final PortletResourcePermission _portletResourcePermission;
    private SearchContainer<OrganizationMap> _searchContainer;

}