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

package ir.sain.cmsimporter.web.internal.portlet.action;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.ListTypeConstants;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.model.OrganizationConstants;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.Constants;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;

import java.sql.SQLException;

import java.util.List;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=editOrganizationMap"
	},
	service = MVCActionCommand.class
)
public class EditOrganizationMapMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

		try {
			if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
				updateOrganizationMaps(actionRequest);
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
	}

	protected void updateOrganizationMaps(ActionRequest actionRequest)
		throws ClassNotFoundException, PortalException, SQLException {

		ServiceContext organizationServiceContext =
			ServiceContextFactory.getInstance(
				Organization.class.getName(), actionRequest);

		organizationServiceContext.setAddGroupPermissions(true);

		ServiceContext organizationMapServiceContext =
			ServiceContextFactory.getInstance(
				OrganizationMap.class.getName(), actionRequest);

		String cmsType = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CMS_SETTING,
			ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

		ThemeDisplay themeDisplay = (ThemeDisplay)actionRequest.getAttribute(
			WebKeys.THEME_DISPLAY);

		SourceOrganizationService sourceOrganizationService =
			_sourceOrganizationUtils.getSourceOrganizationService(cmsType);

		List<SourceOrganization> sourceOrganizationList =
			sourceOrganizationService.getAllSrcOrganizations();

		for (SourceOrganization sourceOrganization : sourceOrganizationList) {
			boolean createNewOrganization = ParamUtil.getBoolean(
				actionRequest,
				"createNewOrganization" +
					sourceOrganization.getOrganizationId());

			long desOrganizationId = ParamUtil.getLong(
				actionRequest,
				"desOrganization" + sourceOrganization.getOrganizationId());

			Organization organization;

			if (createNewOrganization) {
				if (desOrganizationId <= 0) {
					organization = _organizationService.addOrganization(
						OrganizationConstants.DEFAULT_PARENT_ORGANIZATION_ID,
						sourceOrganization.getName(),
						OrganizationConstants.TYPE_ORGANIZATION, 0, 0,
						ListTypeConstants.ORGANIZATION_STATUS_DEFAULT, "", true,
						organizationServiceContext);
				}
				else {
					organization = _organizationService.fetchOrganization(
						desOrganizationId);
				}
			}
			else {
				organization = _organizationService.fetchOrganization(
					desOrganizationId);
			}

			if (organization != null) {
				_organizationMapLocalService.addOrganizationMap(
					themeDisplay.getCompanyId(),
					sourceOrganization.getOrganizationId(),
					sourceOrganization.getGroupId(),
					sourceOrganization.getDomain(), sourceOrganization.getURL(),
					sourceOrganization.getLanguageId(),
					organization.getOrganizationId(), organization.getGroupId(),
					sourceOrganization.getDestLanguageId(), "",
					sourceOrganization.getName(),
					organizationMapServiceContext);
			}
		}
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private OrganizationMapLocalService _organizationMapLocalService;

	@Reference
	private OrganizationService _organizationService;

	@Reference
	private SourceOrganizationUtils _sourceOrganizationUtils;

}