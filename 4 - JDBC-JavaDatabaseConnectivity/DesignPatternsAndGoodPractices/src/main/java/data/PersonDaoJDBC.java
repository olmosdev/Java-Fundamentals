package data;

import static data.DatabaseConnection.*;
import domain.PersonDTO;
import java.sql.*;
import java.util.*;

public class PersonDaoJDBC implements PersonDAO {
    
    private Connection transactionalConnection;

    private static final String SQL_SELECT = "SELECT person_id, first_name, last_name, mail, telephone_number FROM person;";
    private static final String SQL_INSERT = "INSERT INTO person (first_name, last_name, mail, telephone_number) VALUES (?, ?, ?, ?);";
    private static final String SQL_UPDATE = "UPDATE person SET first_name = ?, last_name = ?, mail = ?, telephone_number = ? WHERE person_id = ?";
    private static final String SQL_DELETE = "DELETE FROM person WHERE person_id = ?";
    
    public PersonDaoJDBC() {
        
    }
    
    public PersonDaoJDBC(Connection transactionalConnection) {
        this.transactionalConnection = transactionalConnection;
    }
    
    public List<PersonDTO> select() throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        PersonDTO person = null;
        List<PersonDTO> people = new ArrayList<>();
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                int personId = rs.getInt("person_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String mail = rs.getString("mail");
                String telephoneNumber = rs.getString("telephone_number");
                
                person = new PersonDTO(personId, firstName, lastName, mail, telephoneNumber);
                people.add(person);
            }
        } finally {
            DatabaseConnection.closeConnection(rs);
            DatabaseConnection.closeConnection(stmt);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return people;
    }
    
    public int insert(PersonDTO person) throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        int records = 0;
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_INSERT);
            
            pdst.setString(1, person.getFirstName());
            pdst.setString(2, person.getLastName());
            pdst.setString(3, person.getMail());
            pdst.setString(4, person.getTelephoneNumber());
            
            // How we're altering elements within the database, we need to use "executeUpdate" instead of "executeQuery"
            records = pdst.executeUpdate(); // This method can execute "INSERT", "UPDATE" & "DELETE" statements
        } finally {
            closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return records;
    }
    
    public int update(PersonDTO person) throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        int records = 0;
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_UPDATE);
            
            pdst.setString(1, person.getFirstName());
            pdst.setString(2, person.getLastName());
            pdst.setString(3, person.getMail());
            pdst.setString(4, person.getTelephoneNumber());
            pdst.setInt(5, person.getPersonId());
            
            records = pdst.executeUpdate(); 
        } finally {
            closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return records;
    }
    
    public int delete(PersonDTO person) throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        int records = 0;
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_DELETE);
            
            pdst.setInt(1, person.getPersonId());
            
            records = pdst.executeUpdate(); 
        } finally {
            closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return records;
    }
}
