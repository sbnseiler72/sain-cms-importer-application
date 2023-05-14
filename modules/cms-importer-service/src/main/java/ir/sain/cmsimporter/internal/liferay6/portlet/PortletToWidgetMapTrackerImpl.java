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

import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMap;
import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMapFactory;

import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMap;
import ir.sain.cmsimporter.liferay6.portlet.PortletToWidgetMapTracker;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

/**
 * @author Nader Jafari
 */
@Component(immediate = true, service = PortletToWidgetMapTracker.class)
public class PortletToWidgetMapTrackerImpl
	implements PortletToWidgetMapTracker {

	@Override
	public PortletToWidgetMap getPortletToWidgetMap(String key) {
		return _portletToWidgetMapServiceTracker.getService(key);
	}

	@Override
	public Map<String, PortletToWidgetMap> getPortletToWidgetMaps() {
		Map<String, PortletToWidgetMap> portletToWidgetMapMap = new HashMap<>();

		for (String key : portletToWidgetMapMap.keySet()) {
			portletToWidgetMapMap.put(
				key, _portletToWidgetMapServiceTracker.getService(key));
		}

		return Collections.unmodifiableMap(portletToWidgetMapMap);
	}

	@Activate
	protected void activate(BundleContext bundleContext) {
		_portletToWidgetMapServiceTracker =
			ServiceTrackerMapFactory.openSingleValueMap(
				bundleContext, PortletToWidgetMap.class,
				"liferay6.portlet.key");
	}

	@Deactivate
	protected void deactivate() {
		_portletToWidgetMapServiceTracker.close();
	}

	private ServiceTrackerMap<String, PortletToWidgetMap>
		_portletToWidgetMapServiceTracker;

}