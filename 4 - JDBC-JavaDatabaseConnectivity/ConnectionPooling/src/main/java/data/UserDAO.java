package data;

import domain.UserDTO;
import java.sql.SQLException;
import java.util.List;

public interface UserDAO {

    public List<UserDTO> select() throws SQLException;

    public int insert(UserDTO user) throws SQLException;

    public int update(UserDTO user) throws SQLException;

    public int delete(UserDTO user) throws SQLException;
}
