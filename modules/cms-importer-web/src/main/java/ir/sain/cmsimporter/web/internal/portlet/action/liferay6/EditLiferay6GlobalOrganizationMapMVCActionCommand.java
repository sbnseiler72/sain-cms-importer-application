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

package ir.sain.cmsimporter.web.internal.portlet.action.liferay6;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.ListTypeConstants;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.model.OrganizationConstants;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.WebKeys;

import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
	immediate = true,
	property = {
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=editLiferay6GlobalOrganizationMap"
	},
	service = MVCActionCommand.class
)
public class EditLiferay6GlobalOrganizationMapMVCActionCommand
	extends BaseMVCActionCommand {

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
	}

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		updateOrganizationMaps(actionRequest);
	}

	protected void updateOrganizationMaps(ActionRequest actionRequest)
		throws ClassNotFoundException, PortalException, SQLException {

		_finder = _liferay6FinderUtils.getFinder();
		_addGlobalSite(liferay6Configuration.sourceCompanyId(), actionRequest);
	}

	protected volatile Liferay6Configuration liferay6Configuration;

	private void _addGlobalSite(long srcCompanyId, ActionRequest actionRequest)
		throws ClassNotFoundException, PortalException, SQLException {

		HashMap<String, Object> srcGlobalGroup = _finder.findGlobalGroup(
			srcCompanyId);

		long srcGlobalGroupId = (long)srcGlobalGroup.get("groupid");

		ServiceContext organizationMapServiceContext =
			ServiceContextFactory.getInstance(
				OrganizationMap.class.getName(), actionRequest);

		ThemeDisplay themeDisplay = (ThemeDisplay)actionRequest.getAttribute(
			WebKeys.THEME_DISPLAY);

		Group globalGroup = _groupLocalService.getCompanyGroup(
			themeDisplay.getCompanyId());

		try {
			_organizationMapLocalService.addOrganizationMap(
				themeDisplay.getCompanyId(), "",
				String.valueOf(srcGlobalGroupId), "", "", "fa_IR", 0,
				globalGroup.getGroupId(), "fa_IR", "", "Global",
				organizationMapServiceContext);
		}
		catch (Exception exception) {
			_log.error(exception.getMessage());
		}

		// Store User Group Site Map

		List<HashMap<String, Object>> userGroups = _finder.findUserGroup(
			srcCompanyId);

		for (HashMap<String, Object> map : userGroups) {
			try {
				_organizationMapLocalService.addOrganizationMap(
					themeDisplay.getCompanyId(), "",
					String.valueOf((long)map.get("groupid")), "",
					String.valueOf(map.get("friendlyurl")), "fa_IR", 0,
					globalGroup.getGroupId(), "fa_IR", "",
					String.valueOf(map.get("name")),
					organizationMapServiceContext);
			}
			catch (Exception exception) {
				_log.error(exception.getMessage());
			}
		}

		_log.info("Convert Websites to Organization...");

		List<HashMap<String, Object>> websites = _finder.findSiteGroups(
			srcCompanyId);

		ServiceContext organizationServiceContext =
			ServiceContextFactory.getInstance(
				Organization.class.getName(), actionRequest);

		for (HashMap<String, Object> website : websites) {
			try {
				long srcGroupId = GetterUtil.getLong(website.get("groupid"));

				String name = (String)website.get("name");

				OrganizationMap organizationMap =
					_organizationMapLocalService.getOrganizationMapBySrcGroupId(
						themeDisplay.getCompanyId(),
						String.valueOf(srcGroupId));

				if (organizationMap == null) {
					String friendlyURL = (String)website.get("friendlyurl");

					_log.info(
						"Start Convert website to Organization: " + name + "[" +
							srcGroupId + "]");

					Organization organization =
						_organizationService.addOrganization(
							OrganizationConstants.
								DEFAULT_PARENT_ORGANIZATION_ID,
							name, OrganizationConstants.TYPE_ORGANIZATION, 0, 0,
							ListTypeConstants.ORGANIZATION_STATUS_DEFAULT, "",
							true, organizationServiceContext);

					Group group = organization.getGroup();

					_organizationMapLocalService.addOrganizationMap(
						themeDisplay.getCompanyId(), "",
						String.valueOf(srcGroupId), "", friendlyURL, "fa_IR", 0,
						group.getGroupId(), "fa_IR", "", name,
						organizationMapServiceContext);

					_log.info(
						"Convert website to Organization: " + name + "[" +
							srcGroupId + "] Successfully!");
				}
				else {
					_log.warn(
						"This website already converted: " + name + "[" +
							srcGroupId + "]");
				}
			}
			catch (Exception exception) {
				_log.error(exception.getMessage());
			}
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(
		EditLiferay6GlobalOrganizationMapMVCActionCommand.class);

	private Liferay6Finder _finder;

	@Reference
	private GroupLocalService _groupLocalService;

	@Reference
	private Liferay6FinderUtils _liferay6FinderUtils;

	@Reference
	private OrganizationMapLocalService _organizationMapLocalService;

	@Reference
	private OrganizationService _organizationService;

}