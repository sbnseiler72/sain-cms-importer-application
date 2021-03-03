package ir.sain.cmsimporter.util.impl;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessServiceRegistry;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.Map;

@Component(immediate = true, service = ConvertProcessUtils.class)

public class ConvertProcessUtilsImpl implements ConvertProcessUtils {


    @Override
    public ConvertProcess getConvertProcess(String sourceOrganizationKey, String convertResourceKey) {
        return _convertProcessServiceRegistry.getConvertProcess(sourceOrganizationKey, convertResourceKey);
    }

    @Override
    public Map<String, ConvertProcess> getConvertProcesses(String sourceOrganizationKey) {
        return _convertProcessServiceRegistry.getConvertProcesses(sourceOrganizationKey);
    }

    @Reference
    protected ConvertProcessServiceRegistry
            _convertProcessServiceRegistry;

}
