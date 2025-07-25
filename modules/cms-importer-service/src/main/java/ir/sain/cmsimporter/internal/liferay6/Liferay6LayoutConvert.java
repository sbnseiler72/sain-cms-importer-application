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

package ir.sain.cmsimporter.internal.liferay6;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.liferay.counter.kernel.service.CounterLocalService;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.fragment.model.FragmentEntryLink;
import com.liferay.fragment.service.FragmentEntryLinkLocalService;
import com.liferay.headless.delivery.dto.v1_0.Fragment;
import com.liferay.headless.delivery.dto.v1_0.FragmentField;
import com.liferay.headless.delivery.dto.v1_0.FragmentImage;
import com.liferay.headless.delivery.dto.v1_0.FragmentStyle;
import com.liferay.headless.delivery.dto.v1_0.FragmentViewport;
import com.liferay.headless.delivery.dto.v1_0.FragmentViewportStyle;
import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.headless.delivery.dto.v1_0.PageFragmentInstanceDefinition;
import com.liferay.layout.model.LayoutClassedModelUsage;
import com.liferay.layout.page.template.importer.LayoutPageTemplatesImporter;
import com.liferay.layout.page.template.model.LayoutPageTemplateStructure;
import com.liferay.layout.page.template.service.LayoutPageTemplateStructureLocalService;
import com.liferay.layout.responsive.ViewportSize;
import com.liferay.layout.service.LayoutClassedModelUsageLocalService;
import com.liferay.layout.util.LayoutCopyHelper;
import com.liferay.layout.util.structure.FragmentStyledLayoutStructureItem;
import com.liferay.layout.util.structure.LayoutStructure;
import com.liferay.layout.util.structure.LayoutStructureItem;
import com.liferay.layout.util.template.LayoutTypeSettingsInspectorUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.petra.xml.XMLUtil;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.LayoutFriendlyURLsException;
import com.liferay.portal.kernel.exception.NoSuchLayoutException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.json.JSONSerializer;
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.LayoutConstants;
import com.liferay.portal.kernel.model.Portlet;
import com.liferay.portal.kernel.model.PortletPreferences;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.portlet.PortletIdCodec;
import com.liferay.portal.kernel.portlet.PortletPreferencesFactoryUtil;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.service.PortletLocalService;
import com.liferay.portal.kernel.service.PortletPreferencesLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.ListUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PortletKeys;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.UnicodeProperties;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.workflow.WorkflowConstants;
import com.liferay.segments.constants.SegmentsEntryConstants;
import com.liferay.segments.criteria.Criteria;
import com.liferay.segments.criteria.CriteriaSerializer;
import com.liferay.segments.model.SegmentsEntry;
import com.liferay.segments.model.SegmentsExperience;
import com.liferay.segments.service.SegmentsEntryLocalService;
import com.liferay.segments.service.SegmentsExperienceLocalService;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.layout.template.LayoutTemplateAccordionTabGridMap;
import ir.sain.cmsimporter.internal.liferay6.layout.template.LayoutTemplateMultiTab1GridMap;
import ir.sain.cmsimporter.internal.liferay6.layout.template.LayoutTemplateMultiTabBootstrapGridMap;
import ir.sain.cmsimporter.internal.liferay6.layout.template.LayoutTemplateMultiTabGridMap;
import ir.sain.cmsimporter.liferay6.layout.template.LayoutTemplateGridMap;
import ir.sain.cmsimporter.liferay6.layout.template.LayoutTemplateGridMapTracker;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMapTracker;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.LayoutMapLocalService;
import ir.sain.cmsimporter.util.CSVReportUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;

import java.io.FileNotFoundException;
import java.io.IOException;

import java.sql.SQLException;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;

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
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + Liferay6LayoutConvert.KEY
	},
	service = ConvertProcess.class
)
public class Liferay6LayoutConvert extends BaseConvertProcess {

	public static final String KEY = "liferay6-layout";

	public static final int[] LIFERAY_6_INSTANCE_PORTLETS = {
		101, 56, 85, 3, 110, 118, 39, 71, 59
	};

	public static final int[] LIFERAY_6_NONE_INSTANCE_PORTLETS = {
		103, 82, 145, 86, 15, 87, 3, 20, 113, 101, 49, 8, 33, 58, 29, 11, 23,
		56, 88, 28, 31, 119, 167, 166, 25, 154, 110, 144, 36
	};

	public static final Map<String, String> portlet7To6Map =
		new HashMap<String, String>() {
			{
				put(
					"com_liferay_asset_publisher_web_portlet" +
						"_AssetPublisherPortlet",
					"101");
			}
		};
	public static final Map<String, String> portletNamesMap =
		new HashMap<String, String>() {
			{
				put("portlet-2", "My Account");
				put("portlet-10", "Address Book");
				put("portlet-11", "Directory");
				put("portlet-15", "Web Content");
				put("portlet-16", "Currency Converter");
				put("portlet-17", "CSZ Search");
				put("portlet-18", "Maps");
				put("portlet-19", "Message Boards");
				put("portlet-20", "Documents and Media");
				put("portlet-23", "Dictionary");
				put("portlet-25", "Polls");
				put("portlet-26", "Translator");
				put("portlet-27", "Unit Converter");
				put("portlet-28", "Bookmarks");
				put("portlet-29", "My Sites");
				put("portlet-30", "Network Utilities");
				put("portlet-31", "Media Gallery");
				put("portlet-33", "Blogs");
				put("portlet-34", "Shopping");
				put("portlet-36", "Wiki");
				put("portlet-39", "RSS");
				put("portlet-48", "IFrame");
				put("portlet-49", "Site Redirector");
				put("portlet-54", "Wiki Display");
				put("portlet-56", "Web Content Display");
				put("portlet-58", "Sign In");
				put("portlet-59", "Polls Display");
				put("portlet-61", "Loan Calculator");
				put("portlet-62", "Web Content List");
				put("portlet-64", "Recent Downloads");
				put("portlet-66", "Web Proxy");
				put("portlet-67", "Amazon Rankings");
				put("portlet-69", "Hello Laszlo");
				put("portlet-70", "Password Generator");
				put("portlet-71", "Navigation");
				put("portlet-73", "Breadcrumb");
				put("portlet-77", "Web Content Search");
				put("portlet-78", "Comic");
				put("portlet-80", "Organization Admin");
				put("portlet-82", "Language");
				put("portlet-83", "Alerts");
				put("portlet-84", "Announcements");
				put("portlet-85", "Site Map");
				put("portlet-86", "Portlet Configuration");
				put("portlet-87", "Layout Configuration");
				put("portlet-88", "Manage Pages");
				put("portlet-90", "Portal");
				put("portlet-97", "Quick Note");
				put("portlet-98", "Software Catalog");
				put("portlet-99", "Tags");
				put("portlet-100", "Invitation");
				put("portlet-101", "Asset Publisher");
				put("portlet-102", "XSL Content");
				put("portlet-104", "Update Manager");
				put("portlet-107", "Page Comments");
				put("portlet-108", "Page Ratings");
				put("portlet-110", "Documents and Media Display");
				put("portlet-111", "Plugin Installer");
				put("portlet-112", "OpenID Sign In");
				put("portlet-113", "Portlet CSS");
				put("portlet-114", "Recent Bloggers");
				put("portlet-115", "Blogs Aggregator");
				put("portlet-116", "Activities");
				put("portlet-118", "Nested Portlets");
				put("portlet-120", "Tasks");
				put("portlet-121", "Requests");
				put("portlet-122", "Categories Navigation");
				put("portlet-124", "Social");
				put("portlet-125", "Users and Organizations");
				put("portlet-127", "User Groups");
				put("portlet-128", "Roles");
				put("portlet-129", "Password Policies");
				put("portlet-130", "Portal Settings");
				put("portlet-131", "Monitoring");
				put("portlet-132", "Plugins Configuration");
				put("portlet-133", "Portlet Sharing");
				put("portlet-134", "Sites");
				put("portlet-135", "Portal Instances");
				put("portlet-136", "Plugins Installation");
				put("portlet-137", "Server Administration");
				put("portlet-139", "Custom Fields");
				put("portlet-140", "My Pages");
				put("portlet-141", "Tags Navigation");
				put("portlet-142", "Flags");
				put("portlet-143", "Page Flags");
				put("portlet-144", "Ratings");
				put("portlet-145", "Dockbar");
				put("portlet-146", "Page Templates");
				put("portlet-147", "Categories");
				put("portlet-148", "Tag Cloud");
				put("portlet-149", "Site Templates");
				put("portlet-150", "Workflow Tasks");
				put("portlet-151", "Workflow");
				put("portlet-152", "Workflow Configuration");
				put("portlet-153", "My Workflow Tasks");
				put("portlet-154", "Wiki");
				put("portlet-156", "Site Pages");
				put("portlet-157", "Submissions");
				put("portlet-158", "My Submissions");
				put("portlet-161", "Blogs");
				put("portlet-162", "Message Boards");
				put("portlet-164", "Fast Sign In");
				put("portlet-165", "Site Settings");
				put("portlet-166", "Dynamic Data Mapping");
				put("portlet-167", "Dynamic Data Lists");
				put("portlet-168", "Library");
				put("portlet-169", "Dynamic Data List Display");
				put("portlet-171", "Metadata Set Admin");
				put("portlet-173", "Recent Content");
				put("portlet-174", "Site Memberships");
				put("portlet-175", "Related Assets");
				put("portlet-176", "License Manager");
				put("portlet-177", "Mobile Device Rules");
				put("portlet-178", "Mobile Device Rules");
				put("portlet-179", "Social Activity");
				put("portlet-180", "User Statistics");
				put("portlet-181", "Group Statistics");
				/*put("portlet-2", "My Account");*/
				put("portlet-3", "Search");
				put("portlet-8", "Calendar");
				put("portlet-9", "Admin");
				put("portlet-10", "Address Book");
				put("portlet-11", "Directory");
				put("portlet-15", "Web Content");
				put("portlet-16", "Currency Converter");
				put("portlet-17", "CSZ Search");
				put("portlet-18", "Maps");
				put("portlet-19", "Message Boards");
				put("portlet-20", "Documents and Media");
				put("portlet-23", "Dictionary");
				put("portlet-25", "Polls");
				put("portlet-26", "Translator");
				put("portlet-27", "Unit Converter");
				put("portlet-28", "Bookmarks");
				put("portlet-29", "My Sites");
				put("portlet-30", "Network Utilities");
				put("portlet-31", "Media Gallery");
				put("portlet-33", "Blogs");
				put("portlet-34", "Shopping");
				put("portlet-36", "Wiki");
				put("portlet-39", "RSS");
				put("portlet-48", "IFrame");
				put("portlet-49", "Site Redirector");
				put("portlet-54", "Wiki Display");
				put("portlet-56", "Web Content Display");
				put("portlet-58", "Sign In");
				put("portlet-59", "Polls Display");
				put("portlet-61", "Loan Calculator");
				put("portlet-62", "Web Content List");
				put("portlet-64", "Recent Downloads");
				put("portlet-66", "Web Proxy");
				put("portlet-67", "Amazon Rankings");
				put("portlet-69", "Hello Laszlo");
				put("portlet-70", "Password Generator");
				put("portlet-71", "Navigation");
				put("portlet-73", "Breadcrumb");
				put("portlet-77", "Web Content Search");
				put("portlet-78", "Comic");
				put("portlet-80", "Organization Admin");
				put("portlet-82", "Language");
				put("portlet-83", "Alerts");
				put("portlet-84", "Announcements");
				put("portlet-85", "Site Map");
				put("portlet-86", "Portlet Configuration");
				put("portlet-87", "Layout Configuration");
				put("portlet-88", "Manage Pages");
				put("portlet-90", "Portal");
				put("portlet-97", "Quick Note");
				put("portlet-98", "Software Catalog");
				put("portlet-99", "Tags");
				put("portlet-100", "Invitation");
				put("portlet-101", "Asset Publisher");
				put("portlet-102", "XSL Content");
				put("portlet-104", "Update Manager");
				put("portlet-107", "Page Comments");
				put("portlet-108", "Page Ratings");
				put("portlet-110", "Documents and Media Display");
				put("portlet-111", "Plugin Installer");
				put("portlet-112", "OpenID Sign In");
				put("portlet-113", "Portlet CSS");
				put("portlet-114", "Recent Bloggers");
				put("portlet-115", "Blogs Aggregator");
				put("portlet-116", "Activities");
				put("portlet-118", "Nested Portlets");
				put("portlet-120", "Tasks");
				put("portlet-121", "Requests");
				put("portlet-122", "Categories Navigation");
				put("portlet-124", "Social");
				put("portlet-125", "Users and Organizations");
				put("portlet-127", "User Groups");
				put("portlet-128", "Roles");
				put("portlet-129", "Password Policies");
				put("portlet-130", "Portal Settings");
				put("portlet-131", "Monitoring");
				put("portlet-132", "Plugins Configuration");
				put("portlet-133", "Portlet Sharing");
				put("portlet-134", "Sites");
				put("portlet-135", "Portal Instances");
				put("portlet-136", "Plugins Installation");
				put("portlet-137", "Server Administration");
				put("portlet-139", "Custom Fields");
				put("portlet-140", "My Pages");
				put("portlet-141", "Tags Navigation");
				put("portlet-142", "Flags");
				put("portlet-143", "Page Flags");
				put("portlet-144", "Ratings");
				put("portlet-145", "Dockbar");
				put("portlet-146", "Page Templates");
				put("portlet-147", "Categories");
				put("portlet-148", "Tag Cloud");
				put("portlet-149", "Site Templates");
				put("portlet-150", "Workflow Tasks");
				put("portlet-151", "Workflow");
				put("portlet-152", "Workflow Configuration");
				put("portlet-153", "My Workflow Tasks");
				put("portlet-154", "Wiki");
				put("portlet-156", "Site Pages");
				put("portlet-157", "Submissions");
				put("portlet-158", "My Submissions");
				put("portlet-161", "Blogs");
				put("portlet-162", "Message Boards");
				put("portlet-164", "Fast Sign In");
				put("portlet-165", "Site Settings");
				put("portlet-166", "Dynamic Data Mapping");
				put("portlet-167", "Dynamic Data Lists");
				put("portlet-168", "Library");
				put("portlet-169", "Dynamic Data List Display");
				put("portlet-171", "Metadata Set Admin");
				put("portlet-173", "Recent Content");
				put("portlet-174", "Site Memberships");
				put("portlet-175", "Related Assets");
				put("portlet-176", "License Manager");
				put("portlet-177", "Mobile Device Rules");
				put("portlet-178", "Mobile Device Rules");
				put("portlet-179", "Social Activity");
				put("portlet-180", "User Statistics");
				put("portlet-181", "Group Statistics");
			}
		};

	@Override
	public String getConfigurationMVCRenderCommand() {
		return null;
	}

	public String getKey() {
		return KEY;
	}

	public Map<String, Object> getPortletTitle(String portletPreferences) {
		HashMap<String, Object> result = new HashMap<>();

		for (Locale curLocale :
				LanguageUtil.getAvailableLocales(
					organizationMap.getDesGroupId())) {

			String languageId = LocaleUtil.toLanguageId(curLocale);

			javax.portlet.PortletPreferences preferences =
				getPortletPreferences(portletPreferences);

			String value = preferences.getValue(
				"portletSetupTitle_" + languageId, "");

			if (Validator.isNotNull(value)) {
				result.put(languageId, value);
			}
		}

		return result;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
		liferay6DocumentConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6DocumentConvertConfiguration.class, properties);
	}

	protected PageElement[] addTitlePageElement(
			String srcPortletPreferences, PageElement[] pageElements)
		throws IOException, JSONException {

		Map<String, Object> portletTitleMap = getPortletTitle(
			srcPortletPreferences);

		if (!portletTitleMap.isEmpty()) {
			return ArrayUtil.append(
				pageElements,
				getPortletTitleElementDefinition(portletTitleMap));
		}

		return pageElements;
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.info("Do Convert Layout");

		this.organizationMap = organizationMap;

		_layoutConvertErrorCSVReport = _getCSVReportUtil("layouts-error");
		_layoutConvertSuccessCSVReport = _getCSVReportUtil("layouts-success");
		_portletConvertCSVReport = _getCSVReportUtil("pre-portlets");
		_portletPostConvertCSVReport = _getCSVReportUtil("post-portlets");

		_log.warn(
			"organizationMap.getSrcURL() = " + organizationMap.getSrcURL());
		_log.warn("organizationMap.getTitle() = " + organizationMap.getTitle());

		long sourceCompanyId = liferay6Configuration.sourceCompanyId();

		//      Convert all layouts from source organization

		_createServiceContext(organizationMap.getDesGroupId());

		try {
			_convertLayouts(sourceCompanyId);
		}
		catch (Exception exception) {
			_log.error(exception);
		}
		finally {
			_layoutConvertErrorCSVReport.close();
			_portletConvertCSVReport.close();
			_portletPostConvertCSVReport.close();
			_layoutConvertSuccessCSVReport.close();
		}
	}

	protected FragmentViewport[] getFragmentViewPorts() {
		List<FragmentViewport> fragmentViewports = new ArrayList<>();

		FragmentViewport mobileLandscapeFragmentViewportStyle =
			_toFragmentViewportStyle(ViewportSize.MOBILE_LANDSCAPE);

		if (mobileLandscapeFragmentViewportStyle != null) {
			fragmentViewports.add(mobileLandscapeFragmentViewportStyle);
		}

		FragmentViewport portraitMobileFragmentViewportStyle =
			_toFragmentViewportStyle(ViewportSize.PORTRAIT_MOBILE);

		if (portraitMobileFragmentViewportStyle != null) {
			fragmentViewports.add(portraitMobileFragmentViewportStyle);
		}

		FragmentViewport tabletFragmentViewportStyle = _toFragmentViewportStyle(
			ViewportSize.TABLET);

		if (tabletFragmentViewportStyle != null) {
			fragmentViewports.add(tabletFragmentViewportStyle);
		}

		if (ListUtil.isEmpty(fragmentViewports)) {
			return null;
		}

		return fragmentViewports.toArray(new FragmentViewport[0]);
	}

	protected javax.portlet.PortletPreferences getPortletPreferences(
		String portletPreferences) {

		return PortletPreferencesFactoryUtil.fromDefaultXML(portletPreferences);
	}

	protected PageElement getPortletTitleElementDefinition(
			Map<String, Object> portletTitleMap)
		throws IOException, JSONException {

		return _objectMapper.readValue(
			_getPortletTitleElementDefinition(portletTitleMap),
			PageElement.class);
	}

	@Override
	protected void revertConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		List<LayoutMap> layoutMaps = _layoutMapLocalService.getLayoutMaps(
			organizationMap.getSrcGroupId());

		LayoutMap firstLayoutMap = null;

		for (LayoutMap layoutMap : layoutMaps) {
			if (_isFirstLayout(layoutMap) && (firstLayoutMap == null)) {
				_log.info("It is first layout");
				firstLayoutMap = layoutMap;

				continue;
			}

			_deleteLayoutMap(layoutMap);
		}

		if (firstLayoutMap != null) {
			_deleteLayoutMap(firstLayoutMap);
		}

		_log.error("Finish Revert layouts");
	}

	@Reference(unbind = "-")
	protected void setDocumentMapLocalService(
		DocumentMapLocalService documentMapLocalService) {

		this.documentMapLocalService = documentMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
	}

	@Reference
	protected DLAppLocalService dlAppLocalService;

	@Reference
	protected DocumentMapLocalService documentMapLocalService;

	protected volatile Liferay6Configuration liferay6Configuration;

	//  Todo: replace with configuration

	protected volatile Liferay6DocumentConvertConfiguration
		liferay6DocumentConvertConfiguration;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	protected OrganizationMap organizationMap;

	@Reference
	protected SBUFinderUtils sbuFinderUtils;

	private Layout _addLayout(
			Layout desParentLayout, String friendlyURL, String name,
			String title, String description, String type, boolean hidden,
			boolean privateLayout)
		throws PortalException {

		Map<Locale, String> friendlyURLMap = new HashMap<>();

		if (Validator.isNotNull(friendlyURL)) {
			friendlyURLMap = HashMapBuilder.put(
				LocaleUtil.getSiteDefault(), friendlyURL
			).build();
		}

		return _layoutLocalService.addLayout(
			_serviceContext.getUserId(), _serviceContext.getScopeGroupId(),
			privateLayout,
			(desParentLayout == null) ?
				LayoutConstants.DEFAULT_PARENT_LAYOUT_ID :
					desParentLayout.getLayoutId(),
			_getLocalized(name, "Name"), _getLocalized(title, "Title"),
			_getLocalized(description, "Description"), new HashMap<>(),
			new HashMap<>(), type, null, hidden, false, friendlyURLMap,
			_serviceContext);
	}

	private Layout _addLayout(
			long sourceCompanyId, Layout desParentLayout, String path,
			HashMap<String, Object> layout, String friendlyURL, long plid,
			String srcType, String name)
		throws ClassNotFoundException, PortalException, SQLException {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		Layout destLayout = null;
		String title = (String)layout.get("title");
		String description = (String)layout.get("description");

		String typesettings = (String)layout.get("typesettings");

		_log.info("TypeSettings: " + typesettings);

		UnicodeProperties themeSettingsUnicodeProperties =
			new UnicodeProperties(true);

		themeSettingsUnicodeProperties.fastLoad(typesettings);

		String url = (String)layout.get("url");

		boolean hidden = getBooleanValue(layout.get("hidden_"), false);

		boolean privateLayout = getBooleanValue(
			layout.get("privatelayout"), false);

		String defaultURLLocaleValue;

		if (liferay6Configuration.sourceLiferayVersion() == 6.2) {
			defaultURLLocaleValue = _getTypeSettingValue(typesettings, "url");
		}
		else {
			defaultURLLocaleValue = _getDefaultLocaleValue(url, "Url");
		}

		if (Validator.isNotNull(defaultURLLocaleValue)) {
			defaultURLLocaleValue =
				Liferay6BaseJournalConvert.getLiferayFileLink(
					defaultURLLocaleValue, true);
		}

		long layoutId = (long)layout.get("layoutid");

		_log.info("Source Type " + srcType);

		String desType = srcType;

		List<HashMap<String, Object>> childLayouts = liferay6Finder.findLayouts(
			sourceCompanyId, organizationMap.getSrcGroupId(), null, layoutId);

		boolean linkLayout = false;

		if (srcType.equals(LayoutConstants.TYPE_URL) ||
			srcType.equals(LayoutConstants.TYPE_LINK_TO_LAYOUT)) {

			linkLayout = true;
		}

		if (!childLayouts.isEmpty() && linkLayout) {
			desType = "node";
		}

		if (desType.equals(LayoutConstants.TYPE_PORTLET)) {
			desType = LayoutConstants.TYPE_CONTENT;
		}

		try {
			try {
				destLayout = _addLayout(
					desParentLayout, friendlyURL, name, title, description,
					desType, hidden, privateLayout);
			}
			catch (LayoutFriendlyURLsException layoutFriendlyURLsException) {
				destLayout = _addLayout(
					desParentLayout, null, name, title, description, desType,
					hidden, privateLayout);

				_layoutConvertErrorCSVReport.addRecord(
					CSVReportUtil.createHyperLink(
						_getDestLayoutURL(
							destLayout.getFriendlyURL(
								LocaleUtil.getDefault()))),
					CSVReportUtil.createHyperLink(
						_getSrcLayoutURL(friendlyURL)),
					destLayout.getName(LocaleUtil.getDefault()), desType,
					srcType, "Layout friendly URL error");
			}

			if (Validator.isNotNull(defaultURLLocaleValue) &&
				srcType.equals(LayoutConstants.TYPE_URL)) {

				_log.info("URL set to: " + url);

				UnicodeProperties typeSettingsUnicodeProperties =
					destLayout.getTypeSettingsProperties();

				typeSettingsUnicodeProperties.setProperty(
					"url", defaultURLLocaleValue);

				destLayout = _layoutLocalService.updateLayout(
					_serviceContext.getScopeGroupId(),
					destLayout.isPrivateLayout(), destLayout.getLayoutId(),
					typeSettingsUnicodeProperties.toString());
			}

			Layout draftLayout = destLayout.fetchDraftLayout();

			if (draftLayout != null) {
				destLayout = _layoutCopyHelper.copyLayout(
					draftLayout, destLayout);

				_layoutLocalService.updateStatus(
					destLayout.getUserId(), draftLayout.getPlid(),
					WorkflowConstants.STATUS_APPROVED, _serviceContext);
			}

			_layoutLocalService.updateStatus(
				destLayout.getUserId(), destLayout.getPlid(),
				WorkflowConstants.STATUS_APPROVED, _serviceContext);

			_layoutMapLocalService.addLayoutMap(
				organizationMap.getSrcGroupId(),
				organizationMap.getDesGroupId(), plid, destLayout.getPlid(),
				_serviceContext);

			_log.info(
				"Layout successfully converted: " +
					_getLayoutLog(friendlyURL, name, path));

			String destLayoutType = destLayout.getType();

			if (linkLayout &&
				destLayoutType.equals(LayoutConstants.TYPE_CONTENT)) {

				_layoutConvertErrorCSVReport.addRecord(
					CSVReportUtil.createHyperLink(
						_getDestLayoutURL(
							destLayout.getFriendlyURL(
								LocaleUtil.getDefault()))),
					CSVReportUtil.createHyperLink(
						_getSrcLayoutURL(friendlyURL)),
					destLayout.getName(LocaleUtil.getDefault()), desType,
					srcType, "Change layout srcType to Content", url);
			}

			if (Validator.isNull(defaultURLLocaleValue) &&
				Validator.isNotNull(url) && linkLayout) {

				_log.warn(
					"We can not get default url locale value for: " + url);
				_layoutConvertErrorCSVReport.addRecord(
					CSVReportUtil.createHyperLink(
						_getDestLayoutURL(
							destLayout.getFriendlyURL(
								LocaleUtil.getDefault()))),
					CSVReportUtil.createHyperLink(
						_getSrcLayoutURL(friendlyURL)),
					destLayout.getName(LocaleUtil.getDefault()), desType,
					srcType, "Problem in URL", url);
			}

			_layoutConvertSuccessCSVReport.addRecord(
				CSVReportUtil.createHyperLink(
					_getDestLayoutURL(
						destLayout.getFriendlyURL(LocaleUtil.getDefault()))),
				CSVReportUtil.createHyperLink(_getSrcLayoutURL(friendlyURL)),
				destLayout.getName(LocaleUtil.getDefault()), desType, srcType);
		}
		catch (Exception exception) {
			_log.info("Layout name: " + name);
			_log.info("Layout path: " + path);
			_log.info("Layout friendly URL: " + friendlyURL);

			_log.error(
				"Failed to converted: " +
					_getLayoutLog(friendlyURL, name, path));
			_layoutConvertErrorCSVReport.addRecord(
				"",
				CSVReportUtil.createHyperLink(_getSrcLayoutURL(friendlyURL)),
				"", srcType, desType, "Failed to converted layout");

			_log.error(exception);
		}

		return destLayout;
	}

	private void _addNewSegmentExperience(
			Layout tempLayout, Layout targetLayout, Locale locale, int priority)
		throws Exception {

		SegmentsEntry segmentsEntry = _addOrGetSegmentsEntry(locale);

		SegmentsExperience segmentsExperience =
			_segmentsExperienceLocalService.addSegmentsExperience(
				segmentsEntry.getSegmentsEntryId(),
				_classNameLocalService.getClassNameId(Layout.class.getName()),
				targetLayout.getPlid(),
				Collections.singletonMap(
					LocaleUtil.getSiteDefault(), locale.getDisplayName()),
				priority, true, _getServiceContext(targetLayout.getGroupId()));

		LayoutPageTemplateStructure layoutPageTemplateStructure =
			_layoutPageTemplateStructureLocalService.
				fetchLayoutPageTemplateStructure(
					tempLayout.getGroupId(), tempLayout.getPlid(), true);

		List<FragmentEntryLink> fragmentEntryLinks =
			_fragmentEntryLinkLocalService.getFragmentEntryLinksByPlid(
				tempLayout.getGroupId(), tempLayout.getPlid());

		Stream<FragmentEntryLink> stream = fragmentEntryLinks.stream();

		Map<Long, FragmentEntryLink> fragmentEntryLinkMap = stream.collect(
			Collectors.toMap(
				FragmentEntryLink::getFragmentEntryLinkId,
				fragmentEntryLink -> fragmentEntryLink));

		_copyLayoutPageTemplateStructureExperience(
			layoutPageTemplateStructure, 0, targetLayout, fragmentEntryLinkMap,
			segmentsExperience.getSegmentsExperienceId(),
			_getServiceContext(targetLayout.getGroupId()));

		List<LayoutClassedModelUsage> sourceLayoutLayoutClassedModelUsages =
			_layoutClassedModelUsageLocalService.
				getLayoutClassedModelUsagesByPlid(targetLayout.getPlid());

		_deleteLayoutClassedModelUsages(
			sourceLayoutLayoutClassedModelUsages, targetLayout);

		List<LayoutClassedModelUsage> targetLayoutLayoutClassedModelUsages =
			_layoutClassedModelUsageLocalService.
				getLayoutClassedModelUsagesByPlid(targetLayout.getPlid());

		for (LayoutClassedModelUsage sourceLayoutLayoutClassedModelUsage :
				sourceLayoutLayoutClassedModelUsages) {

			if (!_hasLayoutClassedModelUsage(
					targetLayoutLayoutClassedModelUsages,
					sourceLayoutLayoutClassedModelUsage)) {

				_layoutClassedModelUsageLocalService.addLayoutClassedModelUsage(
					sourceLayoutLayoutClassedModelUsage.getGroupId(),
					sourceLayoutLayoutClassedModelUsage.getClassNameId(),
					sourceLayoutLayoutClassedModelUsage.getClassPK(),
					sourceLayoutLayoutClassedModelUsage.getContainerKey(),
					sourceLayoutLayoutClassedModelUsage.getContainerType(),
					targetLayout.getPlid(),
					_getServiceContext(targetLayout.getGroupId()));
			}
		}
	}

	private SegmentsEntry _addOrGetSegmentsEntry(Locale locale)
		throws Exception {

		String segmentEntryName = locale.getDisplayName() + " Convert";

		Group globalGroup = _groupLocalService.getCompanyGroup(
			organizationMap.getCompanyId());

		List<SegmentsEntry> segmentsEntries =
			_segmentsEntryLocalService.getSegmentsEntries(
				globalGroup.getGroupId(), true, -1, -1, null);

		for (SegmentsEntry segmentsEntry : segmentsEntries) {
			String name = segmentsEntry.getName(LocaleUtil.getDefault(), true);

			if (name.equals(segmentEntryName)) {
				return segmentsEntry;
			}
		}

		String filterString =
			"(languageId eq '" + LanguageUtil.getLanguageId(locale) + "')";

		Criteria criteria = new Criteria();

		criteria.addCriterion(
			Criteria.Type.CONTEXT.getValue(), Criteria.Type.CONTEXT,
			filterString, Criteria.Conjunction.AND);

		return _segmentsEntryLocalService.addSegmentsEntry(
			StringUtil.randomString(), _getFieldLanguageMap(segmentEntryName),
			_getFieldLanguageMap(segmentEntryName), true,
			CriteriaSerializer.serialize(criteria),
			SegmentsEntryConstants.SOURCE_DEFAULT, User.class.getName(),
			_getServiceContext(globalGroup.getGroupId()));
	}

	private Layout _addOrGetTempLayout(long groupId, long userId)
		throws Exception {

		String layoutName = "CONVERT_TEMP_LAYOUT";

		String friendlyURL = "/" + layoutName;

		Layout tempLayout = _layoutLocalService.fetchLayoutByFriendlyURL(
			groupId, false, friendlyURL);

		if (tempLayout != null) {
			return tempLayout;
		}

		return _layoutLocalService.addLayout(
			userId, groupId, false, 0, _getFieldLanguageMap(layoutName),
			_getFieldLanguageMap(layoutName), _getFieldLanguageMap(layoutName),
			null, null, LayoutConstants.TYPE_CONTENT, null, true, false,
			_getFieldLanguageMap(friendlyURL), _getServiceContext(groupId));
	}

	private HashMap<String, JSONObject> _buildPageJSONMap(
			LayoutTemplateGridMap layoutTemplateGridMap,
			String layoutTemplateId,
			UnicodeProperties themeSettingsUnicodeProperties,
			LayoutMap layoutMap, long sourceCompanyId,
			String srcLayoutFriendlyURL)
		throws Exception {

		Set<Locale> availableLocales = LanguageUtil.getAvailableLocales(
			organizationMap.getDesGroupId());

		HashMap<String, JSONObject> pageJSONMap = new HashMap<>();

		for (Locale locale : availableLocales) {
			String languageId = LanguageUtil.getLanguageId(locale);

			_log.info("Generate page json for: " + languageId);

			JSONObject pageJSONObject = JSONFactoryUtil.createJSONObject(
				layoutTemplateGridMap.getPageDefinition());

			PageElement pageElement = _renderPortlets(
				layoutTemplateId, true, themeSettingsUnicodeProperties, false,
				layoutMap, null, sourceCompanyId, srcLayoutFriendlyURL, locale);

			JSONSerializer jsonSerializer =
				JSONFactoryUtil.createJSONSerializer();

			jsonSerializer.exclude("*.type", "*.xClassName");

			String pageElementString = jsonSerializer.serializeDeep(
				pageElement);

			pageElementString = StringUtil.replace(
				pageElementString, "typeAsString", "type");

			JSONObject pageElementJSONObject = JSONFactoryUtil.createJSONObject(
				pageElementString);

			pageJSONObject.getJSONObject(
				"pageElement"
			).put(
				"pageElements", JSONUtil.put(pageElementJSONObject)
			);

			pageJSONMap.put(languageId, pageJSONObject);
		}

		return pageJSONMap;
	}

	private void _convertLayouts(long sourceCompanyId) throws Exception {
		_importLayouts(sourceCompanyId, 0, null, 0, "");
		_postLayoutsImport(sourceCompanyId, 0, 0, "");
		_convertPortlets(sourceCompanyId);
		_postConvertPortlets(sourceCompanyId);
	}

	private void _convertPortlets(long sourceCompanyId) throws Exception {
		//		Layout layout = _layoutLocalService.getFriendlyURLLayout(
		//			organizationMap.getDesGroupId(), false, "/archive-news");

		//
		//		LayoutMap layoutMap = _layoutMapLocalService.getLayoutMap(
		//			organizationMap.getDesGroupId(), layout.getPlid());

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<LayoutMap> layoutMaps = _layoutMapLocalService.getLayoutMaps(
			organizationMap.getSrcGroupId());

		int errorCounter = 0;

		for (LayoutMap layoutMap : layoutMaps) {

			//			if (layoutMap.getSrcLayoutId() != 97972) {
			//				_log.warn("Skip " );
			//				continue;
			//			}

			HashMap<String, Object> selLayout = liferay6Finder.findLayout(
				sourceCompanyId, organizationMap.getSrcGroupId(),
				layoutMap.getSrcLayoutId());

			if (selLayout != null) {
				String typesettings = (String)selLayout.get("typesettings");

				String friendlyURL = (String)selLayout.get("friendlyurl");

				String type = (String)selLayout.get("type_");

				if (!type.equals(LayoutConstants.TYPE_PORTLET)) {
					continue;
				}

				UnicodeProperties themeSettingsUnicodeProperties =
					new UnicodeProperties(true);

				themeSettingsUnicodeProperties.fastLoad(typesettings);

				if (friendlyURL.equals("/home")) {
					continue;
				}

				String layoutTemplateId = themeSettingsUnicodeProperties.get(
					"layout-template-id");

				Layout layout = _layoutLocalService.getLayout(
					layoutMap.getDesLayoutId());

				LayoutTemplateGridMap layoutTemplateGridMap =
					_getLayoutTemplateGridMap(layoutTemplateId);

				/*if(!layout.getFriendlyURL(LocaleUtil.getSiteDefault()).
				equals("/history")){
									continue;
								}*/

				_log.info("Src Layout Template ID: " + layoutTemplateId);

				String layoutURL = _getDestLayoutURL(
					layout.getFriendlyURL(LocaleUtil.getDefault()));

				_log.info(
					"Convert portlets in Page: " +
						layout.getName(LocaleUtil.getDefault()) + " from " +
							_getSrcLayoutURL(friendlyURL) + " To: " +
								layoutURL);

				if ((layoutTemplateGridMap == null) ||
					layoutTemplateId.equals(
						LayoutTemplateAccordionTabGridMap.KEY) ||
					layoutTemplateId.equals(
						LayoutTemplateMultiTabBootstrapGridMap.KEY) ||
					layoutTemplateId.equals(
						LayoutTemplateMultiTabGridMap.KEY) ||
					layoutTemplateId.equals(
						LayoutTemplateMultiTab1GridMap.KEY)) {

					_portletConvertCSVReport.addRecord(
						CSVReportUtil.createHyperLink(layoutURL),
						CSVReportUtil.createHyperLink(
							_getSrcLayoutURL(friendlyURL)),
						layout.getName(LocaleUtil.getDefault()),
						"This layout template must convert manually " +
							layoutTemplateId);
					_log.error(
						"There is no LayoutTemplateGridMap for " +
							layoutTemplateId);

					continue;
				}

				try {
					HashMap<String, JSONObject> pageJSONMap = _buildPageJSONMap(
						layoutTemplateGridMap, layoutTemplateId,
						themeSettingsUnicodeProperties, layoutMap,
						sourceCompanyId, friendlyURL);

					_updatePageDefinition(pageJSONMap, layout);
				}
				catch (Exception exception) {
					errorCounter++;
					_portletConvertCSVReport.addRecord(
						CSVReportUtil.createHyperLink(layoutURL),
						CSVReportUtil.createHyperLink(
							_getSrcLayoutURL(friendlyURL)),
						layout.getName(LocaleUtil.getDefault()),
						"Error in convert portlets: " + exception.getMessage(),
						layoutTemplateId);
					_log.error(exception);
				}
			}
		}

		_log.info("Convert portlets with " + errorCounter + " Error");
	}

	private void _copyLayoutPageTemplateStructureExperience(
			LayoutPageTemplateStructure layoutPageTemplateStructure,
			long segmentsExperienceId, Layout targetLayout,
			Map<Long, FragmentEntryLink> fragmentEntryLinkMap,
			long targetSegmentsExperienceId, ServiceContext serviceContext)
		throws Exception {

		String data = layoutPageTemplateStructure.getData(segmentsExperienceId);

		if (Validator.isNull(data)) {
			return;
		}

		JSONObject dataJSONObject = _processDataJSONObject(
			data, targetLayout, fragmentEntryLinkMap,
			targetSegmentsExperienceId, serviceContext);

		_layoutPageTemplateStructureLocalService.
			updateLayoutPageTemplateStructureData(
				targetLayout.getGroupId(), targetLayout.getPlid(),
				targetSegmentsExperienceId, dataJSONObject.toString());
	}

	private void _createServiceContext(long groupId) throws Exception {
		ServiceContext serviceContext = _getServiceContext(groupId);

		_serviceContext = serviceContext;
	}

	private void _deleteLayoutClassedModelUsages(
		List<LayoutClassedModelUsage> sourceLayoutLayoutClassedModelUsages,
		Layout targetLayout) {

		List<LayoutClassedModelUsage> targetLayoutClassedModelUsages =
			_layoutClassedModelUsageLocalService.
				getLayoutClassedModelUsagesByPlid(targetLayout.getPlid());

		for (LayoutClassedModelUsage targetLayoutClassedModelUsage :
				targetLayoutClassedModelUsages) {

			if (!_hasLayoutClassedModelUsage(
					sourceLayoutLayoutClassedModelUsages,
					targetLayoutClassedModelUsage)) {

				_layoutClassedModelUsageLocalService.
					deleteLayoutClassedModelUsage(
						targetLayoutClassedModelUsage);
			}
		}
	}

	private void _deleteLayoutMap(LayoutMap layoutMap) throws Exception {
		try {
			_log.info("Try to delete layout " + layoutMap.getDesLayoutId());
			_layoutLocalService.deleteLayout(layoutMap.getDesLayoutId());
		}
		catch (NoSuchLayoutException noSuchLayoutException) {
			_log.error(noSuchLayoutException.getMessage());
		}

		_layoutMapLocalService.deleteLayoutMap(layoutMap.getLayoutMapId());
	}

	private CSVReportUtil _getCSVReportUtil(String type) {
		try {
			return new CSVReportUtil(
				organizationMap.getTitle() + StringPool.UNDERLINE + type +
					StringPool.UNDERLINE +
						_csvReportNameDateFormat.format(new Date()));
		}
		catch (FileNotFoundException fileNotFoundException) {
			throw new RuntimeException(fileNotFoundException);
		}
	}

	private String _getDefaultLocaleValue(String content, String fieldName) {
		String[] availableLocals = XMLLUtil.getAvailableLocals(content);
		String defaultLocale = XMLLUtil.getDefaultLocal(content);

		if ((availableLocals == null) || Validator.isNull(defaultLocale)) {
			return null;
		}

		Map<String, String> valueMap = XMLLUtil.getElementValues(
			content, fieldName, availableLocals);

		if (!valueMap.isEmpty()) {
			return valueMap.get(defaultLocale);
		}

		return null;
	}

	private String _getDestLayoutURL(String friendlyURL)
		throws PortalException {

		return _getDestSiteURL() + friendlyURL;
	}

	private String _getDestSiteURL() throws PortalException {
		Group group = GroupLocalServiceUtil.getGroup(
			organizationMap.getDesGroupId());

		return "http://" + liferay6Configuration.destPortalDomain() + "/web" +
			group.getFriendlyURL();
	}

	private Map<Locale, String> _getFieldLanguageMap(String value) {
		return HashMapBuilder.put(
			LocaleUtil.getSiteDefault(), () -> value
		).build();
	}

	private String _getLayoutLog(String friendlyURL, String name, String path) {
		return friendlyURL + StringPool.OPEN_BRACKET + path +
			_getDefaultLocaleValue(name, "Name") + StringPool.CLOSE_BRACKET;
	}

	private LayoutTemplateGridMap _getLayoutTemplateGridMap(String key) {
		if (Validator.isNull(key)) {
			return null;
		}

		return _layoutTemplateGridMapTracker.getLayoutTemplateGridMap(key);
	}

	private Map<Long, String> _getLiferay6CalssNamesMap() throws Exception {
		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> classNames =
			liferay6Finder.findAllClassNames();

		Map<Long, String> classNamesMap = new HashMap<>();

		for (HashMap<String, Object> className : classNames) {
			classNamesMap.put(
				(Long)className.get("classnameid"),
				(String)className.get("value"));
		}

		return classNamesMap;
	}

	private Map<Locale, String> _getLocalized(
		String content, String fieldName) {

		content = XMLUtil.fixProlog(content);
		content = XMLUtil.stripInvalidChars(content);

		String[] availableLocals = XMLLUtil.getAvailableLocals(content);

		Map<String, String> valueMap = XMLLUtil.getElementValues(
			content, fieldName, availableLocals);

		Map<Locale, String> resultValueMap = new HashMap<>();

		for (Map.Entry<String, String> entry : valueMap.entrySet()) {
			Locale locale = LocaleUtil.fromLanguageId(entry.getKey());

			resultValueMap.put(locale, valueMap.get(entry.getKey()));
		}

		return resultValueMap;
	}

	private String[] _getNestedPortletTabNames(
		String language, javax.portlet.PortletPreferences portletPreferences) {

		String[] tabNames = {};

		for (int i = 0; i < 10; i++) {
			String tabName = portletPreferences.getValue(
				"tab" + (i + 1) + "_topic_" + language, StringPool.BLANK);

			tabNames = ArrayUtil.append(tabNames, tabName);
		}

		return tabNames;
	}

	private String _getPortletKey(String srcPortletId) {
		if (Validator.isNull(srcPortletId)) {
			return null;
		}

		int pos = srcPortletId.indexOf(_INSTANCE_SEPARATOR);

		if (pos > 0) {
			return StringUtil.split(srcPortletId, _INSTANCE_SEPARATOR)[0];
		}

		return srcPortletId;
	}

	private String _getPortletName(String portletKey) {
		return portletNamesMap.get("portlet-" + portletKey) + StringPool.COLON +
			portletKey;
	}

	private String _getPortletTitleElementDefinition(
			Map<String, Object> portletTitleMap)
		throws IOException, JSONException {

		Class<?> clazz = getClass();

		String widgetElement = StringUtil.read(
			clazz.getClassLoader(),
			BasePortletToWidgetMap.FRAGMENT_PATH + "/heading-fragment.json");

		JSONObject baseFragmentFieldJSONObject =
			BasePortletToWidgetMap.createBaseFragmentFieldJSONObject(
				portletTitleMap, "element-text");

		if (baseFragmentFieldJSONObject == null) {
			return null;
		}

		String content = StringUtil.replace(
			widgetElement, "${", "}",
			HashMapBuilder.put(
				"HEADING_LEVEL", "h3"
			).build());

		JSONObject jsonObject = JSONFactoryUtil.createJSONObject(content);

		jsonObject.getJSONObject(
			"definition"
		).getJSONArray(
			"fragmentFields"
		).put(
			baseFragmentFieldJSONObject
		);

		return jsonObject.toString();
	}

	private PortletToWidgetMap _getPortletToWidgetMapTracker(String key) {
		return _portletToWidgetMapTracker.getPortletToWidgetMap(key);
	}

	private ServiceContext _getServiceContext(long groupId) throws Exception {
		ServiceContext serviceContext = new ServiceContext();

		serviceContext.setAddGroupPermissions(true);
		serviceContext.setAddGuestPermissions(true);

		Locale locale = LocaleUtil.getSiteDefault();

		serviceContext.setLanguageId(LanguageUtil.getLanguageId(locale));

		serviceContext.setCompanyId(organizationMap.getCompanyId());
		serviceContext.setScopeGroupId(groupId);

		User user = _userLocalService.getUser(PrincipalThreadLocal.getUserId());

		serviceContext.setTimeZone(user.getTimeZone());
		serviceContext.setUserId(user.getUserId());

		return serviceContext;
	}

	private String _getSrcLayoutURL(String friendlyURL) throws PortalException {
		return _getSrcSiteURL() + friendlyURL;
	}

	private String _getSrcSiteURL() {
		return "http://" + liferay6Configuration.reportSourcePortalDomain() +
			"/web" + organizationMap.getSrcURL();
	}

	private String _getTypeSettingValue(String typeSettings, String fieldName) {
		UnicodeProperties themeSettingsUnicodeProperties =
			new UnicodeProperties(true);

		themeSettingsUnicodeProperties.fastLoad(typeSettings);

		return themeSettingsUnicodeProperties.get(fieldName);
	}

	private boolean _hasLayoutClassedModelUsage(
		List<LayoutClassedModelUsage> layoutClassedModelUsages,
		LayoutClassedModelUsage targetLayoutClassedModelUsage) {

		for (LayoutClassedModelUsage layoutClassedModelUsage :
				layoutClassedModelUsages) {

			if ((layoutClassedModelUsage.getClassNameId() ==
					targetLayoutClassedModelUsage.getClassNameId()) &&
				(layoutClassedModelUsage.getClassPK() ==
					targetLayoutClassedModelUsage.getClassPK()) &&
				Objects.equals(
					layoutClassedModelUsage.getContainerKey(),
					targetLayoutClassedModelUsage.getContainerKey()) &&
				(layoutClassedModelUsage.getContainerType() ==
					targetLayoutClassedModelUsage.getContainerType())) {

				return true;
			}
		}

		return false;
	}

	private void _importLayouts(
			long sourceCompanyId, long parentLayoutId, Layout desParentLayout,
			int depth, String path)
		throws Exception {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> layouts = liferay6Finder.findLayouts(
			sourceCompanyId, organizationMap.getSrcGroupId(), null,
			parentLayoutId);

		for (HashMap<String, Object> layout : layouts) {
			String friendlyURL = (String)layout.get("friendlyurl");

			long plid = (long)layout.get("plid");
			long layoutId = (long)layout.get("layoutid");
			String name = (String)layout.get("name");

			LayoutMap layoutMap = _layoutMapLocalService.fetchLayoutMap(
				organizationMap.getSrcGroupId(), plid);

			Layout destLayout = null;

			if (layoutMap != null) {
				_log.info("Layout already converted: " + friendlyURL);
				destLayout = _layoutLocalService.getLayout(
					layoutMap.getDesLayoutId());
			}
			else {
				String selType = (String)layout.get("type_");

				if (!_isValidLayoutToConvert(friendlyURL, selType)) {
					_log.warn(
						"Skip layout to convert: " +
							_getLayoutLog(friendlyURL, name, path));
				}
				else {
					destLayout = _addLayout(
						sourceCompanyId, desParentLayout, path, layout,
						friendlyURL, plid, selType, name);
				}
			}

			_importLayouts(
				sourceCompanyId, layoutId, destLayout, depth++,
				path + StringPool.SLASH + _getDefaultLocaleValue(name, "Name"));
		}
	}

	private void _importPageDefinition(
			Layout draftLayout, JSONObject pageDefinitionJSONObject)
		throws Exception {

		if (!pageDefinitionJSONObject.has("pageElement")) {
			return;
		}

		JSONObject jsonObject = pageDefinitionJSONObject.getJSONObject(
			"pageElement");

		String type = jsonObject.getString("type");

		if (Validator.isNull(type) || !Objects.equals(type, "Root")) {
			return;
		}

		LayoutPageTemplateStructure layoutPageTemplateStructure =
			_layoutPageTemplateStructureLocalService.
				fetchLayoutPageTemplateStructure(
					draftLayout.getGroupId(), draftLayout.getPlid(), true);

		_layoutPageTemplateStructureLocalService.
			deleteLayoutPageTemplateStructure(layoutPageTemplateStructure);

		LayoutStructure layoutStructure = new LayoutStructure();

		layoutStructure.addRootLayoutStructureItem();

		JSONArray pageElementsJSONArray = jsonObject.getJSONArray(
			"pageElements");

		for (int j = 0; j < pageElementsJSONArray.length(); j++) {
			_layoutPageTemplatesImporter.importPageElement(
				draftLayout, layoutStructure, layoutStructure.getMainItemId(),
				pageElementsJSONArray.getString(j), j);
		}
	}

	private boolean _isFirstLayout(LayoutMap layoutMap) throws Exception {
		try {
			Layout layout = _layoutLocalService.getLayout(
				layoutMap.getDesLayoutId());

			List<Layout> layouts = _layoutLocalService.getLayouts(
				layout.getGroupId(), layout.getPrivateLayout(),
				layout.getParentLayoutId());

			if (layouts.isEmpty()) {
				return true;
			}

			Layout firstLayout = layouts.get(0);

			long firstLayoutId = firstLayout.getLayoutId();

			if (firstLayoutId == layout.getLayoutId()) {
				return true;
			}
		}
		catch (NoSuchLayoutException noSuchLayoutException) {
			_log.error(noSuchLayoutException.getMessage());
		}

		return false;
	}

	private boolean _isValidLayoutToConvert(String friendlyURL, String type) {
		if (!type.equals(LayoutConstants.TYPE_URL) &&
			!type.equals(LayoutConstants.TYPE_PORTLET) &&
			!type.equals(LayoutConstants.TYPE_LINK_TO_LAYOUT)) {

			_log.warn(
				"The layout type does not support to convert: " + friendlyURL +
					", Type: " + type);

			return false;
		}

		return true;
	}

	private void _postConvertPortlets(long sourceCompanyId) throws Exception {
		//		Layout layout = _layoutLocalService.getFriendlyURLLayout(
		//			organizationMap.getDesGroupId(), false, "/conferences");

		//
		//		LayoutMap layoutMap = _layoutMapLocalService.getLayoutMap(
		//			organizationMap.getDesGroupId(), layout.getPlid());

		List<LayoutMap> layoutMaps = _layoutMapLocalService.getLayoutMaps(
			organizationMap.getSrcGroupId());

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		for (LayoutMap layoutMap : layoutMaps) {
			HashMap<String, Object> selLayout = liferay6Finder.findLayout(
				sourceCompanyId, organizationMap.getSrcGroupId(),
				layoutMap.getSrcLayoutId());

			Layout layout = _layoutLocalService.getLayout(
				layoutMap.getDesLayoutId());

			/*String friendlyURL1 = (String)selLayout.get("friendlyurl");

			if (!friendlyURL1.equals("/history")) {
				continue;
			}*/

			_log.info(
				"Post Portlet Convert for portlets in layout  " +
					layout.getFriendlyURL(LocaleUtil.getSiteDefault()) +
						" plid: " + layout.getPlid());

			try {
				if (selLayout != null) {
					List<PortletPreferences> portletPreferencesList =
						_portletPreferencesLocalService.getPortletPreferences(
							PortletKeys.PREFS_OWNER_ID_DEFAULT,
							PortletKeys.PREFS_OWNER_TYPE_LAYOUT,
							layout.getPlid());

					if ((portletPreferencesList != null) &&
						!portletPreferencesList.isEmpty()) {

						_log.info(
							"Preferences size is: " +
								portletPreferencesList.size());
					}
					else {
						_log.warn("No portlet in this page!");
					}

					for (PortletPreferences portletPreferences :
							portletPreferencesList) {

						_log.info(
							"Post Portlet Convert for portlet: " +
								portletPreferences.getPortletId());

						String portletName = PortletIdCodec.decodePortletName(
							portletPreferences.getPortletId());

						String liferay6PortletKey = portlet7To6Map.get(
							portletName);

						String liferay6PortletId = StringUtil.replace(
							portletPreferences.getPortletId(), portletName,
							liferay6PortletKey);

						if (liferay6PortletKey == null) {
							_log.warn(
								"This portlet does NOT supported yet: " +
									portletName);

							continue;
						}

						HashMap<String, Object> portletPreferencesMap =
							liferay6Finder.findPortletPreferences(
								layoutMap.getSrcLayoutId(), liferay6PortletId);

						if ((portletPreferencesMap == null) ||
							portletPreferencesMap.isEmpty()) {

							_log.warn(
								"Preferences does not found for " +
									liferay6PortletId);

							continue;
						}

						PortletToWidgetMap portletToWidgetMap =
							_getPortletToWidgetMapTracker(liferay6PortletKey);

						Portlet portlet = _portletLocalService.getPortletById(
							portletName);

						String preferences = (String)portletPreferencesMap.get(
							"preferences");

						if (portlet != null) {
							_log.info(
								"Liferay 7 Portlet Name: " +
									portlet.getDisplayName());
						}
						else if (portletToWidgetMap == null) {
							_log.info("Liferay 7 portlet does not found");
						}

						StringBuffer logBuffer = new StringBuffer();

						portletToWidgetMap.postConvert(
							liferay6PortletId, preferences, sourceCompanyId,
							layoutMap, organizationMap,
							_getLiferay6CalssNamesMap(),
							portletPreferences.getPortletPreferencesId(),
							logBuffer);

						if (Validator.isNotNull(logBuffer.toString())) {
							String friendlyURL = (String)selLayout.get(
								"friendlyurl");

							_portletPostConvertCSVReport.addRecord(
								CSVReportUtil.createHyperLink(
									_getDestLayoutURL(
										layout.getFriendlyURL(
											LocaleUtil.getDefault()))),
								CSVReportUtil.createHyperLink(
									_getSrcLayoutURL(friendlyURL)),
								layout.getName(LocaleUtil.getDefault()),
								logBuffer.toString());
						}
					}
				}
				else {
					String message =
						"Skip Post Portlet Convert because source layout " +
							"does not found for layout ";

					_log.info(
						message +
							layout.getFriendlyURL(LocaleUtil.getSiteDefault()));
				}
			}
			catch (Exception exception) {
				_log.error("Error in post portlet convert");
				_log.error(exception);
			}
		}

		_log.info("Finish post convert layouts");
	}

	private void _postLayoutsImport(
			long sourceCompanyId, long parentLayoutId, int depth, String path)
		throws Exception {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> layouts = liferay6Finder.findLayouts(
			sourceCompanyId, organizationMap.getSrcGroupId(), null,
			parentLayoutId);

		for (HashMap<String, Object> layout : layouts) {
			long layoutId = (long)layout.get("layoutid");

			String name = (String)layout.get("name");

			long plid = (long)layout.get("plid");

			LayoutMap layoutMap = _layoutMapLocalService.fetchLayoutMap(
				organizationMap.getSrcGroupId(), plid);

			if (layoutMap == null) {
				continue;
			}

			String friendlyURL = (String)layout.get("friendlyurl");

			//            if (!friendlyURL.equals("/mosabegheh")) {
			//                continue;
			//            }

			String selType = (String)layout.get("type_");

			String typesettings = (String)layout.get("typesettings");

			List<HashMap<String, Object>> childLayouts =
				liferay6Finder.findLayouts(
					sourceCompanyId, organizationMap.getSrcGroupId(), null,
					layoutId);

			Layout destLayout = _layoutLocalService.getLayout(
				layoutMap.getDesLayoutId());

			boolean showInAllLanguages = GetterUtil.getBoolean(
				_getTypeSettingValue(typesettings, "show-in-all-languages"),
				true);

			_log.info("Show in all languages: " + showInAllLanguages);

			Set<Locale> availableLocales = LanguageUtil.getAvailableLocales(
				organizationMap.getDesGroupId());

			UnicodeProperties typeSettingsUnicodeProperties =
				destLayout.getTypeSettingsProperties();

			for (Locale locale : availableLocales) {
				String languageId = LanguageUtil.getLanguageId(locale);

				boolean showInCurrentLanguage = GetterUtil.getBoolean(
					_getTypeSettingValue(typesettings, "show-in-" + languageId),
					true);

				String layoutName = XMLLUtil.getElementValue(
					name, "Name", LanguageUtil.getLanguageId(locale));

				if (showInCurrentLanguage &&
					(!ArrayUtil.contains(
						XMLLUtil.getAvailableLocals(name), languageId) ||
					 Validator.isNull(layoutName))) {

					showInCurrentLanguage = false;
					showInAllLanguages = false;
				}

				_log.info(
					"Show in " + languageId + ": " + showInCurrentLanguage);

				typeSettingsUnicodeProperties.setProperty(
					"show-in-" + languageId,
					String.valueOf(showInCurrentLanguage));
			}

			typeSettingsUnicodeProperties.setProperty(
				"show-in-all-languages", String.valueOf(showInAllLanguages));

			if (selType.equals(LayoutConstants.TYPE_LINK_TO_LAYOUT)) {
				_log.info(
					"Link to layout for " +
						_getLayoutLog(friendlyURL, name, path));

				String groupId = _getTypeSettingValue(typesettings, "groupId");

				String srcLinkToLayoutId = _getTypeSettingValue(
					typesettings, "linkToLayoutId");

				_log.info("Link to layout ID: " + srcLinkToLayoutId);

				if (Validator.isNotNull(srcLinkToLayoutId)) {
					HashMap<String, Object> srcLayout =
						liferay6Finder.findLayoutByLayoutId(
							sourceCompanyId, groupId,
							Long.valueOf(srcLinkToLayoutId));

					long srcLinkToLayoutPlid = (long)srcLayout.get("plid");

					LayoutMap selLayoutMap =
						_layoutMapLocalService.fetchLayoutMap(
							groupId, srcLinkToLayoutPlid);

					if (childLayouts.isEmpty() && (srcLayout != null) &&
						(selLayoutMap != null)) {

						Layout linkToLayout = _layoutLocalService.getLayout(
							selLayoutMap.getDesLayoutId());

						typeSettingsUnicodeProperties.setProperty(
							"linkToLayoutId",
							String.valueOf(linkToLayout.getLayoutId()));

						typeSettingsUnicodeProperties.setProperty(
							"groupId",
							String.valueOf(organizationMap.getDesGroupId()));
					}
				}

				/*else if ((srcLayout != null) && (selLayoutMap != null)) {
					Layout linkToLayout = _layoutLocalService.getLayout(
						selLayoutMap.getDesLayoutId());

					LayoutSet layoutSet = linkToLayout.getLayoutSet();

					List<VirtualHost> virtualHosts =
						VirtualHostLocalServiceUtil.getVirtualHosts(
							linkToLayout.getCompanyId(),
							layoutSet.getLayoutSetId());

					if ((virtualHosts == null) || virtualHosts.isEmpty()) {
						_log.warn("No domain found for current site");

						continue;
					}

					VirtualHost virtualHost = virtualHosts.get(0);

					String domain = virtualHost.getHostname();

					String baseURL = "https://" + domain;

					String destFriendlyURL = destLayout.getFriendlyURL(
						LocaleUtil.getDefault());

					String baseFriendlyURL = destFriendlyURL.replaceFirst(
						StringPool.SLASH, "");

					try {
						String friendlyURLBase = linkToLayout.getFriendlyURL(
							LocaleUtil.getDefault());

						RedirectEntryLocalServiceUtil.addRedirectEntry(
							organizationMap.getDesGroupId(),
							baseURL + friendlyURLBase, null, true,
							baseFriendlyURL,
							_getServiceContext(
								organizationMap.getDesGroupId()));
					}
					catch (DuplicateRedirectEntrySourceURLException
								duplicateRedirectEntrySourceURLException) {

						_log.warn(
							"Redirect entry already exist for " +
								baseFriendlyURL);
					}

					_log.info(
						"Create redirect entry for this layout for " +
							_getLayoutLog(friendlyURL, name, path));
				}*/
			}

			destLayout = _layoutLocalService.updateLayout(
				_serviceContext.getScopeGroupId(), destLayout.isPrivateLayout(),
				destLayout.getLayoutId(),
				typeSettingsUnicodeProperties.toString());

			Layout draftLayout = destLayout.fetchDraftLayout();

			if (draftLayout != null) {
				draftLayout = _layoutLocalService.updateLayout(
					_serviceContext.getScopeGroupId(),
					draftLayout.isPrivateLayout(), draftLayout.getLayoutId(),
					typeSettingsUnicodeProperties.toString());

				destLayout = _layoutCopyHelper.copyLayout(
					draftLayout, destLayout);

				_layoutLocalService.updateStatus(
					draftLayout.getUserId(), draftLayout.getPlid(),
					WorkflowConstants.STATUS_APPROVED, _serviceContext);
			}
			else {
				_log.warn("Draft layout is null");
			}

			_layoutLocalService.updateStatus(
				destLayout.getUserId(), destLayout.getPlid(),
				WorkflowConstants.STATUS_APPROVED, _serviceContext);

			_postLayoutsImport(
				sourceCompanyId, layoutId, depth++,
				path + StringPool.SLASH + _getDefaultLocaleValue(name, "Name"));
		}
	}

	private JSONObject _processDataJSONObject(
			String data, Layout targetLayout,
			Map<Long, FragmentEntryLink> fragmentEntryLinkMap,
			long targetSegmentsExperienceId, ServiceContext serviceContext)
		throws Exception {

		LayoutStructure layoutStructure = LayoutStructure.of(data);

		for (LayoutStructureItem layoutStructureItem :
				layoutStructure.getLayoutStructureItems()) {

			if (!(layoutStructureItem instanceof
					FragmentStyledLayoutStructureItem)) {

				continue;
			}

			//			if (true) {
			//				continue;
			//			}

			FragmentStyledLayoutStructureItem
				fragmentStyledLayoutStructureItem =
					(FragmentStyledLayoutStructureItem)layoutStructureItem;

			FragmentEntryLink fragmentEntryLink = fragmentEntryLinkMap.get(
				fragmentStyledLayoutStructureItem.getFragmentEntryLinkId());

			if (fragmentEntryLink == null) {
				continue;
			}

			FragmentEntryLink newFragmentEntryLink =
				(FragmentEntryLink)fragmentEntryLink.clone();

			newFragmentEntryLink.setUuid(serviceContext.getUuid());
			newFragmentEntryLink.setFragmentEntryLinkId(
				_counterLocalService.increment());
			newFragmentEntryLink.setUserId(targetLayout.getUserId());
			newFragmentEntryLink.setUserName(targetLayout.getUserName());
			newFragmentEntryLink.setCreateDate(
				serviceContext.getCreateDate(new Date()));
			newFragmentEntryLink.setModifiedDate(
				serviceContext.getModifiedDate(new Date()));
			newFragmentEntryLink.setSegmentsExperienceId(
				targetSegmentsExperienceId);
			newFragmentEntryLink.setClassNameId(
				_classNameLocalService.getClassNameId(Layout.class));
			newFragmentEntryLink.setClassPK(targetLayout.getPlid());
			newFragmentEntryLink.setPlid(targetLayout.getPlid());
			newFragmentEntryLink.setLastPropagationDate(
				serviceContext.getCreateDate(new Date()));

			newFragmentEntryLink =
				_fragmentEntryLinkLocalService.addFragmentEntryLink(
					newFragmentEntryLink);

			fragmentStyledLayoutStructureItem.setFragmentEntryLinkId(
				newFragmentEntryLink.getFragmentEntryLinkId());
		}

		return layoutStructure.toJSONObject();
	}

	private int _processPageElement(
		List<PageElement[]> layoutPageElements, PageElement pageElement,
		int position, String key) {

		if (layoutPageElements == null) {
			_log.info("Skip process page elements in position " + position);

			return 0;
		}

		String typeAsString = pageElement.getTypeAsString();

		_log.info(
			"Process page elements with type " + typeAsString +
				" in position " + position);

		if (typeAsString.equals("Column")) {
			if (layoutPageElements.get(position) != null) {
				_log.info(
					"Add Page Fragments to Column in position: " + position);
				pageElement.setPageElements(layoutPageElements.get(position));
			}
			else {
				_log.warn("No such Page Elements in position: " + position);
			}

			position++;

			return position;
		}

		if (pageElement.getPageElements() == null) {
			_log.info("Skip process child page elements because is empty");
		}

		for (PageElement childPageElement : pageElement.getPageElements()) {
			position = _processPageElement(
				layoutPageElements, childPageElement, position, key);
		}

		return position;
	}

	private PageElement _renderPortlets(
			String layoutTemplateId, boolean processLayoutElements,
			UnicodeProperties themeSettingsUnicodeProperties,
			boolean nestedLayout, LayoutMap layoutMap, String nestedPortletId,
			long sourceCompanyId, String srcLayoutFriendlyURL, Locale locale)
		throws Exception {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		LayoutTemplateGridMap layoutTemplateGridMap = _getLayoutTemplateGridMap(
			layoutTemplateId);

		Layout layout = _layoutLocalService.getLayout(
			layoutMap.getDesLayoutId());

		String[] columnIds = layoutTemplateGridMap.getColumnIds();

		List<PageElement[]> layoutPageElements = new ArrayList<>(
			columnIds.length);

		_log.info("Create a list based on columns size: " + columnIds.length);

		_log.info(
			"Initial layout page elements list with size: " +
				layoutPageElements.size());

		int index = 0;

		for (String columnId : columnIds) {
			PageElement[] pageElements = {};

			_log.info("Convert Portlets in Column: " + columnId);

			List<String> portletIds = null;

			if (!nestedLayout) {
				portletIds = LayoutTypeSettingsInspectorUtil.getPortletIds(
					themeSettingsUnicodeProperties, columnId);
			}
			else {
				String key1 =
					StringPool.UNDERLINE + nestedPortletId +
						StringPool.DOUBLE_UNDERLINE + columnId;

				String key2 =
					StringPool.UNDERLINE + nestedPortletId +
						StringPool.UNDERLINE + columnId;

				_log.info("Nested Portlet layout key type 1: " + key1);
				_log.info("Nested Portlet layout key type 2: " + key2);

				String portletIdsString =
					themeSettingsUnicodeProperties.getProperty(key1, "");

				if (Validator.isNull(portletIdsString)) {
					portletIdsString =
						themeSettingsUnicodeProperties.getProperty(key2, "");
				}

				portletIds = ListUtil.fromArray(
					StringUtil.split(portletIdsString));
			}

			for (String portletId : portletIds) {
				String portletKey = _getPortletKey(portletId);

				PortletToWidgetMap portletToWidgetMap1 =
					_getPortletToWidgetMapTracker(portletKey);

				_log.info("Liferay 6 Portlet ID: " + portletId);
				_log.info("Liferay 6 Portlet Key: " + portletKey);

				HashMap<String, Object> portletPreferencesMap =
					liferay6Finder.findPortletPreferences(
						layoutMap.getSrcLayoutId(), portletId);

				if (portletPreferencesMap == null) {
					_log.warn(
						"Portlet preferences is null: " +
							_getPortletName(portletKey));

					continue;
				}

				String preferences = (String)portletPreferencesMap.get(
					"preferences");

				javax.portlet.PortletPreferences portletPreferences =
					PortletPreferencesFactoryUtil.fromDefaultXML(preferences);

				if (portletKey.equals("118")) {
					PageElement nestedPortletPageElement = null;

					String nestedLayoutTemplateId = portletPreferences.getValue(
						"layoutTemplateId", "2_columns_i");

					_log.info(
						"Converting Nested Portlet with layout: " +
							nestedLayoutTemplateId);

					if (nestedLayoutTemplateId.equals(
							LayoutTemplateAccordionTabGridMap.KEY) ||
						nestedLayoutTemplateId.equals(
							LayoutTemplateMultiTabGridMap.KEY) ||
						nestedLayoutTemplateId.equals(
							LayoutTemplateMultiTabBootstrapGridMap.KEY) ||
						nestedLayoutTemplateId.equals(
							LayoutTemplateMultiTab1GridMap.KEY)) {

						String[] tabNames = _getNestedPortletTabNames(
							"farsi", portletPreferences);

						_portletConvertCSVReport.addRecord(
							CSVReportUtil.createHyperLink(
								_getDestLayoutURL(
									layout.getFriendlyURL(
										LocaleUtil.getDefault()))),
							CSVReportUtil.createHyperLink(
								_getSrcLayoutURL(srcLayoutFriendlyURL)),
							layout.getName(LocaleUtil.getDefault()),
							"This page contains Nested Portlet, Please check " +
								"it carefully" + _getPortletName(portletKey));

						PageElement[] titlePageElement = addTitlePageElement(
							preferences, new PageElement[0]);

						pageElements = ArrayUtil.append(
							pageElements, titlePageElement);

						nestedPortletPageElement = _renderPortlets(
							nestedLayoutTemplateId, false,
							themeSettingsUnicodeProperties, true, layoutMap,
							portletId, sourceCompanyId, srcLayoutFriendlyURL,
							locale);

						PageElement pageElement = new PageElement();

						pageElement.setType(
							PageElement.Type.create("Fragment"));

						PageFragmentInstanceDefinition
							pageFragmentInstanceDefinition =
								new PageFragmentInstanceDefinition();

						Fragment fragment = new Fragment();

						fragment.setKey("BASIC_COMPONENT-tabs");

						pageFragmentInstanceDefinition.setFragment(fragment);

						FragmentField[] fragmentFields = new FragmentField[0];
						PageElement[] tabPageElements = {};
						int numberOfTabs = 0;

						for (int i = 0; i < tabNames.length; i++) {
							String tabName = tabNames[i];

							if (Validator.isNotNull(tabName)) {
								numberOfTabs++;
							}
							else {
								continue;
							}

							FragmentField fragmentField = new FragmentField();

							fragmentField.setId("title" + numberOfTabs);

							fragmentField.setValue(
								JSONUtil.put(
									"fragmentLink",
									JSONUtil.put(
										"value_i18n",
										JSONFactoryUtil.createJSONObject())
								).put(
									"text",
									JSONUtil.put(
										"value_i18n",
										JSONUtil.put("fa_IR", tabName))
								));

							fragmentFields = ArrayUtil.append(
								fragmentFields, fragmentField);

							tabPageElements = ArrayUtil.append(
								tabPageElements,
								nestedPortletPageElement.getPageElements()[i]);
						}

						HashMap<String, Object> configMap = new HashMap<>();

						configMap.put("numberOfTabs", numberOfTabs);

						pageFragmentInstanceDefinition.setFragmentConfig(
							configMap);

						pageFragmentInstanceDefinition.setFragmentFields(
							fragmentFields);

						FragmentStyle fragmentStyle = new FragmentStyle();
						FragmentImage fragmentImage = new FragmentImage();

						pageFragmentInstanceDefinition.setFragmentViewports(
							() -> getFragmentViewPorts());

						fragmentStyle.setBackgroundFragmentImage(fragmentImage);

						pageElement.setDefinition(
							pageFragmentInstanceDefinition);

						pageElement.setPageElements(tabPageElements);

						pageElements = ArrayUtil.append(
							pageElements, pageElement);
					}
					else {
						nestedPortletPageElement = _renderPortlets(
							nestedLayoutTemplateId, true,
							themeSettingsUnicodeProperties, true, layoutMap,
							portletId, sourceCompanyId, srcLayoutFriendlyURL,
							locale);

						pageElements = ArrayUtil.append(
							pageElements, nestedPortletPageElement);
					}
				}

				if (portletToWidgetMap1 == null) {
					if (!portletKey.equals("118")) {
						_portletConvertCSVReport.addRecord(
							CSVReportUtil.createHyperLink(
								_getDestLayoutURL(
									layout.getFriendlyURL(
										LocaleUtil.getDefault()))),
							CSVReportUtil.createHyperLink(
								_getSrcLayoutURL(srcLayoutFriendlyURL)),
							layout.getName(LocaleUtil.getDefault()),
							"This portlet does NOT supported yet",
							_getPortletName(portletKey));
						_log.warn(
							"This portlet does NOT supported yet: " +
								_getPortletName(portletKey));
					}

					if (nestedLayout) {
						PageElement[] titlePageElement = addTitlePageElement(
							preferences, new PageElement[0]);

						pageElements = ArrayUtil.append(
							pageElements, titlePageElement);
					}

					continue;
				}

				_log.info(
					"Starting to convert portlet: " +
						_getPortletName(portletKey));

				String portletName = PortletIdCodec.decodePortletName(
					portletToWidgetMap1.getWidgetKey());

				Portlet portlet = _portletLocalService.getPortletById(
					portletName);

				if (portlet != null) {
					_log.info(
						"Liferay 7 Portlet Name: " + portlet.getDisplayName());
				}
				else if (portletToWidgetMap1 == null) {
					_log.info("Liferay 7 portlet does not found");
				}

				StringBuffer logBuffer = new StringBuffer();

				PageElement[] elementDefinition =
					portletToWidgetMap1.getElementDefinition(
						portletId, preferences, sourceCompanyId, layoutMap,
						organizationMap, locale, logBuffer);

				if (Validator.isNotNull(logBuffer.toString())) {
					_portletConvertCSVReport.addRecord(
						CSVReportUtil.createHyperLink(
							_getDestLayoutURL(
								layout.getFriendlyURL(
									LocaleUtil.getDefault()))),
						CSVReportUtil.createHyperLink(
							_getSrcLayoutURL(srcLayoutFriendlyURL)),
						layout.getName(LocaleUtil.getDefault()),
						logBuffer.toString());
				}

				if (elementDefinition != null) {
					pageElements = ArrayUtil.append(
						pageElements, elementDefinition);

					_log.info("Page Element Size: " + pageElements.length);
				}
				else {
					_log.info(
						"No Page Elements for " + locale.getDisplayName());
				}
			}

			layoutPageElements.add(index, pageElements);

			index++;
		}

		PageElement pageElement = new PageElement();

		if (!layoutPageElements.isEmpty() && processLayoutElements) {
			JSONObject pageJSONObject = JSONFactoryUtil.createJSONObject(
				layoutTemplateGridMap.getPageDefinition());

			JSONObject jsonObject = pageJSONObject.getJSONObject("pageElement");

			pageElement = _objectMapper.readValue(
				jsonObject.toString(), PageElement.class);

			_processPageElement(
				layoutPageElements, pageElement, 0,
				layoutTemplateGridMap.getKEY());
		}
		else {
			if (processLayoutElements) {
				_portletConvertCSVReport.addRecord(
					CSVReportUtil.createHyperLink(
						_getDestLayoutURL(
							layout.getFriendlyURL(LocaleUtil.getDefault()))),
					CSVReportUtil.createHyperLink(
						_getSrcLayoutURL(srcLayoutFriendlyURL)),
					layout.getName(LocaleUtil.getDefault()),
					"There is no portlet in this page");
			}

			PageElement[] rootPageElements = new PageElement[0];

			for (PageElement[] pageElements : layoutPageElements) {
				PageElement dropZone = new PageElement();

				dropZone.setType(PageElement.Type.create("FragmentDropZone"));
				dropZone.setPageElements(pageElements);

				rootPageElements = ArrayUtil.append(rootPageElements, dropZone);
			}

			pageElement.setPageElements(rootPageElements);
		}

		if (nestedLayout & processLayoutElements) {
			return pageElement.getPageElements()[0];
		}

		return pageElement;
	}

	private FragmentViewport _toFragmentViewportStyle(
		ViewportSize viewportSize) {

		return new FragmentViewport() {
			{
				setId(viewportSize.getViewportSizeId());
				setFragmentViewportStyle(
					() -> new FragmentViewportStyle() {
						{
							marginBottom = "0";
							marginLeft = "0";
							marginRight = "0";
							marginTop = "0";
							paddingBottom = "0";
							paddingLeft = "0";
							paddingRight = "0";
							paddingTop = "0";
						}
					});
			}
		};
	}

	private void _updatePageDefinition(
			HashMap<String, JSONObject> pageJSONMap, Layout layout)
		throws Exception {

		Layout draftLayout = layout.fetchDraftLayout();

		if (draftLayout == null) {
			_log.info(
				"Layout " + layout.getFriendlyURL(LocaleUtil.getSiteDefault()) +
					" " + layout.getPlid() + " with type " + layout.getType() +
						" doses not have any draft layout");

			return;
		}

		_segmentsExperienceLocalService.deleteSegmentsExperiences(
			layout.getGroupId(),
			_classNameLocalService.getClassNameId(Layout.class.getName()),
			layout.getPlid());

		Layout tempLayout = _addOrGetTempLayout(
			draftLayout.getGroupId(), draftLayout.getUserId());

		_importPageDefinition(
			draftLayout,
			pageJSONMap.get(
				LanguageUtil.getLanguageId(LocaleUtil.getSiteDefault())));

		int priority = 1;

		for (Map.Entry<String, JSONObject> pageJsonObjectEntry :
				pageJSONMap.entrySet()) {

			String key = pageJsonObjectEntry.getKey();

			if (key.equals(
					LanguageUtil.getLanguageId(LocaleUtil.getSiteDefault()))) {

				_log.info("Skip site default language to create a segment!");

				continue;
			}

			_log.info("Import page json for: " + key);

			Locale locale = LocaleUtil.fromLanguageId(key);

			_importPageDefinition(
				tempLayout.fetchDraftLayout(), pageJSONMap.get(key));

			_addNewSegmentExperience(
				tempLayout.fetchDraftLayout(), draftLayout, locale, priority);

			priority++;
		}

		layout = _layoutCopyHelper.copyLayout(draftLayout, layout);

		_layoutLocalService.updateStatus(
			layout.getUserId(), layout.getPlid(),
			WorkflowConstants.STATUS_APPROVED, _serviceContext);

		_layoutLocalService.updateStatus(
			layout.getUserId(), draftLayout.getPlid(),
			WorkflowConstants.STATUS_APPROVED, _serviceContext);
	}

	private static final String _INSTANCE_SEPARATOR = "_INSTANCE_";

	private static final Log _log = LogFactoryUtil.getLog(
		Liferay6LayoutConvert.class);

	private static final SimpleDateFormat _csvReportNameDateFormat =
		new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
	private static final ObjectMapper _objectMapper = new ObjectMapper();

	@Reference
	private ClassNameLocalService _classNameLocalService;

	@Reference
	private CounterLocalService _counterLocalService;

	@Reference
	private FragmentEntryLinkLocalService _fragmentEntryLinkLocalService;

	@Reference
	private GroupLocalService _groupLocalService;

	@Reference
	private LayoutClassedModelUsageLocalService
		_layoutClassedModelUsageLocalService;

	private CSVReportUtil _layoutConvertErrorCSVReport;
	private CSVReportUtil _layoutConvertSuccessCSVReport;

	@Reference
	private LayoutCopyHelper _layoutCopyHelper;

	@Reference
	private LayoutLocalService _layoutLocalService;

	@Reference
	private LayoutMapLocalService _layoutMapLocalService;

	@Reference
	private LayoutPageTemplatesImporter _layoutPageTemplatesImporter;

	@Reference
	private LayoutPageTemplateStructureLocalService
		_layoutPageTemplateStructureLocalService;

	@Reference
	private LayoutTemplateGridMapTracker _layoutTemplateGridMapTracker;

	private CSVReportUtil _portletConvertCSVReport;

	@Reference
	private PortletLocalService _portletLocalService;

	private CSVReportUtil _portletPostConvertCSVReport;

	@Reference
	private PortletPreferencesLocalService _portletPreferencesLocalService;

	@Reference
	private PortletToWidgetMapTracker _portletToWidgetMapTracker;

	@Reference
	private SegmentsEntryLocalService _segmentsEntryLocalService;

	@Reference
	private SegmentsExperienceLocalService _segmentsExperienceLocalService;

	private ServiceContext _serviceContext;

	@Reference
	private UserLocalService _userLocalService;

}