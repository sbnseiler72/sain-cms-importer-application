package ir.sain.cmsimporter.util;

import com.liferay.petra.io.OutputStreamWriter;
import com.liferay.petra.io.unsync.UnsyncBufferedWriter;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.*;

public class CSVReportUtil implements AutoCloseable {


    public CSVReportUtil(String csvFileName) throws FileNotFoundException {
        File outputDir = new File(System.getProperty("liferay.home")+ "/data/cms-importer-reports");

        outputDir.mkdirs();

        _csvWriter =  new UnsyncBufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(
                                new File(outputDir, csvFileName.concat(".csv")))),
                _WRITER_BUFFER_SIZE);;
        _csvFileName = csvFileName;
    }


    public void addRecord(Object ...values) {
        if (_content.length() != 0) {
            _content.append(StringPool.NEW_LINE);
        }



        for (int i = 0; i < values.length; i++) {
            _content.append(i == 0 ? _getValue(values[i]) : StringPool.COMMA + _getValue(values[i]));
        }
    }


    private String _getValue(Object obj) {
        if (obj == null) {
            return StringPool.BLANK;
        }

        if (obj instanceof Integer ||
                obj instanceof Long ||
                obj instanceof Float ||
                obj instanceof Boolean ||
                obj instanceof Double ||
                obj instanceof String) {
            return String.valueOf(obj);
        } else {
            return GetterUtil.getString(obj);
        }
    }


    public void writeToFile() throws IOException {


        Writer writer = _csvWriter;

        if (writer == null) {
            throw new IllegalArgumentException(
                    "Unknown CSV file name: " + _csvFileName);
        }

        writer.append(_content.toString());

    }


    public static String createHyperLink(String link) {
        return "=HYPERLINK(\"" + link + "\")";
    }

    private static final int _WRITER_BUFFER_SIZE = 16 * 1024;

    @Override
    public void close() throws Exception {
        writeToFile();
        _csvWriter.close();
    }

    private StringBuffer _content = new StringBuffer();
    private final Writer _csvWriter;


    private final String _csvFileName;
}
