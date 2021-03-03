package ir.sain.cmsimporter.util.impl;

import ir.sain.cmsimporter.source.SourceOrganizationService;
import ir.sain.cmsimporter.source.SourceOrganizationServiceRegistry;
import ir.sain.cmsimporter.source.SourceOrganizationUtils;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(immediate = true, service = SourceOrganizationUtils.class)
public class SourceOrganizationUtilsImpl implements SourceOrganizationUtils {

    @Override
    public SourceOrganizationService getSourceOrganizationService(String key){
        return _sourceOrganizationServiceRegistry.getSourceOrganizationService(key);
    }

    @Reference
    private SourceOrganizationServiceRegistry
            _sourceOrganizationServiceRegistry;
}


