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

package ir.sain.cmsimporter.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the ConvertSetting service. Represents a row in the &quot;CI_ConvertSetting&quot; database table, with each column mapped to a property of this class.
 *
 * @author Nader Jafari
 * @see ConvertSettingModel
 * @generated
 */
@ImplementationClassName("ir.sain.cmsimporter.model.impl.ConvertSettingImpl")
@ProviderType
public interface ConvertSetting extends ConvertSettingModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>ir.sain.cmsimporter.model.impl.ConvertSettingImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<ConvertSetting, Long>
		CONVERT_SETTING_ID_ACCESSOR = new Accessor<ConvertSetting, Long>() {

			@Override
			public Long get(ConvertSetting convertSetting) {
				return convertSetting.getConvertSettingId();
			}

			@Override
			public Class<Long> getAttributeClass() {
				return Long.class;
			}

			@Override
			public Class<ConvertSetting> getTypeClass() {
				return ConvertSetting.class;
			}

		};

	public com.liferay.portal.kernel.util.UnicodeProperties
		getSettingsProperties();

	public String getSettingsProperty(String key);

	public void setSettingsProperties(
		com.liferay.portal.kernel.util.UnicodeProperties settingsProperties);

}