package test;

// https://jdbc.postgresql.org/documentation/use/#system-properties
import java.sql.*;
import java.util.Properties;

public class TestPostgreSqlJDBC {

    public static void main(String[] args) {
        // Coonection to POstgreSQL
        String url = "jdbc:postgresql://localhost:5432/test";
        Properties props = new Properties();

        props.setProperty("user", "postgres");
        props.setProperty("password", "password");
        props.setProperty("ssl", "false");

        try {
            Connection conn = DriverManager.getConnection(url, props);
            // Making Queries
            Statement st = conn.createStatement(); // Interface <-> Interface Implementation or class that implements the interface (PostgreSQL Implementation)
            ResultSet rs = st.executeQuery("SELECT person_id, first_name, last_name, mail FROM person");
            while (rs.next()) {
                System.out.print("person_id: " + rs.getInt("person_id") + " "); // ColumnLabel or ColumnIndex
                System.out.print("first_name: " + rs.getString(2) + " "); // Indexes start from 1
                System.out.print("last_name: " + rs.getString("last_name") + " ");
                System.out.print("mail: " + rs.getString("mail") + "\n");
            }
            rs.close();
            st.close();
            conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }

    }
}
