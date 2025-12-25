package data;

import static data.DatabaseConnection.*;
import domain.User; // Ctrl + h
import java.sql.*;
import java.util.*;

public class UserDAO {
    
    private Connection transactionalConnection;

    private static final String SQL_SELECT = "SELECT user_id, username, password FROM users;";
    private static final String SQL_INSERT = "INSERT INTO users (username, password) VALUES (?, ?);";
    private static final String SQL_UPDATE = "UPDATE users SET username = ?, password = ? WHERE user_id = ?";
    private static final String SQL_DELETE = "DELETE FROM users WHERE user_id = ?";

    public UserDAO() {
    }

    public UserDAO(Connection transactionalConnection) {
        this.transactionalConnection = transactionalConnection;
    }
    
    public List<User> select() throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        ResultSet rs = null;
        User user = null;
        List<User> users = new ArrayList<>();
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_SELECT);
            rs = pdst.executeQuery();
            
            while(rs.next()) {
                int userId = rs.getInt("user_id");
                String username = rs.getString("username");
                String password = rs.getString("password");
                
                user = new User(userId, username, password);
                users.add(user);
            }
        } finally {
            DatabaseConnection.closeConnection(rs);
            DatabaseConnection.closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return users;
    }
    
    public int insert(User user) throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        int rows = 0;
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_INSERT);
            
            pdst.setString(1, user.getUsername());
            pdst.setString(2, user.getPassword());
            
            rows = pdst.executeUpdate(); 
        } finally {
            closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return rows;
    }
    
    public int update(User user) throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        int rows = 0;
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_UPDATE);
            
            pdst.setString(1, user.getUsername());
            pdst.setString(2, user.getPassword());
            pdst.setInt(3, user.getUserId());
            
            rows = pdst.executeUpdate(); 
        } finally {
            closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return rows;
    }
    
    public int delete(User user) throws SQLException {
        Connection conn = null;
        PreparedStatement pdst = null;
        int rows = 0;
        
        try {
            conn = this.transactionalConnection != null ? this.transactionalConnection : getConnection();
            pdst = conn.prepareStatement(SQL_DELETE);
            
            pdst.setInt(1, user.getUserId());
            
            rows = pdst.executeUpdate(); 
        } finally {
            closeConnection(pdst);
            if (this.transactionalConnection == null) {
                DatabaseConnection.closeConnection(conn);
            }
        }
        
        return rows;
    }
}

