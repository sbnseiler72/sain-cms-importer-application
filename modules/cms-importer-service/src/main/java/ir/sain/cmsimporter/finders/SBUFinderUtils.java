package ir.sain.cmsimporter.finders;


import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.FinderUtils;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.util.database.SQLServerConnector;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
        immediate = true,
        service = SBUFinderUtils.class
)

public class SBUFinderUtils implements FinderUtils {


    public SBUFinder getFinder() {

        String currentDatabase = _convertSettingLocalService.getSetting(ConvertSettingConstants.CURRENT_DATABASE_SETTING, ConvertSettingConstants.CURRENT_DATABASE, "persian");
        DatabaseConnector sqlServerConnector;
        if (Validator.isNull(currentDatabase)){
            sqlServerConnector = new SQLServerConnector("sa", "Pass!@#$", "192.168.233.20", "WSS_Content_NewPortal");
        }else {

            String username;
            String password;
            String address;
            String name;

            if (currentDatabase.equals("persian")) {
                username = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING, ConvertSettingConstants.PERSIAN_DATABASE_USERNAME, null);
                password = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING, ConvertSettingConstants.PERSIAN_DATABASE_PASSWORD, null);
                address = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING, ConvertSettingConstants.PERSIAN_DATABASE_ADDRESS, null);
                name = _convertSettingLocalService.getSetting(ConvertSettingConstants.PERSIAN_DATABASE_SETTING, ConvertSettingConstants.PERSIAN_DATABASE_NAME, null);
            } else {
                username = _convertSettingLocalService.getSetting(ConvertSettingConstants.ENGLISH_DATABASE_SETTING, ConvertSettingConstants.ENGLISH_DATABASE_USERNAME, null);
                password = _convertSettingLocalService.getSetting(ConvertSettingConstants.ENGLISH_DATABASE_SETTING, ConvertSettingConstants.ENGLISH_DATABASE_PASSWORD, null);
                address = _convertSettingLocalService.getSetting(ConvertSettingConstants.ENGLISH_DATABASE_SETTING, ConvertSettingConstants.ENGLISH_DATABASE_ADDRESS, null);
                name = _convertSettingLocalService.getSetting(ConvertSettingConstants.ENGLISH_DATABASE_SETTING, ConvertSettingConstants.ENGLISH_DATABASE_NAME, null);
            }

//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "102030", "192.168.10.150", "WSS_Content_PR");
//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "102030", "192.168.10.150", "WSS_Content_enSite");
//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "102030", "localhost:1433", "WSS_Content_PR");
//        DatabaseConnector sqlServerConnector = new SQLServerConnector("sa", "Pass!@#$", "192.168.233.20", "WSS_Content_NewPortal");
            sqlServerConnector = new SQLServerConnector(username, password, address, name);
        }
        return new SBUFinder(sqlServerConnector);
    }

    @Reference
    private ConvertSettingLocalService _convertSettingLocalService;

}
