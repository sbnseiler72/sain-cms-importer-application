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

package ir.sain.cmsimporter.setting.portlet.action;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.Constants;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.UnicodeProperties;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;

import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
		"mvc.command.name=editMainSetting"
	},
	service = MVCActionCommand.class
)
public class EditMainSettingMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

		try {
			if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
				updateConvertSetting(actionRequest);
			}
		}
		catch (Exception exception) {
			_log.error(exception);
		}
	}

	protected void updateConvertSetting(ActionRequest actionRequest)
		throws PortalException {

		long cmsTypeSettingId = ParamUtil.getLong(
			actionRequest, "cmsTypeSettingId");
		String cmsType = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.CMS_TYPE);

		UnicodeProperties unicodeProperties = new UnicodeProperties();

		unicodeProperties.put(ConvertSettingConstants.CMS_TYPE, cmsType);

		if (cmsTypeSettingId > 0) {
			_convertSettingLocalService.updateConvertSetting(
				cmsTypeSettingId, ConvertSettingConstants.CMS_SETTING,
				unicodeProperties);
		}
		else {
			ServiceContext serviceContext = ServiceContextFactory.getInstance(
				ConvertSetting.class.getName(), actionRequest);

			_convertSettingLocalService.addConvertSetting(
				ConvertSettingConstants.CMS_SETTING, unicodeProperties,
				serviceContext);
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(
		EditMainSettingMVCActionCommand.class);

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

}