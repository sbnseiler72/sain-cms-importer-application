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
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceContext;

import ir.sain.cmsimporter.constants.CategoryMapConstants;
import ir.sain.cmsimporter.exception.NoSuchLayoutMapException;
import ir.sain.cmsimporter.model.LayoutMap;
import ir.sain.cmsimporter.service.base.LayoutMapLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Nader Jafari
 */
@Component(
	property = "model.class.name=ir.sain.cmsimporter.model.LayoutMap",
	service = AopService.class
)
public class LayoutMapLocalServiceImpl extends LayoutMapLocalServiceBaseImpl {

	public LayoutMap addLayoutMap(
			String srcGroupId, long desGroupId, long srcLayoutId,
			long desLayoutId, ServiceContext serviceContext)
		throws PortalException {

		long layoutMapId = counterLocalService.increment();

		LayoutMap layoutMap = layoutMapPersistence.create(layoutMapId);

		layoutMap.setSrcGroupId(srcGroupId);
		layoutMap.setSrcLayoutId(srcLayoutId);

		layoutMap.setDesGroupId(desGroupId);
		layoutMap.setDesLayoutId(desLayoutId);

		layoutMap.setStatus(CategoryMapConstants.STATUS_CONVERTED);

		return layoutMapPersistence.update(layoutMap);
	}

	public LayoutMap fetchLayoutMap(String srcGroupId, long srcLayoutId) {
		return layoutMapPersistence.fetchBySG_SL(srcGroupId, srcLayoutId);
	}

	public LayoutMap getLayoutMap(long desGroupId, long desLayoutId)
		throws NoSuchLayoutMapException {

		return layoutMapPersistence.findByDG_DL(desGroupId, desLayoutId);
	}

	public LayoutMap getLayoutMap(String srcGroupId, long srcLayoutId)
		throws NoSuchLayoutMapException {

		return layoutMapPersistence.findBySG_SL(srcGroupId, srcLayoutId);
	}

	public List<LayoutMap> getLayoutMaps(String srcGroupId)
		throws NoSuchLayoutMapException {

		return layoutMapPersistence.findBySRCGroupId(srcGroupId);
	}

}