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

import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLinkLocalService;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalService;
import com.liferay.journal.service.JournalArticleLocalServiceUtil;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.layout.page.template.service.LayoutPageTemplateEntryLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.service.ClassNameLocalServiceUtil;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.util.Constants;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.model.StructureMap;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.OrganizationMapLocalService;
import ir.sain.cmsimporter.service.StructureMapLocalService;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import ir.sain.cmsimporter.web.internal.constants.CMSImporterPortletKeys;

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
		"mvc.command.name=/structure_map/edit"
	},
	service = MVCActionCommand.class
)
public class EditStructureMapMVCActionCommand extends BaseMVCActionCommand {

	protected void deleteAllJournals(ActionRequest actionRequest)
		throws PortalException {

		long structureMapId = ParamUtil.getLong(
			actionRequest, "structureMapId");

		StructureMap structureMap = _structureMapLocalService.getStructureMap(
			structureMapId);

		DDMStructure ddmStructure = _ddmStructureLocalService.getStructure(
			structureMap.getDesStructureId());

		List<OrganizationMap> organizationMaps =
			_organizationMapLocalService.getOrganizationMaps(-1, -1);

		for (OrganizationMap organizationMap : organizationMaps) {
			List<JournalMap> journalMapList =
				_journalMapLocalService.getJournalMapBySrcGroupId(
					organizationMap.getSrcGroupId());

			if (journalMapList.isEmpty()) {
				continue;
			}

			_log.info(
				"Start Revert JournalArticles " +
					organizationMap.getDesGroupId() + "::" +
						organizationMap.getTitle());

			for (JournalMap journalMap : journalMapList) {
				JournalArticle journalArticle =
					JournalArticleLocalServiceUtil.fetchLatestArticle(
						journalMap.getDesJournalId());

				if (journalArticle != null) {
					String ddmStructureKey =
						journalArticle.getDDMStructureKey();

					if (ddmStructureKey.equals(
							ddmStructure.getStructureKey())) {

						JournalArticleLocalServiceUtil.deleteArticle(
							journalArticle);

						_journalMapLocalService.deleteJournalMap(
							journalMap.getJournalMapId());

						_log.info(
							"Delete successfully journalArticle by " +
								"resourcePrimaryKey: " +
									journalArticle.getResourcePrimKey());
					}
				}
			}

			_log.info(
				"Finished Revert JournalArticles " +
					organizationMap.getDesGroupId() + "::" +
						organizationMap.getTitle());
		}
	}

	protected void deleteAllStructureMaps(ActionRequest actionRequest)
		throws PortalException {

		List<StructureMap> structureMaps =
			_structureMapLocalService.getStructureMaps(-1, -1);

		for (StructureMap structureMap : structureMaps) {
			_ddmStructureLinkLocalService.deleteStructureStructureLinks(
				structureMap.getDesStructureId());
			_removeTemplatesByStructure(structureMap.getDesStructureId());

			long classNameId = ClassNameLocalServiceUtil.getClassNameId(
				JournalArticle.class.getName());

			LayoutPageTemplateEntry layoutPageTemplateEntry =
				LayoutPageTemplateEntryLocalServiceUtil.
					fetchDefaultLayoutPageTemplateEntry(
						structureMap.getDesGroupId(), classNameId,
						structureMap.getDesStructureId());

			if (layoutPageTemplateEntry != null) {
				LayoutPageTemplateEntryLocalServiceUtil.
					deleteLayoutPageTemplateEntry(layoutPageTemplateEntry);
			}

			_ddmStructureLocalService.deleteStructure(
				structureMap.getDesStructureId());
			_structureMapLocalService.deleteStructureMap(structureMap);
			_log.info(
				"Delete successfully DDN structure with id: " +
					structureMap.getDesStructureId());
		}
	}

	protected void deleteStructureMap(ActionRequest actionRequest)
		throws PortalException {

		long structureMapId = ParamUtil.getLong(
			actionRequest, "structureMapId");

		_structureMapLocalService.deleteStructureMap(structureMapId);
	}

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		String cmd = ParamUtil.getString(actionRequest, Constants.CMD);

		String redirect = ParamUtil.getString(actionRequest, "redirect");

		try {
			if (cmd.equals(Constants.DELETE)) {
				deleteStructureMap(actionRequest);
			}
			else if (cmd.equals("delete-all-journals")) {
				deleteAllJournals(actionRequest);
			}
			else if (cmd.equals("delete-all-structure-maps")) {
				deleteAllStructureMaps(actionRequest);
			}
		}
		catch (Exception exception) {
			exception.printStackTrace();

			SessionErrors.add(actionRequest, exception.getClass());

			sendRedirect(actionRequest, actionResponse, redirect);
		}
	}

	/**
	 * Remove all DDM templates referenced by a DDM structure
	 * @param structureId The ID of the DDM structure
	 */
	private void _removeTemplatesByStructure(long structureId) {
		try {

			// Get the DDM structure

			DDMStructure structure = _ddmStructureLocalService.getDDMStructure(
				structureId);

			// Get all templates associated with this structure

			List<DDMTemplate> templates =
				_ddmTemplateLocalService.getTemplatesByClassPK(
					structure.getGroupId(), structure.getStructureId());

			_log.info(
				"Found " + templates.size() + " templates for structure ID: " +
					structureId);

			// Remove each template

			for (DDMTemplate template : templates) {
				try {
					_ddmTemplateLocalService.deleteDDMTemplate(
						template.getTemplateId());
					_log.info(
						"Deleted template: " +
							template.getName(LocaleUtil.getSiteDefault()) +
								" (ID: " + template.getTemplateId() + ")");
				}
				catch (PortalException portalException) {
					_log.error(
						"Failed to delete template ID: " +
							template.getTemplateId(),
						portalException);
				}
			}
		}
		catch (PortalException portalException) {
			_log.error(
				"Failed to process structure ID: " + structureId,
				portalException);
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(
		EditStructureMapMVCActionCommand.class);

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private DDMStructureLinkLocalService _ddmStructureLinkLocalService;

	@Reference
	private DDMStructureLocalService _ddmStructureLocalService;

	@Reference
	private DDMTemplateLocalService _ddmTemplateLocalService;

	@Reference
	private JournalArticleLocalService _journalArticleLocalService;

	@Reference
	private JournalMapLocalService _journalMapLocalService;

	@Reference
	private OrganizationMapLocalService _organizationMapLocalService;

	@Reference
	private SourceOrganizationUtils _sourceOrganizationUtils;

	@Reference
	private StructureMapLocalService _structureMapLocalService;

}