package ir.sain.cmsimporter.finders.oy;


import com.liferay.portal.kernel.dao.jdbc.DataSourceFactoryUtil;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.FinderUtils;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.util.database.PostgresConnector;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Properties;

@Component(
        immediate = true,
        service = Liferay6FinderUtils.class
)

public class Liferay6FinderUtils implements FinderUtils {


    public Liferay6Finder getFinder() {

//Todo read configuration

//        local

        String username = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
                ConvertSettingConstants.PERSIAN_DATABASE_USERNAME, null);
        String password = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
                ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, null);
        String address = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
                ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, null);
        String name = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
                ConvertSettingConstants.PERSIAN_DATABASE_NAME, null);

        DatabaseConnector postgresConnector = new PostgresConnector(username,password,
                address,name,"5432");

//        remote

//        DatabaseConnector postgresConnector = new PostgresConnector("liferay","sePehrDB",
//                "localhost","ostanyazdold","5432");


        return new Liferay6Finder(postgresConnector);

    }

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;

}
