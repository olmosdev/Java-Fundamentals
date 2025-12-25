package test;

import static data.DatabaseConnection.*;
import data.PersonDAO;
import domain.Person;
import java.sql.*;

public class PeopleManagementTest {
    
    public static void main(String[] args) {
        
        Connection connection = null;
        
        try {
            connection = getConnection();
            
            // Is the connection in autocommit mode?
            if (connection.getAutoCommit()) {
                connection.setAutoCommit(false); // To do a commit or Rollback
            }
            
            PersonDAO personDao = new PersonDAO(connection);
            Person updatePerson = new Person();
            Person newPerson = new Person();
            
            updatePerson.setPersonId(14);
            updatePerson.setFirstName("Sara Lin");
            updatePerson.setLastName("Almaraz");
            updatePerson.setMail("sa@example.com");
            updatePerson.setTelephoneNumber("1122556644");
            personDao.update(updatePerson);
            
            newPerson.setFirstName("Ruby");
            // Causing an error on purpose (exceeding the 45 characters set in the database)
            // newPerson.setLastName("Delgadilloooooooooooooooooooooooooooooooooooooooooooooooooooo");
            newPerson.setLastName("Delgadillo");
            personDao.insert(newPerson);
            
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
