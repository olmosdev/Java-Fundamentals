package data;

import java.sql.*;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConnection {
    private static final String JDBC_URL = "jdbc:postgresql://localhost:5432/test";
    private static final String JDBC_USER = "postgres";
    private static final String JDBC_PASSWORD = "password";
    
    // To initialize the Connection Pool object
    public static DataSource getDataSource() {
        BasicDataSource ds = new BasicDataSource();
        ds.setUrl(JDBC_URL);
        ds.setUsername(JDBC_USER);
        ds.setPassword(JDBC_PASSWORD);
        // To set the initial connection pool size
        ds.setInitialSize(5); // Be careful about how many connections to the database we initialize by default
        return ds;
    }
    
    public static Connection getConnection() throws SQLException {
        return getDataSource().getConnection();
    }
    
    public static void closeConnection(ResultSet rs) throws SQLException {
        rs.close();
    }
    
    public static void closeConnection(Statement st) throws SQLException {
        st.close();
    }
    
    // PreparedStatement (Interface) performs better than Statement
    public static void closeConnection(PreparedStatement pdst) throws SQLException {
        pdst.close();
    }
    
    public static void closeConnection(Connection conn) throws SQLException {
        conn.close();
    }
}
