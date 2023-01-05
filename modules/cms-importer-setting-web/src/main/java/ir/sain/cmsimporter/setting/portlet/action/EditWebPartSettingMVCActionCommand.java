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
		"mvc.command.name=editWebPartSetting"
	},
	service = MVCActionCommand.class
)
public class EditWebPartSettingMVCActionCommand extends BaseMVCActionCommand {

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
			System.err.println(exception.getMessage());
		}
	}

	protected void updateConvertSetting(ActionRequest actionRequest)
		throws PortalException {

		long convertSettingId = ParamUtil.getLong(
			actionRequest, "convertSettingId");
		String structureId = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_STRUCTURE_ID);
		String templateId = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_TEMPLATE_ID);
		String fieldName = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_FIELD_NAME);
		String fieldDataType = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE);
		String fieldIndexType = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE);
		String persianBaseURL = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL);
		String englishBaseURL = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL);
		String featureIds = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_FEATURE_IDS);
		String userName = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_USER_NAME);
		String password = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.WEB_PART_PASSWORD);

		UnicodeProperties unicodeProperties = new UnicodeProperties();

		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_FIELD_NAME, fieldName);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_STRUCTURE_ID, structureId);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_TEMPLATE_ID, templateId);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_FIELD_DATA_TYPE, fieldDataType);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_FIELD_INDEX_TYPE, fieldIndexType);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_PERSIAN_BASE_URL, persianBaseURL);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_ENGLISH_BASE_URL, englishBaseURL);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_FEATURE_IDS, featureIds);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_USER_NAME, userName);
		unicodeProperties.put(
			ConvertSettingConstants.WEB_PART_PASSWORD, password);

		if (convertSettingId > 0) {
			_convertSettingLocalService.updateConvertSetting(
				convertSettingId, ConvertSettingConstants.WEB_PART_SETTING,
				unicodeProperties);
		}
		else {
			ServiceContext serviceContext = ServiceContextFactory.getInstance(
				ConvertSetting.class.getName(), actionRequest);

			_convertSettingLocalService.addConvertSetting(
				ConvertSettingConstants.WEB_PART_SETTING, unicodeProperties,
				serviceContext);
		}
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

}