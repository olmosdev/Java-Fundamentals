package data;

import java.sql.*;
import java.util.Properties;

public class DatabaseConnection {
    private static final String JDBC_URL = "jdbc:postgresql://localhost:5432/test";
    private static final String JDBC_USER = "postgres";
    private static final String JDBC_PASSWORD = "password";
    
    public static Properties props() {
        Properties props = new Properties();
        props.setProperty("user", JDBC_USER);
        props.setProperty("password", JDBC_PASSWORD);
        props.setProperty("ssl", "false");
        return props;
    }
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, props());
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
