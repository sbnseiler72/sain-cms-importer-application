package ir.sain.cmsimporter.database;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public interface Finder {
    public default List<HashMap> executeQuery(String sql) throws SQLException, ClassNotFoundException {
        throw new UnsupportedOperationException();
    }

    public default void closeConnection() throws SQLException, ClassNotFoundException {
        throw new UnsupportedOperationException();
    }
}
