// DAO = Data Access Object
package data;

import static data.DatabaseConnection.*;
import domain.Person;
import java.sql.*;
import java.util.*;

public class PersonDAO {

    // SELECT, INSERT, UPDATE & DELETE
    private static final String SQL_SELECT = "SELECT person_id, first_name, last_name, mail, telephone_number FROM person;";
    // Using values better known as "Hard-coded"
    //https://purpletutor.com/coding/hard-coding/#:~:text=Hard%2Dcoded%20values%20are%20rigid,recompiling%2C%20and%20redeploying%20the%20application.
    private static final String SQL_INSERT = "INSERT INTO person (first_name, last_name, mail, telephone_number) VALUES (?, ?, ?, ?);";
    private static final String SQL_UPDATE = "UPDATE person SET first_name = ?, last_name = ?, mail = ?, telephone_number = ? WHERE person_id = ?";
    private static final String SQL_DELETE = "DELETE FROM person WHERE person_id = ?";
    
    public List<Person> select() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Person person = null;
        List<Person> people = new ArrayList<>();
        
        try {
            conn = getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                int personId = rs.getInt("person_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String mail = rs.getString("mail");
                String telephoneNumber = rs.getString("telephone_number");
                
                person = new Person(personId, firstName, lastName, mail, telephoneNumber);
                people.add(person);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            try {
                DatabaseConnection.closeConnection(rs);
                DatabaseConnection.closeConnection(stmt);
                DatabaseConnection.closeConnection(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        return people;
    }
    
    public int insert(Person person) {
        Connection conn = null;
        PreparedStatement pdst = null;
        int records = 0;
        
        try {
            conn = getConnection();
            pdst = conn.prepareStatement(SQL_INSERT);
            
            pdst.setString(1, person.getFirstName());
            pdst.setString(2, person.getLastName());
            pdst.setString(3, person.getMail());
            pdst.setString(4, person.getTelephoneNumber());
            
            // How we're altering elements within the database, we need to use "executeUpdate" instead of "executeQuery"
            records = pdst.executeUpdate(); // This method can execute "INSERT", "UPDATE" & "DELETE" statements
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            try {
                closeConnection(pdst);
                closeConnection(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        return records;
    }
    
    public int update(Person person) {
        Connection conn = null;
        PreparedStatement pdst = null;
        int records = 0;
        
        try {
            conn = getConnection();
            pdst = conn.prepareStatement(SQL_UPDATE);
            
            pdst.setString(1, person.getFirstName());
            pdst.setString(2, person.getLastName());
            pdst.setString(3, person.getMail());
            pdst.setString(4, person.getTelephoneNumber());
            pdst.setInt(5, person.getPersonId());
            
            records = pdst.executeUpdate(); 
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            try {
                closeConnection(pdst);
                closeConnection(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        return records;
    }
    
    public int delete(Person person) {
        Connection conn = null;
        PreparedStatement pdst = null;
        int records = 0;
        
        try {
            conn = getConnection();
            pdst = conn.prepareStatement(SQL_DELETE);
            
            pdst.setInt(1, person.getPersonId());
            
            records = pdst.executeUpdate(); 
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            try {
                closeConnection(pdst);
                closeConnection(conn);
            } catch (SQLException ex) {
                ex.printStackTrace(System.out);
            }
        }
        
        return records;
    }
}
