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
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.exception.GroupFriendlyURLException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.ListTypeConstants;
import com.liferay.portal.kernel.model.Organization;
import com.liferay.portal.kernel.model.OrganizationConstants;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.OrganizationService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.Constants;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.internal.liferay6.Liferay6LayoutConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import java.sql.SQLException;
import java.util.List;

/**
 * @author Alessio Antonio Rendina
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=verifyOrganizationFriendlyURL"
	},
	service = MVCActionCommand.class
)
public class VerifyOrganizationFriendlyURLMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

		try {
			if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
				verifyOrganizationsFriendlyURL(actionRequest);
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();
		}
	}

	protected void verifyOrganizationsFriendlyURL(ActionRequest actionRequest)
		throws PortalException {

		List<OrganizationMap> organizationMaps = _organizationMapLocalService.getOrganizationMaps(QueryUtil.ALL_POS, QueryUtil.ALL_POS);

		for (int i = 0; i < organizationMaps.size(); i++) {
			OrganizationMap organizationMap =  organizationMaps.get(i);
			if (Validator.isNotNull(organizationMap.getSrcURL())) {
				Group group = GroupLocalServiceUtil.getGroup(organizationMap.getDesGroupId());

				try {
					GroupLocalServiceUtil.updateFriendlyURL(organizationMap.getDesGroupId(), organizationMap.getSrcURL());
					_log.info("Friendly URL for organization " + organizationMap.getTitle() + " Changed from " + group.getFriendlyURL() + " to " + organizationMap.getSrcURL());
				} catch (GroupFriendlyURLException groupFriendlyURLException) {
					_log.error(groupFriendlyURLException);
					_log.error("Unable to change " + organizationMap.getTitle() + " friendly url from " + group.getFriendlyURL() + " to " + organizationMap.getSrcURL());
				}


			} else {
				_log.info("Friendly URL for organization " + organizationMap.getTitle() + " is null");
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

	private static final Log _log = LogFactoryUtil.getLog(
			VerifyOrganizationFriendlyURLMVCActionCommand.class);

}