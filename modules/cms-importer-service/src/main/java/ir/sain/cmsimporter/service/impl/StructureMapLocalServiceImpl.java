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

import com.liferay.dynamic.data.mapping.exception.NoSuchStructureException;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.SystemEventConstants;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.systemevent.SystemEvent;

import ir.sain.cmsimporter.exception.NoSuchStructureMapException;
import ir.sain.cmsimporter.model.StructureMap;
import ir.sain.cmsimporter.service.base.StructureMapLocalServiceBaseImpl;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author S.Abolfazl Eftekhari
 */
@Component(
	property = "model.class.name=ir.sain.cmsimporter.model.StructureMap",
	service = AopService.class
)
public class StructureMapLocalServiceImpl
	extends StructureMapLocalServiceBaseImpl {

	public StructureMap addStructureMap(
			String srcStructureId, String srcGroupId, long desStructureId,
			long desGroupId, String title, ServiceContext serviceContext)
		throws PortalException {

		StructureMap structureMapExist = structureMapPersistence.fetchByDG_DS(
			desGroupId, desStructureId);

		if (structureMapExist != null) {
			throw new NoSuchStructureMapException(
				"There is exist another structure map by srcGroupId: " +
					srcGroupId);
		}

		User user = userLocalService.getUser(serviceContext.getUserId());

		long structureMapId = counterLocalService.increment();

		StructureMap structureMap = structureMapPersistence.create(
			structureMapId);

		structureMap.setUserId(user.getUserId());
		structureMap.setUserName(user.getFullName());
		structureMap.setUuid(serviceContext.getUuid());

		structureMap.setSrcStructureId(srcStructureId);
		structureMap.setSrcGroupId(srcGroupId);

		structureMap.setDesStructureId(desStructureId);
		structureMap.setDesGroupId(desGroupId);
		structureMap.setTitle(title);

		return structureMapPersistence.update(structureMap);
	}

	@Indexable(type = IndexableType.DELETE)
	@Override
	@SystemEvent(type = SystemEventConstants.TYPE_DELETE)
	public StructureMap deleteStructureMap(long structureMapId)
		throws PortalException {

		StructureMap structureMap = structureMapPersistence.fetchByPrimaryKey(
			structureMapId);

		try {
			ddmStructureLocalService.deleteStructure(
				structureMap.getDesStructureId());
		}
		catch (NoSuchStructureException noSuchStructureException) {
		}

		structureMapPersistence.remove(structureMapId);

		return structureMap;
	}

	public StructureMap getStructureMapByDG_DS(
			long desGroupId, long desStructureId)
		throws NoSuchStructureMapException {

		return structureMapPersistence.findByDG_DS(desStructureId, desGroupId);
	}

	public StructureMap getStructureMapBySG_SS(
			String srcGroupId, String srcStructureId)
		throws NoSuchStructureMapException {

		return structureMapPersistence.findBySG_SS(srcStructureId, srcGroupId);
	}

	public void removeAll() {
		structureMapPersistence.removeAll();
	}

	@Reference
	protected DDMStructureLocalService ddmStructureLocalService;

}