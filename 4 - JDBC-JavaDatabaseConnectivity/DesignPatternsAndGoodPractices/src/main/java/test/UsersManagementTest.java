package test;

import static data.DatabaseConnection.*;
import data.UserDAO;
import data.UserDaoJDBC;
import domain.UserDTO;
import java.sql.*;
import java.util.List;

public class UsersManagementTest {
    
    public static void main(String[] args) {
        
        Connection connection = null; 
        
        try {
            connection = getConnection();
            
            if (connection.getAutoCommit()) {
                connection.setAutoCommit(false); 
            }
            
            UserDAO userDao = new UserDaoJDBC(connection);
            
            List<UserDTO> users = userDao.select();
            
            users.forEach(user -> {
                System.out.println("DTO user: " + user);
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
