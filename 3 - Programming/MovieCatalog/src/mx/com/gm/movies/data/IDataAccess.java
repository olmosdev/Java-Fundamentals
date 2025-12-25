package mx.com.gm.movies.data;

import java.util.List;
import mx.com.gm.movies.domain.Movie;
import mx.com.gm.movies.exceptions.*;

public interface IDataAccess {

    /*
    The implementation of this method may throw an Exception if we get a problem.
    Therefore, when we implement this interface, the method in charge of checking whether a file exists or not may 
    throw an exception. So we indicate it in the method signature.
     */
    boolean exists(String resourcePath) throws DataAccessException; // Existe()

    void create(String resourcePath) throws DataAccessException; // Crear()

    List<Movie> selectAll(String resourcePath) throws DataReadException; // Listar()

    String select(String resourcePath, String search) throws DataReadException; // Buscar()

    void insert(Movie movie, String resourcePath, boolean append) throws DataWriteException; // Escribir()

    void delete(String resourcePath) throws DataAccessException; // Borrar()
}
