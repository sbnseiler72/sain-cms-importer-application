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

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.Portal;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.internal.oy.OYGalleryJournalArticleConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;

import java.util.List;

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
		"javax.portlet.name=" + CMSImporterPortletKeys.CMSIMPORTER,
		"mvc.command.name=convertGallery"
	},
	service = MVCActionCommand.class
)
public class ConvertGalleryMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		try {
			List<OrganizationMap> organizationMaps =
				_organizationMapLocalService.getOrganizationMaps(-1, -1);

			String cmsType = _convertSettingLocalService.getSetting(
				ConvertSettingConstants.CMS_SETTING,
				ConvertSettingConstants.CMS_TYPE, StringPool.BLANK);

			for (OrganizationMap organizationMap : organizationMaps) {
				_log.warn(
					"Converting galleries for Organization Map: " +
						organizationMap.getTitle());

				ConvertProcess convertProcess =
					_convertProcessUtils.getConvertProcess(
						cmsType, OYGalleryJournalArticleConvert.KEY);

				if (convertProcess == null) {
					_log.error(
						"ConvertProcess not found for key: " +
							OYGalleryJournalArticleConvert.KEY);

					continue;
				}

				convertProcess.convert(
					organizationMap,
					_portal.getHttpServletRequest(actionRequest));
			}
		}
		catch (Exception exception) {
			_log.error(exception);

			throw new Exception(exception);
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(
		ConvertGalleryMVCActionCommand.class);

	@Reference
	private ConvertProcessUtils _convertProcessUtils;

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private OrganizationMapLocalService _organizationMapLocalService;

	@Reference
	private Portal _portal;

}
