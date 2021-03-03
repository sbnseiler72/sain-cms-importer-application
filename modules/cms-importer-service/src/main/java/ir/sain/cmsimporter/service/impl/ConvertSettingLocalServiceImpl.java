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

package ir.sain.cmsimporter.service.impl;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.UnicodeProperties;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.exception.NoSuchConvertSettingException;
import ir.sain.cmsimporter.exception.NullCurrentDatabaseSettingException;
import ir.sain.cmsimporter.model.ConvertSetting;
import ir.sain.cmsimporter.service.base.ConvertSettingLocalServiceBaseImpl;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the convert setting local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>ir.sain.cmsimporter.service.ConvertSettingLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Nader Jafari
 * @see ConvertSettingLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=ir.sain.cmsimporter.model.ConvertSetting",
	service = AopService.class
)
public class ConvertSettingLocalServiceImpl
	extends ConvertSettingLocalServiceBaseImpl {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Use <code>ir.sain.cmsimporter.service.ConvertSettingLocalService</code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use <code>ir.sain.cmsimporter.service.ConvertSettingLocalServiceUtil</code>.
	 */

	public ConvertSetting addConvertSetting(String type, UnicodeProperties unicodeProperties, ServiceContext serviceContext) throws PortalException {

		User user = userLocalService.getUser(serviceContext.getUserId());
		long convertSettingId = counterLocalService.increment();
		ConvertSetting convertSetting = convertSettingPersistence.create(convertSettingId);
		convertSetting.setCompanyId(user.getCompanyId());
		convertSetting.setUserId(user.getUserId());
		convertSetting.setUserName(user.getFullName());
		convertSetting.setType(type);

		/*UnicodeProperties settingsProperties =	convertSetting.getSettingsProperties();
		settingsProperties.put(type, typeSettings);*/
		convertSetting.setSettingsProperties(unicodeProperties);
		convertSettingPersistence.update(convertSetting);

		System.out.println("convertSetting = " + convertSetting);

		return convertSetting;
	}

	public ConvertSetting updateConvertSetting(long convertSettingId, String type, UnicodeProperties unicodeProperties) throws PortalException {
		ConvertSetting convertSetting = convertSettingPersistence.findByPrimaryKey(convertSettingId);
		validate(type);
		convertSetting.setType(type);
		/*UnicodeProperties settingsProperties =	convertSetting.getSettingsProperties();
		settingsProperties.put(type, typeSettings);*/
		convertSetting.setSettingsProperties(unicodeProperties);
		convertSettingPersistence.update(convertSetting);
		return convertSetting;
	}

	public String getSetting(String settingName, String propertyName, String defaultValue){
		ConvertSetting convertSetting = getConvertSettingByType(settingName);
		if (Validator.isNull(convertSetting)){
			return StringPool.BLANK;
		}
		UnicodeProperties documentProperties = convertSetting.getSettingsProperties();
		if (Validator.isNull(defaultValue)) {
			return documentProperties.getProperty(propertyName);
		}else{
			return documentProperties.getProperty(propertyName, defaultValue);
		}
	}

	public ConvertSetting getConvertSettingByType(String type){
		return convertSettingPersistence.fetchByType_First(type, null);
	}

	public void test(){
		System.out.println("test");
	}

	protected void validate(String type) throws PortalException {
		ConvertSetting convertSetting =  convertSettingPersistence.fetchByType_First(type, null);

		if (convertSetting == null) {
			throw new NoSuchConvertSettingException();
		}
	}
}