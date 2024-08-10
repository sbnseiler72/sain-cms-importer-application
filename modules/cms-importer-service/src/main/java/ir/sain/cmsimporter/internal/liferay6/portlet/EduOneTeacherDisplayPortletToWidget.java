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

import com.liferay.document.library.kernel.exception.DuplicateFileEntryException;
import com.liferay.document.library.kernel.exception.NoSuchFolderException;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.fragment.util.configuration.FragmentEntryConfigurationParser;
import com.liferay.headless.commerce.core.util.ServiceContextHelper;
import com.liferay.headless.delivery.dto.v1_0.ColumnViewport;
import com.liferay.headless.delivery.dto.v1_0.ColumnViewportDefinition;
import com.liferay.headless.delivery.dto.v1_0.Fragment;
import com.liferay.headless.delivery.dto.v1_0.FragmentField;
import com.liferay.headless.delivery.dto.v1_0.FragmentFieldHTML;
import com.liferay.headless.delivery.dto.v1_0.FragmentFieldImage;
import com.liferay.headless.delivery.dto.v1_0.FragmentImage;
import com.liferay.headless.delivery.dto.v1_0.FragmentInlineValue;
import com.liferay.headless.delivery.dto.v1_0.FragmentStyle;
import com.liferay.headless.delivery.dto.v1_0.PageColumnDefinition;
import com.liferay.headless.delivery.dto.v1_0.PageElement;
import com.liferay.headless.delivery.dto.v1_0.PageFragmentInstanceDefinition;
import com.liferay.headless.delivery.dto.v1_0.PageRowDefinition;
import com.liferay.headless.delivery.dto.v1_0.RowViewport;
import com.liferay.headless.delivery.dto.v1_0.RowViewportDefinition;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.repository.model.Folder;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.ResourceBundleUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.Liferay6Util;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration;
import ir.sain.cmsimporter.liferay6.portlet.BasePortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.util.XMLLUtil;

import java.io.File;
import java.io.IOException;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import javax.portlet.PortletPreferences;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration",
	enabled = true, immediate = true,
	property = "liferay6.portlet.key=" + EduOneTeacherDisplayPortletToWidget.PORTLET_KEY,
	service = PortletToWidgetMap.class
)
public class EduOneTeacherDisplayPortletToWidget
	extends BasePortletToWidgetMap implements PortletToWidgetMap {

	public static final String PORTLET_KEY =
		"eduoneteacherdisplay_WAR_edumanagerportlet";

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

		PageElement[] pageElements = addTitlePageElement(
			srcPortletPreferences, new PageElement[0], locale);

		String oneTeacherId = portletPreferences.getValue("oneTeacherId", "");

		long classPK = 0;

		PageElement pageElement = new PageElement();

		String html = "";

		String imageURL = "";

		if (Validator.isNotNull(oneTeacherId)) {
			HashMap<String, Object> eduTeacher =
				liferay6Finder.findEduTeacherById(Long.valueOf(oneTeacherId));

			if (eduTeacher != null) {
				String language_id = "fa_IR";
				String degree = (String)eduTeacher.get("degree");

				String firstname = (String)eduTeacher.get("firstname");
				long imageid = (Long)eduTeacher.get("imageid");
				String lastname = (String)eduTeacher.get("lastname");
				String screenname = (String)eduTeacher.get("screenname");
				String email = (String)eduTeacher.get("email");
				String name = (String)eduTeacher.get("name");

				Map<String, String> firstNameMap = XMLLUtil.getElementValues(
					firstname, "FirstName");
				Map<String, String> lastNameMap = XMLLUtil.getElementValues(
					lastname, "LastName");
				Map<String, String> nameMap = XMLLUtil.getElementValues(
					name, "Name");

				ResourceBundle resourceBundle = ResourceBundleUtil.getBundle(
					"content.Language", LocaleUtil.fromLanguageId(language_id),
					getClass());

				String degreeName = LanguageUtil.get(resourceBundle, degree);
				String emailLabel = LanguageUtil.get(resourceBundle, "email");

				File file = getSmallImageFile(imageid);

				if ((file != null) && file.exists()) {
					imageURL = _getImageURL(organizationMap, file);
				}

				String fullName =
					firstNameMap.get(language_id) + StringPool.SPACE +
						lastNameMap.get(language_id);

				if (Validator.isNotNull(screenname)) {
					html =
						"<a class=\"teacher-name\" href=/~" + screenname +
							"> <h3>" + fullName + "</h3> </a>";
				}
				else {
					html = "<h3>" + fullName + "</h3>";
				}

				html =
					html + "<p class=\"degree-name\" >" + degreeName + "</p>";
				html =
					html + "<p class=\"group-name\">" +
						nameMap.get(language_id) + "</p>";
				html =
					html + "<p class=\"teacher-email\"> " + emailLabel +
						StringPool.COLON + StringPool.SPACE + email + "</p>";

				html = "<div class=\"edu6-teacher-info\">" + html + "</div>";
			}
		}

		pageElement.setType(PageElement.Type.create("Fragment"));

		Fragment fragment = new Fragment();

		fragment.setKey(
			"com.liferay.fragment.internal.renderer." +
				"ContentObjectFragmentRenderer");

		PageFragmentInstanceDefinition pageFragmentInstanceDefinition =
			new PageFragmentInstanceDefinition();

		pageFragmentInstanceDefinition.setFragment(fragment);

		if (classPK > 0) {
			String title = "";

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

		//		Create Row Element
		PageElement pageElementRow = new PageElement();

		pageElementRow.setType(PageElement.Type.create("Row"));

		PageRowDefinition pageRowDefinition = new PageRowDefinition();

		pageRowDefinition.setModulesPerRow(2);
		pageRowDefinition.setNumberOfColumns(2);

		pageRowDefinition.setReverseOrder(false);
		pageRowDefinition.setVerticalAlignment("top");
		pageRowDefinition.setGutters(true);

		RowViewport rowViewport = new RowViewport();

		rowViewport.setId("tablet");

		RowViewportDefinition rowViewportDefinition =
			new RowViewportDefinition();

		//		rowViewportDefinition.setModulesPerRow(1);

		rowViewport.setRowViewportDefinition(rowViewportDefinition);

		pageRowDefinition.setRowViewports(new RowViewport[] {rowViewport});

		pageRowDefinition.setFragmentViewports(() -> getFragmentViewPorts());

		pageElementRow.setDefinition(pageRowDefinition);

		PageElement pageElementColumn1 = new PageElement();

		pageElementColumn1.setType(PageElement.Type.create("Column"));

		PageElement pageElementColumn2 = new PageElement();

		pageElementColumn2.setType(PageElement.Type.create("Column"));

		PageColumnDefinition pageColumnDefinition1 = new PageColumnDefinition();
		PageColumnDefinition pageColumnDefinition2 = new PageColumnDefinition();

		ColumnViewport[] columnViewports1 = new ColumnViewport[0];

		ColumnViewport col1 = new ColumnViewport();

		ColumnViewportDefinition columnViewportDefinition1 =
			new ColumnViewportDefinition();

		columnViewportDefinition1.setSize(3);

		col1.setColumnViewportDefinition(columnViewportDefinition1);

		col1.setId("tablet");

		ColumnViewport col2 = new ColumnViewport();

		ColumnViewportDefinition columnViewportDefinition2 =
			new ColumnViewportDefinition();

		columnViewportDefinition2.setSize(9);

		col2.setColumnViewportDefinition(columnViewportDefinition2);

		col2.setId("tablet");

		//		Faculty Image

		PageElement pageElementImage = new PageElement();

		pageElementImage.setType(PageElement.Type.create("Fragment"));

		Fragment fragmentImageEdu = new Fragment();

		fragmentImageEdu.setKey("BASIC_COMPONENT-image");

		FragmentField fragmentField = new FragmentField();

		FragmentImage fragmentImageField = new FragmentImage();
		Map<String, String> localeMap = new HashMap<>();

		Map<String, String> titleLocalMap = new HashMap<>();

		localeMap.put("en_US", imageURL);
		localeMap.put("fa_IR", imageURL);

		titleLocalMap.put("en_US", "");
		titleLocalMap.put("fa_IR", "");

		fragmentImageField.setUrl(
			new FragmentInlineValue() {
				{
					value_i18n = localeMap;
				}
			});

		fragmentImageField.setTitle(
			new FragmentInlineValue() {
				{
					value_i18n = titleLocalMap;
				}
			});

		FragmentFieldImage fragmentFieldImage = new FragmentFieldImage();

		fragmentFieldImage.setFragmentImage(fragmentImageField);

		fragmentField.setId("image-square");

		fragmentField.setValue(fragmentFieldImage);

		PageFragmentInstanceDefinition pageFragmentInstanceDefinitionImage =
			new PageFragmentInstanceDefinition();

		pageFragmentInstanceDefinitionImage.setFragmentFields(
			new FragmentField[] {fragmentField});

		pageFragmentInstanceDefinitionImage.setFragment(fragmentImageEdu);

		pageFragmentInstanceDefinitionImage.setFragmentViewports(
			() -> getFragmentViewPorts());

		pageElementImage.setDefinition(pageFragmentInstanceDefinitionImage);

		//		HTML Fragment

		PageElement pageElementHtml = new PageElement();

		pageElementHtml.setType(PageElement.Type.create("Fragment"));

		Fragment fragmentHtml = new Fragment();

		fragmentHtml.setKey("BASIC_COMPONENT-html");

		FragmentField fragmentFieldHtml = new FragmentField();

		fragmentFieldHtml.setId("element-html");

		FragmentFieldHTML fragmentFieldHTML = new FragmentFieldHTML();

		Map<String, String> localeHTMLMap = new HashMap<>();

		localeHTMLMap.put("fa_IR", html);

		fragmentFieldHTML.setHtml(
			new FragmentInlineValue() {
				{
					value_i18n = localeHTMLMap;
				}
			});

		fragmentFieldHtml.setValue(fragmentFieldHTML);

		PageFragmentInstanceDefinition pageFragmentInstanceDefinitionHtml =
			new PageFragmentInstanceDefinition();

		pageFragmentInstanceDefinitionHtml.setFragmentFields(
			new FragmentField[] {fragmentFieldHtml});

		pageFragmentInstanceDefinitionHtml.setFragment(fragmentHtml);

		pageFragmentInstanceDefinitionHtml.setFragmentViewports(
			() -> getFragmentViewPorts());

		pageElementHtml.setDefinition(pageFragmentInstanceDefinitionHtml);

		columnViewports1 = ArrayUtil.append(columnViewports1, col1);

		ColumnViewport[] columnViewports2 = ArrayUtil.append(
			columnViewports1, col2);

		pageColumnDefinition1.setColumnViewports(columnViewports1);

		pageColumnDefinition1.setSize(3);

		pageColumnDefinition2.setColumnViewports(columnViewports2);
		pageColumnDefinition2.setSize(9);

		pageElementColumn1.setDefinition(pageColumnDefinition1);
		pageElementColumn1.setPageElements(
			new PageElement[] {pageElementImage});

		pageElementColumn2.setDefinition(pageColumnDefinition2);
		pageElementColumn2.setPageElements(new PageElement[] {pageElementHtml});

		pageElementRow.setPageElements(
			new PageElement[] {pageElementColumn1, pageElementColumn2});

		pageElements = ArrayUtil.append(pageElements, pageElementRow);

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
		liferay6DocumentConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6DocumentConvertConfiguration.class, properties);
	}

	protected File getSmallImageFile(long smallImageId)
		throws ClassNotFoundException, SQLException {

		HashMap<String, Object> smallImage = liferay6Finder.findImageBy(
			smallImageId);

		if (smallImage != null) {
			String type = (String)smallImage.get("type_");

			String fullName =
				String.valueOf(smallImageId) + StringPool.PERIOD + type;

			_log.warn("Small Image Full Name:" + fullName);

			File file = Liferay6Util.getImageFile(
				liferay6DocumentConvertConfiguration.sourceDocumentRootPath(),
				fullName, type);

			if ((file != null) && file.exists()) {
				return file;
			}
		}

		return null;
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
		liferay6Finder = liferay6FinderUtils.getFinder();
	}

	@Reference
	protected FragmentEntryConfigurationParser fragmentEntryConfigurationParser;

	protected volatile Liferay6DocumentConvertConfiguration
		liferay6DocumentConvertConfiguration;
	protected Liferay6Finder liferay6Finder;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	private String _getImageURL(OrganizationMap organizationMap, File file) {
		ServiceContext serviceContext = null;

		try {
			serviceContext = _serviceContextHelper.getServiceContext(
				organizationMap.getDesGroupId());
		}
		catch (PortalException portalException) {
			throw new RuntimeException(portalException);
		}

		String folderName = "Faculty Pictures";
		Folder folder = null;

		try {
			folder = DLAppLocalServiceUtil.getFolder(
				organizationMap.getDesGroupId(), 0, folderName);
		}
		catch (NoSuchFolderException noSuchFolderException) {
		}
		catch (PortalException portalException) {
			throw new RuntimeException(portalException);
		}

		if (folder == null) {
			try {
				folder = DLAppLocalServiceUtil.addFolder(
					serviceContext.getUserId(), organizationMap.getDesGroupId(),
					0, folderName, "Convert", serviceContext);
			}
			catch (PortalException portalException) {
				throw new RuntimeException(portalException);
			}
		}

		FileEntry fileEntry = null;

		try {
			fileEntry = DLAppLocalServiceUtil.addFileEntry(
				serviceContext.getUserId(), organizationMap.getDesGroupId(),
				folder.getFolderId(), file.getName(), "",
				FileUtil.getBytes(file), serviceContext);
		}
		catch (DuplicateFileEntryException duplicateFileEntryException) {
			try {
				fileEntry = DLAppLocalServiceUtil.getFileEntry(
					organizationMap.getDesGroupId(), folder.getFolderId(),
					file.getName());
			}
			catch (PortalException portalException) {
				throw new RuntimeException(portalException);
			}
		}
		catch (PortalException portalException) {
			throw new RuntimeException(portalException);
		}
		catch (IOException ioException) {
			throw new RuntimeException(ioException);
		}

		String imageURL;

		try {
			imageURL = DLURLHelperUtil.getDownloadURL(
				fileEntry, fileEntry.getLatestFileVersion(), null,
				StringPool.BLANK, false, false);
		}
		catch (PortalException portalException) {
			throw new RuntimeException(portalException);
		}

		return imageURL;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		EduOneTeacherDisplayPortletToWidget.class);

	@Reference
	private ClassNameLocalService _classNameLocalService;

	@Reference
	private ServiceContextHelper _serviceContextHelper;

}