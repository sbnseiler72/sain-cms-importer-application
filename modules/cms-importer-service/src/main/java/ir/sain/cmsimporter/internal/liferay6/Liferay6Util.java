package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.FileUtil;

import java.io.File;
import java.io.IOException;

public class Liferay6Util {

    public static File getImageFile(String rootFolder, String fullImageName,String type) {

        File smallImageFile = null;
        String filePath = rootFolder + StringPool.SLASH + 0 + StringPool.SLASH +
                0 + StringPool.SLASH + fullImageName + StringPool.SLASH + "1.0";
        File file = new File(filePath);

        if(file!= null && file.exists()){
            smallImageFile = FileUtil.createTempFile(type);

            try {
                FileUtil.write(smallImageFile, FileUtil.getBytes(file));
            } catch (IOException e) {
                _log.error(e);
            }
        }

        return smallImageFile;
    }


    private static final Log _log = LogFactoryUtil.getLog(
            Liferay6Util.class);

}
