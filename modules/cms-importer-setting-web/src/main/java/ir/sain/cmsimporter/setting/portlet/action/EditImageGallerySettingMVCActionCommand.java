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
import com.liferay.portal.kernel.util.StringUtil;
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
		"mvc.command.name=editImageGallerySetting"
	},
	service = MVCActionCommand.class
)
public class EditImageGallerySettingMVCActionCommand
	extends BaseMVCActionCommand {

	protected void deleteConvertSettings(ActionRequest actionRequest)
		throws PortalException {

		long[] deleteCommerceDiscountRuleIds = null;

		long convertSettingId = ParamUtil.getLong(
			actionRequest, "convertSettingId");

		if (convertSettingId > 0) {
			deleteCommerceDiscountRuleIds = new long[] {convertSettingId};
		}
		else {
			deleteCommerceDiscountRuleIds = StringUtil.split(
				ParamUtil.getString(actionRequest, "deleteConvertSettingIds"),
				0L);
		}

		for (long deleteCommerceDiscountRuleId :
				deleteCommerceDiscountRuleIds) {

			/*_commerceDiscountRuleService.deleteCommerceDiscountRule(
			        deleteCommerceDiscountRuleId);*/
		}
	}

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

		try {
			if (cmd.equals(Constants.ADD) || cmd.equals(Constants.UPDATE)) {
				updateConvertSetting(actionRequest);
			}
			else if (cmd.equals(Constants.DELETE)) {
				deleteConvertSettings(actionRequest);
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
			actionRequest, ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID);
		String templateId = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID);
		String fieldName = ParamUtil.getString(
			actionRequest, ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME);
		String fieldDataType = ParamUtil.getString(
			actionRequest,
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE);
		String fieldIndexType = ParamUtil.getString(
			actionRequest,
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE);

		UnicodeProperties unicodeProperties = new UnicodeProperties();

		unicodeProperties.put(
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_NAME, fieldName);
		unicodeProperties.put(
			ConvertSettingConstants.IMAGE_GALLERY_STRUCTURE_ID, structureId);
		unicodeProperties.put(
			ConvertSettingConstants.IMAGE_GALLERY_TEMPLATE_ID, templateId);
		unicodeProperties.put(
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_DATA_TYPE,
			fieldDataType);
		unicodeProperties.put(
			ConvertSettingConstants.IMAGE_GALLERY_FIELD_INDEX_TYPE,
			fieldIndexType);

		if (convertSettingId > 0) {
			_convertSettingLocalService.updateConvertSetting(
				convertSettingId, ConvertSettingConstants.IMAGE_GALLERY_SETTING,
				unicodeProperties);
		}
		else {
			ServiceContext serviceContext = ServiceContextFactory.getInstance(
				ConvertSetting.class.getName(), actionRequest);

			_convertSettingLocalService.addConvertSetting(
				ConvertSettingConstants.IMAGE_GALLERY_SETTING,
				unicodeProperties, serviceContext);
		}
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

}