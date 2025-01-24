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

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.util.ContentTypes;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.UnicodeProperties;

import ir.sain.cmsimporter.constants.CmsImporterSettingPortletKeys;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.service.ConvertSettingLocalServiceUtil;
import ir.sain.cmsimporter.util.XMLParserUtil;

import java.io.PrintWriter;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author S.Abolfazl Eftekhari
 */
@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + CmsImporterSettingPortletKeys.CMSIMPORTERSETTING,
		"mvc.command.name=getStructures"
	},
	service = MVCResourceCommand.class
)
public class GetStructuresMVCResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(
		ResourceRequest resourceRequest, ResourceResponse resourceResponse) {

		PrintWriter writer = null;

		try {
			writer = resourceResponse.getWriter();
			resourceResponse.setContentType(ContentTypes.APPLICATION_JSON);

			String groupId = ParamUtil.getString(resourceRequest, "groupId");

			ConvertSetting structureConvertSetting =
				ConvertSettingLocalServiceUtil.getConvertSettingByType(
					ConvertSettingConstants.STRUCTURE_SETTING);

			if (structureConvertSetting != null) {
				UnicodeProperties unicodeProperties =
					structureConvertSetting.getSettingsProperties();

				String exceptionStructure = unicodeProperties.getProperty(
					ConvertSettingConstants.STRUCTURE_SETTING, "");

				if (!exceptionStructure.isEmpty()) {
					Set<String> exceptionStructures = new HashSet<>(
						Collections.emptySet());

					Collections.addAll(
						exceptionStructures, exceptionStructure.split(","));
				}
			}

			JSONArray regularStructures = JSONUtil.put();
			JSONArray exceptionStructuresList = JSONUtil.put();

			Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

			List<HashMap<String, Object>> structures =
				liferay6Finder.findJournalStructureByGroupId(groupId);

			for (HashMap<String, Object> structure : structures) {
				String srcStructureId = String.valueOf(
					structure.get("structureid"));
				Map<Locale, String> structureName =
					XMLParserUtil.getElementNameToHashMap(
						String.valueOf(structure.get("name")), "Name");

				regularStructures.put(
					JSONUtil.put(
						"label", structureName.get(LocaleUtil.getDefault())
					).put(
						"value", srcStructureId
					));
			}

			JSONObject response = JSONUtil.put(
				"exceptions", exceptionStructuresList
			).put(
				"regular", regularStructures
			).put(
				"status", "success"
			);

			writer.write(response.toString());

			return true;
		}
		catch (Exception exception1) {
			_log.error("Error while fetching structures: ", exception1);

			try {
				JSONObject errorResponse = JSONUtil.put(
					"details", exception1.getMessage()
				).put(
					"status", "error"
				);

				if (writer != null) {
					writer.write(errorResponse.toString());
				}
			}
			catch (Exception exception2) {
				_log.error("Error while sending error response: ", exception2);
			}

			return true;
		}
	}

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private static final Log _log = LogFactoryUtil.getLog(
		GetStructuresMVCResourceCommand.class);

}