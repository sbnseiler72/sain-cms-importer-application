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

package ir.sain.cmsimporter.internal.liferay6.layout.template;

import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMap;
import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMapFactory;

import ir.sain.cmsimporter.liferay6.layout.template.LayoutTemplateGridMap;
import ir.sain.cmsimporter.liferay6.layout.template.LayoutTemplateGridMapTracker;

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
@Component(immediate = true, service = LayoutTemplateGridMapTracker.class)
public class LayoutTemplateGridMapTrackerImpl
	implements LayoutTemplateGridMapTracker {

	@Override
	public LayoutTemplateGridMap getLayoutTemplateGridMap(String key) {
		return _layoutTemplateGridMapTracker.getService(key);
	}

	@Override
	public Map<String, LayoutTemplateGridMap> getLayoutTemplateGridMaps() {
		Map<String, LayoutTemplateGridMap> layoutTemplateGridMapHashMap =
			new HashMap<>();

		for (String key : _layoutTemplateGridMapTracker.keySet()) {
			layoutTemplateGridMapHashMap.put(
				key, _layoutTemplateGridMapTracker.getService(key));
		}

		return Collections.unmodifiableMap(layoutTemplateGridMapHashMap);
	}

	@Activate
	protected void activate(BundleContext bundleContext) {
		_layoutTemplateGridMapTracker =
			ServiceTrackerMapFactory.openSingleValueMap(
				bundleContext, LayoutTemplateGridMap.class,
				"liferay6.template.key");
	}

	@Deactivate
	protected void deactivate() {
		_layoutTemplateGridMapTracker.close();
	}

	private ServiceTrackerMap<String, LayoutTemplateGridMap>
		_layoutTemplateGridMapTracker;

}