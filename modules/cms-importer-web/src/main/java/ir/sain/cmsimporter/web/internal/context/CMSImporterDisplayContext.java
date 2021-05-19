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
import com.liferay.petra.string.StringPool;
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
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.internal.sbu.SBUSourceOrganizationService;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.web.internal.context.util.CMSImporterRequestHelper;
import org.osgi.service.component.annotations.Reference;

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
            ConvertSettingLocalService convertSettingLocalService,
            SBUFinderUtils sbuFinderUtils,
            HttpServletRequest httpServletRequest
    ) {
        _convertSettingLocalService = convertSettingLocalService;
        String cmsType = _convertSettingLocalService.getSetting(ConvertSettingConstants.CMS_SETTING,
                ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

        _convertProcessUtils = convertProcessUtils;
        _organizationService = organizationService;
        _sourceOrganizationServiceRegistry = sourceOrganizationServiceRegistry;
        _organizationMapLocalService = organizationMapLocalService;
        _docDocumentMapLocalService = documentMapLocalService;
        _dlAppLocalService = dlAppLocalService;
        _sourceOrganizationService = _sourceOrganizationServiceRegistry.getSourceOrganizationService(cmsType);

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
        long organizationMapId = ParamUtil.getLong(_cmsImporterRequestHelper.getRequest(), "organizationMapId");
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
        String cmsType = _convertSettingLocalService.getSetting(ConvertSettingConstants.CMS_SETTING,
                ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

        Map<String, ConvertProcess> convertProcessMap = _convertProcessUtils.getConvertProcesses(cmsType);
        String[] results = new String[0];

        if (Validator.isNotNull(convertProcessMap) && convertProcessMap.size() > 0) {
            results = convertProcessMap.keySet().toArray(new String[0]);
        }

        return results;
    }

    public ConvertProcess getConvertProcessesKey(String sourceOrganizationKey, String key) {
        ConvertProcess convertProcess = _convertProcessUtils.getConvertProcess(sourceOrganizationKey, key);
        return convertProcess;
    }

    public ConvertProcess getConvertProcessesKey(String key) {
        String cmsType = _convertSettingLocalService.getSetting(ConvertSettingConstants.CMS_SETTING,
                ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);
        ConvertProcess convertProcess = _convertProcessUtils.getConvertProcess(cmsType, key);
        return convertProcess;
    }

    public PortletURL getPortletURL() {
        LiferayPortletResponse liferayPortletResponse =
                _cmsImporterRequestHelper.getLiferayPortletResponse();

        PortletURL portletURL = liferayPortletResponse.createRenderURL();

        return portletURL;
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

    private static final Log _log = LogFactoryUtil.getLog(
            CMSImporterDisplayContext.class);
    private ConvertSettingLocalService _convertSettingLocalService;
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
    private final PortalPreferences _portalPreferences;
    private SearchContainer<OrganizationMap> _searchContainer;

}