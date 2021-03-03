package ir.sain.cmsimporter.convert;

import ir.sain.cmsimporter.source.SourceOrganizationService;

import java.util.Map;

public interface ConvertProcessUtils {
    public ConvertProcess getConvertProcess(String sourceOrganizationKey, String convertResourceKey);

    public Map<String, ConvertProcess> getConvertProcesses(String sourceOrganizationKey);
}
