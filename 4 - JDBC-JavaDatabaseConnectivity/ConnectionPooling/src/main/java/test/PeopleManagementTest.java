package test;

import static data.DatabaseConnection.*;
import data.PersonDAO;
import data.PersonDaoJDBC;
import domain.PersonDTO;
import java.sql.*;
import java.util.List;

public class PeopleManagementTest {
    
    public static void main(String[] args) {
        
        Connection connection = null;
        
        try {
            connection = getConnection();
           
            if (connection.getAutoCommit()) {
                connection.setAutoCommit(false); 
            }
            
            // PersonDaoJDBC personDaoJdbc = new PersonDaoJDBC(connection); Using the concrete class
            // On the left: Using interface (interface type) = On the right: JDBC implementation (class that implements the interface)
            PersonDAO personDao = new PersonDaoJDBC(connection); // Ctrl + r to rename
            
            List<PersonDTO> people = personDao.select(); // Ctrl + click on "select()"
            
            people.forEach(person -> {
                System.out.println("DTO person: " + person);
            });
            
            connection.commit();
            System.out.println("Commit successfully");
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
            System.out.println("An error has occurred. Entering to ROLLBACK");
            
            try {
                connection.rollback();
            } catch (SQLException ex1) {
                ex1.printStackTrace(System.out);
            }
        }
        
    }
}
