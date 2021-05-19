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

package ir.sain.cmsimporter.service.impl;

import com.liferay.portal.aop.AopService;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import ir.sain.cmsimporter.exception.NoSuchOrganizationMapException;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.base.OrganizationMapLocalServiceBaseImpl;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * The implementation of the organization map local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>ir.sain.cmsimporter.service.OrganizationMapLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Nader Jafari
 * @see OrganizationMapLocalServiceBaseImpl
 */
@Component(
        property = "model.class.name=ir.sain.cmsimporter.model.OrganizationMap",
        service = AopService.class
)
public class OrganizationMapLocalServiceImpl
        extends OrganizationMapLocalServiceBaseImpl {

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.OrganizationMapLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.OrganizationMapLocalServiceUtil</code>.
     */

    public OrganizationMap addOrganizationMap(long companyId, String srcOrganizationId, String srcGroupId, String srcDomain, String srcURL, String srcLanguageId, long desOrganizationId,
                                              long desGroupId, String desLanguageId, String desDomain, String title, ServiceContext serviceContext)
            throws PortalException, SystemException {

//		validate(companyId, srcOrganizationId, srcGroupId, desOrganizationId, desGroupId);

        System.out.println("Ok addOrganizationMap!!! ");
        User user = userLocalService.getUser(serviceContext.getUserId());

        long organizationMapId = counterLocalService.increment();

        OrganizationMap organizationMap = organizationMapPersistence.create(
                organizationMapId);
        organizationMap.setCompanyId(companyId);
        organizationMap.setUserId(user.getUserId());
        organizationMap.setUserName(user.getFullName());
        organizationMap.setUuid(serviceContext.getUuid());

        organizationMap.setSrcOrganizationId(srcOrganizationId);
        organizationMap.setSrcGroupId(srcGroupId);
        organizationMap.setSrcDomain(srcDomain);
        organizationMap.setSrcURL(srcURL);
        organizationMap.setSrcLanguageId(srcLanguageId);

        organizationMap.setDesOrganizationId(desOrganizationId);
        organizationMap.setDesGroupId(desGroupId);
        organizationMap.setDesDomain(desDomain);
        organizationMap.setDesLanguageId(desLanguageId);
        organizationMap.setTitle(title);

        organizationMapPersistence.update(organizationMap);

        return organizationMap;
    }

    public OrganizationMap deleteOrganizationMap(long organizationMapId, ServiceContext serviceContext) throws NoSuchOrganizationMapException {

        OrganizationMap organizationMap = organizationMapPersistence.findByPrimaryKey(organizationMapId);

        _documentMapLocalService.deleteDocumentMaps(organizationMapId);
        _journalMapLocalService.deleteJournalMaps(organizationMapId, "all");

        return deleteOrganizationMap(organizationMap);

    }

    public OrganizationMap getOrganizationMap(long companyId, String srcOrganizationId)
            throws NoSuchOrganizationMapException {

        return organizationMapPersistence.fetchByC_SO(companyId, srcOrganizationId);

    }

    @Reference(unbind = "-")
    protected void setDocumentMapLocalService(
            DocumentMapLocalService documentMapLocalService) {

        _documentMapLocalService = documentMapLocalService;
    }

    private DocumentMapLocalService _documentMapLocalService;

    @Reference(unbind = "-")
    protected void setJournalMapLocalService(
            JournalMapLocalService journalMapLocalService) {

        _journalMapLocalService = journalMapLocalService;
    }

    private JournalMapLocalService _journalMapLocalService;
}