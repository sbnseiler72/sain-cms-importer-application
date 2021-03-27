package ir.sain.cmsimporter.util.database;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.Validator;
import ir.sain.cmsimporter.database.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DatabaseConnectorImpl implements DatabaseConnector {

    /**
     * @param userId
     * @param password
     * @param serverAddress
     * @param databaseName
     * @param classForName
     */
    public DatabaseConnectorImpl(
            String userId, String password, String serverAddress,
            String databaseName, String classForName) {

        this._userId = userId;
        this._password = password;
        this._serverAddress = serverAddress;
        this._databaseName = databaseName;
        this._classForName = classForName;
    }

    @Override
    public List<HashMap> executeQuery(String sql)
            throws Exception {
        Statement statement = null;
        ResultSet resultSet = null;

        long startTime = System.currentTimeMillis();
        Connection connection = getConnection();
        try {
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);
            ResultSetMetaData md = resultSet.getMetaData();

            int columns = md.getColumnCount();
            ArrayList list = new ArrayList(50);

            while (resultSet.next()) {

                HashMap row = new HashMap(columns);
                for (int i = 1; i <= columns; ++i) {
                    row.put(md.getColumnName(i), resultSet.getObject(i));
                }
                list.add(row);

            }

            return list;

        } finally {
            if (Validator.isNotNull(connection)) {
                connection.close();
            }

            if (Validator.isNotNull(statement)) {
                statement.close();
            }

            if (Validator.isNotNull(resultSet)) {
                resultSet.close();
            }

            long endTime = System.currentTimeMillis();

            if (_log.isDebugEnabled()) {
                _log.debug("The query is: " + sql);
                _log.debug("Query executed in " + (endTime - startTime) + " ms and connection closed successfully.");
            }
        }

    }

    public String getClassForName() {
        return _classForName;
    }

    @Override
    public Connection getConnection()
            throws Exception {

        Class.forName(this._classForName);
        Connection connection = DriverManager.getConnection(getJdbcURL());

        DatabaseMetaData metaObj = connection.getMetaData();

        if (_log.isDebugEnabled()) {
            _log.debug(
                    "Driver Name?= " + metaObj.getDriverName() +
                            ", Driver Version?= " + metaObj.getDriverVersion() +
                            ", Product Name?= " +
                            metaObj.getDatabaseProductName() +
                            ", Product Version?= " +
                            metaObj.getDatabaseProductVersion());
        }

        return connection;
    }

    public String getDatabaseName() {
        return _databaseName;
    }

    public String getPassword() {
        return _password;
    }

    public String getServerAddress() {
        return _serverAddress;
    }

    public String getUserId() {
        return _userId;
    }

    private static final Log _log = LogFactoryUtil.getLog(
            DatabaseConnectorImpl.class);

    private String _classForName;
    private String _databaseName;
    private String _password;
    private String _serverAddress;
    private String _userId;

}