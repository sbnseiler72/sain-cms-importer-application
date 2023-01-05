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

import com.liferay.portal.aop.AopService;

import ir.sain.cmsimporter.service.base.ConvertSettingServiceBaseImpl;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the convert setting remote service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>ir.sain.cmsimporter.service.ConvertSettingService</code> interface.
 *
 * <p>
 * This is a remote service. Methods of this service are expected to have security checks based on the propagated JAAS credentials because this service can be accessed remotely.
 * </p>
 *
 * @author Nader Jafari
 * @see ConvertSettingServiceBaseImpl
 */
@Component(
	property = {
		"json.web.service.context.name=ci",
		"json.web.service.context.path=ConvertSetting"
	},
	service = AopService.class
)
public class ConvertSettingServiceImpl extends ConvertSettingServiceBaseImpl {

	/**
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never reference this class directly. Always use <code>ir.sain.cmsimporter.service.ConvertSettingServiceUtil</code> to access the convert setting remote service.
	 */

}