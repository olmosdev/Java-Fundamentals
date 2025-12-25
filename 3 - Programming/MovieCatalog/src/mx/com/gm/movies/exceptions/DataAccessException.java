package mx.com.gm.movies.exceptions;

/*
"Exception" so that the compiler forces us to deal with errors. "RuntimeException" so that the compiler does not 
force us to deal with errors.
 */
public class DataAccessException extends Exception {

    public DataAccessException(String message) {
        super(message); // Spreading the message
    }
}
