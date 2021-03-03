package ir.sain.cmsimporter.database;


import org.osgi.annotation.versioning.ProviderType;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

@ProviderType
public interface DatabaseConnector {

	public default List<HashMap> executeQuery(String SQL)
		throws ClassNotFoundException, SQLException {

		throw new UnsupportedOperationException();
	}

	public default Connection getConnection()
		throws ClassNotFoundException, SQLException {

		throw new UnsupportedOperationException();
	}

	/**
	 * @return full JDBC URL that use in connection method
	 */
	public default String getJdbcURL() {
		throw new UnsupportedOperationException();
	}

}