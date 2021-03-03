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

package ir.sain.cmsimporter.util.impl;

import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMap;
import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMapFactory;
import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Luca Pellizzon
 */
@Component(immediate = true, service = SourceOrganizationServiceRegistry.class)
public class SourceOrganizationServiceRegistryImpl
	implements SourceOrganizationServiceRegistry {
	@Override
	public SourceOrganizationService getSourceOrganizationService(String key) {
		return _serviceTrackerMap.getService(key);
	}

	@Override
	public Map<String, SourceOrganizationService> getSourceOrganizationServices() {
		Map<String, SourceOrganizationService> sourceOrganizationMap =
				new HashMap<>();

		for (String key : _serviceTrackerMap.keySet()) {
			sourceOrganizationMap.put(
					key, _serviceTrackerMap.getService(key));
			System.out.println("key = " + key);
		}

		return Collections.unmodifiableMap(sourceOrganizationMap);
	}

	@Activate
	protected void activate(BundleContext bundleContext) {
		System.out.println("Activeeeeeee666eeee");
		_serviceTrackerMap = ServiceTrackerMapFactory.openSingleValueMap(
			bundleContext, SourceOrganizationService.class,
			"cms.importer.source.organization.key");
		for (String key : _serviceTrackerMap.keySet()) {
			System.out.println("key SourceOrganizationServiceRegistryImpl = " + key);
		}
	}

	@Deactivate
	protected void deactivate() {
		_serviceTrackerMap.close();
	}

	private ServiceTrackerMap<String, SourceOrganizationService> _serviceTrackerMap;

}