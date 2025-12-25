package test;

import static data.DatabaseConnection.*;
import data.UserDAO;
import domain.User;
import java.sql.*;

public class UsersManagementTest {
    
    public static void main(String[] args) {
        
        Connection connection = null; 
        
        try {
            connection = getConnection();
            
            if (connection.getAutoCommit()) {
                connection.setAutoCommit(false); 
            }
            
            UserDAO userDao = new UserDAO(connection);
            User updateUser = new User();
            User newUser = new User();
            
            updateUser.setUserId(7);
            updateUser.setUsername("karol.hernandez");
            updateUser.setPassword("secret");
            userDao.update(updateUser);
            
            newUser.setUsername("defani.mariel");
            // Causing an error on purpose (exceeding the 45 characters set in the database)
            // newUser.setPassword("nothiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiing");
            newUser.setPassword("nothing");
            userDao.insert(newUser);
            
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
