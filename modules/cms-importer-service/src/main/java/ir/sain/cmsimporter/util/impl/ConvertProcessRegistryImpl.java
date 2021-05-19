/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 * <p>
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 * <p>
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package ir.sain.cmsimporter.util.impl;

import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMap;
import com.liferay.osgi.service.tracker.collections.map.ServiceTrackerMapFactory;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessServiceRegistry;
import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * @author Luca Pellizzon
 */
@Component(immediate = true, service = ConvertProcessServiceRegistry.class)
public class ConvertProcessRegistryImpl
        implements ConvertProcessServiceRegistry {

    @Override
    public ConvertProcess getConvertProcess(String sourceOrganizationKey, String convertResourceKey) {
        List<ConvertProcess> convertProcesses = _serviceTrackerMap.getService(sourceOrganizationKey);
        Predicate<ConvertProcess> byKey = convertProcess -> convertProcess.getKey().equals(convertResourceKey);
        return convertProcesses != null ? convertProcesses.stream().filter(byKey).findFirst().orElse(null) : null;
    }

    @Override
    public Map<String, ConvertProcess> getConvertProcesses(String sourceOrganizationKey) {
        Map<String, ConvertProcess> convertProcessMap =
                new HashMap<>();

        List<ConvertProcess> convertProcesses = _serviceTrackerMap.getService(sourceOrganizationKey);

        if (convertProcesses == null) return new HashMap<>(0);

        for (int i = 0; i < convertProcesses.size(); i++) {
            ConvertProcess convertProcess = convertProcesses.get(i);
            convertProcessMap.put(convertProcess.getKey(), convertProcess);
        }


        return Collections.unmodifiableMap(convertProcessMap);
    }

    @Activate
    protected void activate(BundleContext bundleContext) {
        _serviceTrackerMap = ServiceTrackerMapFactory.openMultiValueMap(
                bundleContext, ConvertProcess.class,
                "cms.importer.source.organization.key");
    }

    @Deactivate
    protected void deactivate() {
        _serviceTrackerMap.close();
    }

    private ServiceTrackerMap<String, List<ConvertProcess>> _serviceTrackerMap;

}