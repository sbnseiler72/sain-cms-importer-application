package ir.sain.cmsimporter.util.impl;


import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringBundler;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.model.OrganizationMap;
import org.apache.commons.lang3.time.StopWatch;

import javax.servlet.http.HttpServletRequest;

public abstract class BaseConvertProcess implements ConvertProcess {

    @Override
    public void convert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) {
        try {


            StopWatch stopWatch = new StopWatch();

            stopWatch.start();

            if (_log.isInfoEnabled()) {
                Class<?> clazz = getClass();

                _log.info("Starting conversion for " + clazz.getName());
            }

            doConvert(organizationMap,httpServletRequest);

            if (_log.isInfoEnabled()) {
                Class<?> clazz = getClass();

                _log.info(
                        StringBundler.concat(
                                "Finished conversion for ", clazz.getName(), " in ",
                                String.valueOf(stopWatch.getTime()), " ms"));
            }
        } catch (Exception e) {
            _log.error(e);
        } finally {
            if (_log.isInfoEnabled()) {
                Class<?> clazz = getClass();

                _log.info(
                        StringBundler.concat(
                                "Closed conversion for ", clazz.getName()));
            }
        }
    }

    protected abstract void doConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception;

    private static final Log _log = LogFactoryUtil.getLog(
            BaseConvertProcess.class);

}
