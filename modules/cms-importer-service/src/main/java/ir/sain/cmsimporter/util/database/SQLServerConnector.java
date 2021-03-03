package ir.sain.cmsimporter.util.database;

public class SQLServerConnector extends DatabaseConnectorImpl {

	/**
	 * @param userId
	 * @param password
	 * @param serverAddress
	 * @param databaseName
	 */
	public SQLServerConnector(
		String userId, String password, String serverAddress,
		String databaseName) {

		super(userId, password, serverAddress, databaseName, _CLASS_FOR_NAME);
	}

	@Override
	public String getJdbcURL() {
		return "jdbc:sqlserver://" + getServerAddress() + ";databaseName=" +
			getDatabaseName() + ";user=" + getUserId() + ";password=" +
				getPassword();
	}

	private static final String _CLASS_FOR_NAME =
		"com.microsoft.sqlserver.jdbc.SQLServerDriver";

}