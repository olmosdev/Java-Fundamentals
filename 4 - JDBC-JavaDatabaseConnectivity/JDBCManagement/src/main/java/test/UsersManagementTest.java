package test;

import data.UserDAO;
import domain.User;
import java.util.List;

public class UsersManagementTest {
    
    public static void main(String[] args) {
        UserDAO userDao = new UserDAO();
        int rows = 0;
        
        // SELECT
        List<User> users = userDao.select();
        users.forEach(user -> {
            System.out.println("user = " + user);
        });
        System.out.println("");
        
        // INSERT
        User newUser = new User("sirenia.lopez", "mycapy");
        rows = userDao.insert(newUser);
        users = userDao.select();
        users.forEach(user -> {
            System.out.println("user = " + user);
        });
        System.out.printf("%d records were added\n\n", rows);
        
        // UPDATE
        User modifiedUser = new User(2, "carmen.luna", "uwunt");
        rows = userDao.update(modifiedUser);
        users = userDao.select();
        users.forEach(user -> {
            System.out.println("user = " + user);
        });
        System.out.printf("%d records were affected\n\n", rows);
        
        // DELETE
        // Deliting a record
        User deletedUser = new User(4);
        rows = userDao.delete(deletedUser);
        users = userDao.select();
        users.forEach(user -> {
            System.out.println("user = " + user);
        });
        System.out.printf("%d records were deleted\n\n", rows);
    }
}
