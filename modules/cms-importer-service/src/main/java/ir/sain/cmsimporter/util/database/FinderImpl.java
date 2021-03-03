package ir.sain.cmsimporter.util.database;

import ir.sain.cmsimporter.database.DatabaseConnector;
import ir.sain.cmsimporter.database.Finder;

import java.sql.SQLException;
import java.util.List;

public class FinderImpl implements Finder {

    public FinderImpl(DatabaseConnector databaseConnector) {
        _databaseConnector = databaseConnector;
    }

    @Override
    public List executeQuery(String sql) throws SQLException, ClassNotFoundException {

        System.out.println("sql = " + sql);

        return _databaseConnector.executeQuery(sql);
    }

    protected static final String ORDER_BY_ASC = " ASC";

    protected static final String ORDER_BY_ASC_HAS_NEXT = " ASC, ";

    protected static final String ORDER_BY_CLAUSE = " ORDER BY ";

    protected static final String ORDER_BY_DESC = " DESC";

    protected static final String ORDER_BY_DESC_HAS_NEXT = " DESC, ";

    protected static final String WHERE_AND = " AND ";

    protected static final String WHERE_GREATER_THAN = " >= ? ";

    protected static final String WHERE_GREATER_THAN_HAS_NEXT = " >= ? AND ";

    protected static final String WHERE_LESSER_THAN = " <= ? ";

    protected static final String WHERE_LESSER_THAN_HAS_NEXT = " <= ? AND ";

    protected static final String WHERE_OR = " OR ";

    private DatabaseConnector _databaseConnector;

}
