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

import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.layout.util.LayoutCopyHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.LayoutFriendlyURLsException;
import com.liferay.portal.kernel.exception.NoSuchLayoutException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.LayoutConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.PrincipalThreadLocal;
import com.liferay.portal.kernel.service.LayoutLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.UserLocalService;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.UnicodeProperties;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.workflow.WorkflowConstants;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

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

	@Override
	public String getConfigurationMVCRenderCommand() {
		return null;
	}

	public String getKey() {
		return KEY;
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

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.info("Do Convert Layout");

		this.organizationMap = organizationMap;
		liferay6Finder = liferay6FinderUtils.getFinder();

		_log.warn(
			"organizationMap.getSrcURL() = " + organizationMap.getSrcURL());
		_log.warn("organizationMap.getTitle() = " + organizationMap.getTitle());

		long sourceCompanyId = liferay6Configuration.sourceCompanyId();

		//      Convert all layouts from source organization

		System.out.println("sourceCompanyId = " + sourceCompanyId);

		_createServiceContext(organizationMap.getDesGroupId());

		_convertLayouts(sourceCompanyId);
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
		liferay6Finder = liferay6FinderUtils.getFinder();
	}

	@Reference
	protected DLAppLocalService dlAppLocalService;

	@Reference
	protected DocumentMapLocalService documentMapLocalService;

	protected volatile Liferay6Configuration liferay6Configuration;
	protected volatile Liferay6DocumentConvertConfiguration
		liferay6DocumentConvertConfiguration;
	protected Liferay6Finder liferay6Finder;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	//  Todo: replace with configuration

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
			new HashMap<>(),
			type.equals(LayoutConstants.TYPE_PORTLET) ?
				LayoutConstants.TYPE_CONTENT : type,
			null, hidden, false, friendlyURLMap, _serviceContext);
	}

	private void _convertLayouts(long sourceCompanyId) throws Exception {
		_importLayouts(sourceCompanyId, 0, null, 0, "");
	}

	private void _createServiceContext(long groupId) throws Exception {
		ServiceContext serviceContext = new ServiceContext();

		serviceContext.setAddGroupPermissions(true);
		serviceContext.setAddGuestPermissions(true);

		Locale locale = LocaleUtil.getSiteDefault();

		serviceContext.setLanguageId(LanguageUtil.getLanguageId(locale));

		serviceContext.setScopeGroupId(groupId);

		User user = _userLocalService.getUser(PrincipalThreadLocal.getUserId());

		serviceContext.setTimeZone(user.getTimeZone());
		serviceContext.setUserId(user.getUserId());

		_serviceContext = serviceContext;
	}

	private String _getDefaultLocaleValue(String content, String fieldName) {
		String[] availableLocals = XMLLUtil.getAvailableLocals(content);
		String defaultLocale = XMLLUtil.getDefaultLocal(content);

		Map<String, String> valueMap = XMLLUtil.getElementValues(
			content, fieldName, availableLocals);

		if (!valueMap.isEmpty()) {
			return valueMap.get(defaultLocale);
		}

		return null;
	}

	private String _getLayoutLog(String friendlyURL, String name, String path) {
		return friendlyURL + StringPool.OPEN_BRACKET + path +
			_getDefaultLocaleValue(name, "Name") + StringPool.CLOSE_BRACKET;
	}

	private Map<Locale, String> _getLocalized(
		String content, String fieldName) {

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

	private void _importLayouts(
			long sourceCompanyId, long parentLayoutId, Layout desParentLayout,
			int depth, String path)
		throws Exception {

		List<HashMap<String, Object>> layouts = liferay6Finder.findLayouts(
			sourceCompanyId, organizationMap.getSrcGroupId(), null,
			parentLayoutId);

		for (HashMap<String, Object> layout : layouts) {
			Layout destLayout = null;
			String friendlyURL = (String)layout.get("friendlyurl");
			long layoutId = (long)layout.get("layoutid");
			String name = (String)layout.get("name");
			String title = (String)layout.get("title");
			String description = (String)layout.get("description");
			String url = (String)layout.get("url");

			String type = (String)layout.get("type_");
			boolean hidden = (boolean)layout.get("hidden_");
			boolean privateLayout = (boolean)layout.get("privatelayout");

			if (!_isValidLayoutToConvert(privateLayout, friendlyURL, type)) {
				_log.warn(
					"Skip layout to convert: " +
						_getLayoutLog(friendlyURL, name, path));
			}
			else {
				String defaultURLLocaleValue = _getDefaultLocaleValue(
					url, "Url");

				try {
					try {
						destLayout = _addLayout(
							desParentLayout, friendlyURL, name, title,
							description, type, hidden, privateLayout);
					}
					catch (LayoutFriendlyURLsException
								layoutFriendlyURLsException) {

						destLayout = _addLayout(
							desParentLayout, null, name, title, description,
							type, hidden, privateLayout);
					}

					if (type.equals(LayoutConstants.TYPE_URL)) {
						UnicodeProperties typeSettingsUnicodeProperties =
							destLayout.getTypeSettingsProperties();

						typeSettingsUnicodeProperties.setProperty(
							"url", defaultURLLocaleValue);

						destLayout = _layoutLocalService.updateLayout(
							_serviceContext.getScopeGroupId(),
							destLayout.isPrivateLayout(),
							destLayout.getLayoutId(),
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

					_log.info(
						"Layout successfully converted: " +
							_getLayoutLog(friendlyURL, name, path));
				}
				catch (Exception exception) {
					_log.error(
						"Failed to converted: " +
							_getLayoutLog(friendlyURL, name, path));
					_log.error(exception);
				}
			}

			_importLayouts(
				sourceCompanyId, layoutId, destLayout, depth++,
				path + StringPool.SLASH + _getDefaultLocaleValue(name, "Name"));
		}
	}

	private boolean _isValidLayoutToConvert(
		boolean privateLayout, String friendlyURL, String type) {

		if (!type.equals(LayoutConstants.TYPE_URL) &&
			!type.equals(LayoutConstants.TYPE_PORTLET)) {

			_log.warn(
				"The layout type does not support to convert: " + friendlyURL +
					", Type: " + type);

			return false;
		}

		Layout destLayout = null;

		try {
			destLayout = _layoutLocalService.getFriendlyURLLayout(
				organizationMap.getDesGroupId(), privateLayout, friendlyURL);
		}
		catch (NoSuchLayoutException noSuchLayoutException) {
		}
		catch (PortalException portalException) {
			_log.error(portalException);
		}

		if (destLayout != null) {
			_log.info("Layout already exist: " + friendlyURL);

			return false;
		}

		return true;
	}

	private static final Log _log = LogFactoryUtil.getLog(
		Liferay6LayoutConvert.class);

	@Reference
	private LayoutCopyHelper _layoutCopyHelper;

	@Reference
	private LayoutLocalService _layoutLocalService;

	private ServiceContext _serviceContext;

	@Reference
	private UserLocalService _userLocalService;

}