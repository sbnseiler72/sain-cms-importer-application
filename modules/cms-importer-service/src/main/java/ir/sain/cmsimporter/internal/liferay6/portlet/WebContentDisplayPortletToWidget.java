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

package ir.sain.cmsimporter.internal.liferay6.portlet;

import com.liferay.fragment.util.configuration.FragmentEntryConfigurationParser;
import com.liferay.headless.delivery.dto.v1_0.Fragment;
import com.liferay.headless.delivery.dto.v1_0.FragmentField;
import com.liferay.headless.delivery.dto.v1_0.FragmentImage;
import com.liferay.headless.delivery.dto.v1_0.FragmentStyle;
import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.headless.delivery.dto.v1_0.PageFragmentInstanceDefinition;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.constants.JournalMapConstants;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.LayoutMapLocalService;
import ir.sain.cmsimporter.util.XMLLUtil;

import java.io.IOException;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.portlet.PortletPreferences;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration"
	},
	immediate = true,
	property = "liferay6.portlet.key=" + WebContentDisplayPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class WebContentDisplayPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY = "56";

	public static final String WIDGET_KEY = StringPool.BLANK;

	public String getConfiguration() {
		return JSONUtil.put(
			"fieldSets",
			JSONUtil.putAll(
				JSONUtil.put(
					"fields",
					JSONUtil.putAll(
						JSONUtil.put(
							"label", "content-display"
						).put(
							"name", "itemSelector"
						).put(
							"type", "itemSelector"
						).put(
							"typeOptions",
							JSONUtil.put("enableSelectTemplate", true)
						))))
		).toString();
	}

	@Override
	public PageElement[] getElementDefinition(
			String srcPortletId, String srcPortletPreferences,
			long sourceCompanyId, LayoutMap layoutMap,
			OrganizationMap organizationMap, Locale locale,
			StringBuffer logBuffer)
		throws ClassNotFoundException, IOException, JSONException,
			   SQLException {

		PortletPreferences portletPreferences = getPortletPreferences(
			srcPortletPreferences);

		PageElement[] pageElements = {};

		if (_liferay6Configuration.enablePortletTitle()) {
			pageElements = addTitlePageElement(
				srcPortletPreferences, pageElements, locale);
		}

		String articleId = portletPreferences.getValue("articleId", "");
		String groupId = portletPreferences.getValue("groupId", "");

		long classPK = 0;
		String title = "";

		if (Validator.isNotNull(articleId) && Validator.isNotNull(groupId)) {
			List<HashMap<String, Object>> journalArticleList =
				liferay6Finder.findJournalArticle(
					sourceCompanyId, groupId, articleId);

			if (!journalArticleList.isEmpty()) {
				HashMap<String, Object> journalArticle = journalArticleList.get(
					0);

				long resourcePrimaryKey = (long)journalArticle.get(
					"resourceprimkey");

				String structureId = (String)journalArticle.get("structureid");

				String content = (String)journalArticle.get("content");

				if (!ArrayUtil.contains(
						XMLLUtil.getAvailableLocals(content),
						LanguageUtil.getLanguageId(locale))) {

					return null;
				}

				_log.info(
					"Journal Article found with resourceprimkey: " +
						resourcePrimaryKey);

				List<JournalMap> journalMapList =
					_journalMapLocalService.getJournalMapBYSJ_S(
						String.valueOf(resourcePrimaryKey),
						JournalMapConstants.STATUS_CONVERTED);

				if (journalMapList.isEmpty()) {
					_log.warn("Journal map does not found");
					logBuffer.append(
						"The Journal Article has not been converted with " +
							"articleId: ");
					logBuffer.append(articleId);
					logBuffer.append(" And groupId: ");
					logBuffer.append(groupId);
					logBuffer.append(" And structureId: " + structureId);
				}
				else {
					if (journalMapList.size() > 1) {
						_log.error("More than one journal map founded!");
					}
					else {
						JournalMap journalMap = journalMapList.get(0);

						classPK = journalMap.getDesJournalId();

						JournalArticle journalArticle1 =
							JournalArticleLocalServiceUtil.fetchLatestArticle(
								classPK);

						if (journalArticle1 != null) {
							title = journalArticle1.getTitle(
								LocaleUtil.getSiteDefault(), true);
						}
					}
				}
			}
		}
		else {
			_log.info(
				"Journal Article does not found with articleId: " + articleId +
					" groupId: " + groupId);
		}

		PageElement pageElement = new PageElement();

		pageElement.setType(PageElement.Type.create("Fragment"));

		Fragment fragment = new Fragment();

		fragment.setKey(
			"com.liferay.fragment.internal.renderer." +
				"ContentObjectFragmentRenderer");

		PageFragmentInstanceDefinition pageFragmentInstanceDefinition =
			new PageFragmentInstanceDefinition();

		pageFragmentInstanceDefinition.setFragment(fragment);

		if (classPK > 0) {
			HashMap<String, Object> configMap = new HashMap<>();
			long classNameId = _classNameLocalService.getClassNameId(
				"com.liferay.journal.model.JournalArticle");

			configMap.put(
				"itemSelector",
				JSONUtil.put(
					"className", "com.liferay.journal.model.JournalArticle"
				).put(
					"classNameId", classNameId
				).put(
					"classPK", classPK
				).put(
					"title", title
				));

			pageFragmentInstanceDefinition.setFragmentConfig(configMap);
		}

		FragmentStyle fragmentStyle = new FragmentStyle();
		FragmentImage fragmentImage = new FragmentImage();

		pageFragmentInstanceDefinition.setFragmentViewports(
			() -> getFragmentViewPorts());

		pageFragmentInstanceDefinition.setFragmentFields(new FragmentField[0]);

		fragmentStyle.setBackgroundFragmentImage(fragmentImage);

		pageElement.setDefinition(pageFragmentInstanceDefinition);

		pageElements = ArrayUtil.append(pageElements, pageElement);

		for (PageElement element : pageElements) {
			_log.info(element.toString());
		}

		return pageElements;
	}

	@Override
	public String getKEY() {
		return PORTLET_KEY;
	}

	@Override
	public String getWidgetKey() {
		return WIDGET_KEY;
	}

	@Override
	public void postConvert(
		String srcPortletId, String srcPortletPreferences, long sourceCompanyId,
		LayoutMap layoutMap, OrganizationMap organizationMap,
		Map<Long, String> srcClassNameIdMap, long portletPreferencesId,
		StringBuffer logBuffer) {
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		_liferay6JournalArticleConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6JournalArticleConfiguration.class, properties);
		_liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
		liferay6Finder = liferay6FinderUtils.getFinder();
	}

	@Reference
	protected FragmentEntryConfigurationParser fragmentEntryConfigurationParser;

	protected Liferay6Finder liferay6Finder;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private static final Log _log = LogFactoryUtil.getLog(
		WebContentDisplayPortletToWidget.class);

	@Reference
	private ClassNameLocalService _classNameLocalService;

	@Reference
	private JournalMapLocalService _journalMapLocalService;

	@Reference
	private LayoutLocalService _layoutLocalService;

	@Reference
	private LayoutMapLocalService _layoutMapLocalService;

	private volatile Liferay6Configuration _liferay6Configuration;
	private volatile Liferay6JournalArticleConfiguration
		_liferay6JournalArticleConfiguration;

}