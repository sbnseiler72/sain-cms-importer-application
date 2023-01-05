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

import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.util.ParamUtil;

import ir.sain.cmsimporter.constants.ContentTypeConstants;
import ir.sain.cmsimporter.constants.DocumentMapConstants;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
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
		"mvc.command.name=convertContentType"
	},
	service = MVCActionCommand.class
)
public class ConvertContentTypeActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		System.out.println("hossein khoshniat 1");

		long organizationMapId = ParamUtil.getLong(
			actionRequest, "organizationMapId");

		OrganizationMap organizationMap =
			_organizationMapLocalService.getOrganizationMap(organizationMapId);

		System.out.println("hossein khoshniat 2");

		String rootFolderName = organizationMap.getSrcURL();

		long webRootFolderId =
			_docDocumentMapLocalService.getWebRootFolderIdByName(
				organizationMap.getDesGroupId(), rootFolderName);

		System.out.println("hossein khoshniat 3");

		List<DocumentMap> documentMaps =
			_docDocumentMapLocalService.getDocumentMaps(
				organizationMap.getSrcGroupId(), webRootFolderId,
				DocumentMapConstants.TYPE_FOLDER, QueryUtil.ALL_POS,
				QueryUtil.ALL_POS);

		System.out.println("hossein khoshniat 4");

		List<DocumentMap> imageGalley =
			_docDocumentMapLocalService.contentTypeDocumentMaps(
				organizationMap.getSrcGroupId(),
				ContentTypeConstants.IMAGE_GALLERY);

		for (DocumentMap documentMap : imageGalley) {
			_docDocumentMapLocalService.setContentTypeDocumentMap(
				documentMap.getDocumentMapId(),
				ContentTypeConstants.NOT_DEFINED);
		}

		for (DocumentMap documentMap : documentMaps) {
			boolean contentType = ParamUtil.getBoolean(
				actionRequest, "contentType" + documentMap.getSrcFolderId());

			if (contentType) {
				_docDocumentMapLocalService.setContentTypeDocumentMap(
					documentMap.getDocumentMapId(),
					ContentTypeConstants.IMAGE_GALLERY);
			}
		}
	}

	@Reference(unbind = "-")
	protected void setDocumentMapLocalService(
		DocumentMapLocalService documentMapLocalService) {

		_docDocumentMapLocalService = documentMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setOrganizationMapLocalService(
		OrganizationMapLocalService organizationMapLocalService) {

		_organizationMapLocalService = organizationMapLocalService;
	}

	private DocumentMapLocalService _docDocumentMapLocalService;
	private OrganizationMapLocalService _organizationMapLocalService;

}