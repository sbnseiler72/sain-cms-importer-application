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

package ir.sain.cmsimporter.internal.kntu;

import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.dao.orm.custom.sql.CustomSQL;

import ir.sain.cmsimporter.finders.KNTUFinder;
import ir.sain.cmsimporter.finders.KNTUFinderUtils;
import ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.source.SourceOrganization;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.util.impl.SourceOrganizationImpl;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.kntu.configuration.DorsaJournalArticleConvertConfiguration",
	immediate = true,
	property = "cms.importer.source.organization.key=" + KNTUSourceOrganizationService.KEY,
	service = SourceOrganizationService.class
)
public class KNTUSourceOrganizationService
	implements SourceOrganizationService {

	public static final String JOURNAL_KEY = "kntu-journal";

	public static final String KEY = "kntu";

	@Override
	public List<SourceOrganization> getAllSrcOrganizations()
		throws ClassNotFoundException, SQLException {

		KNTUFinder finder = kntuFinderUtils.getFinder();

		List<HashMap<String, Object>> allSubsites = finder.findAllSubsites();

		List<SourceOrganization> sourceOrganizationList = new ArrayList<>(
			allSubsites.size());

		for (HashMap<String, Object> subSite : allSubsites) {
			String lang = (String)subSite.get("lang");

			SourceOrganization sourceOrganization = new SourceOrganizationImpl(
				String.valueOf(subSite.get("sub")), (String)subSite.get("name"),
				(String)subSite.get("domain"), "", lang);

			sourceOrganization.setDestLanguageId(_getLanguageID(lang));
			sourceOrganization.setGroupId(String.valueOf(subSite.get("sub")));

			sourceOrganizationList.add(sourceOrganization);
		}

		return sourceOrganizationList;
	}

	@Override
	public String getKey() {
		return KEY;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		Class<? extends KNTUSourceOrganizationService> aClass = getClass();

		_dorsaJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				DorsaJournalArticleConvertConfiguration.class, properties);
	}

	@Reference
	protected KNTUFinderUtils kntuFinderUtils;

	private String _getLanguageID(String lang) {
		switch (lang.trim()) {
			case "1":
				return _dorsaJournalArticleConvertConfiguration.lang1();
			case "2":
				return _dorsaJournalArticleConvertConfiguration.lang2();
			case "3":
				return _dorsaJournalArticleConvertConfiguration.lang3();
			case "4":
				return _dorsaJournalArticleConvertConfiguration.lang4();
			default:
				return _dorsaJournalArticleConvertConfiguration.lang1();
		}
	}

	@Reference
	private ConvertSettingLocalService _convertSettingLocalService;

	@Reference
	private CustomSQL _customSQL;

	private volatile DorsaJournalArticleConvertConfiguration
		_dorsaJournalArticleConvertConfiguration;

}