package ir.sain.cmsimporter.util.database;

import com.liferay.portal.kernel.dao.jdbc.DataSourceFactoryUtil;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class PostgresConnector extends DatabaseConnectorImpl {

    /**
     * @param userId
     * @param password
     * @param serverAddress
     * @param databaseName
     */
    public PostgresConnector(
            String userId, String password, String serverAddress,
            String databaseName, String port) {

        super(userId, password, serverAddress, databaseName, null);

        _props = new Properties();
        _props.setProperty("driverClassName", "org.postgresql.Driver");
        _props.setProperty("url", "jdbc:postgresql://" + serverAddress + ":" + port + "/" + databaseName);
        _props.setProperty("username", userId);
        _props.setProperty("password", password);

    }

    @Override
    public Connection getConnection() throws Exception {

        if(_dataSource == null){
            _dataSource = DataSourceFactoryUtil.initDataSource(_props);
        }

        if ((_connection == null || _connection.isClosed()) ) {
                _connection = _dataSource.getConnection();
        }

        return _connection;
    }

    private Properties _props;
    private Connection _connection;
    private DataSource _dataSource;
}