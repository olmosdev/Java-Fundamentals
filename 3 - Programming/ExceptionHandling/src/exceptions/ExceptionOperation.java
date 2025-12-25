package exceptions;

// Creating our own exception class (type: CheckException)
public class ExceptionOperation extends Exception {
    
    public ExceptionOperation(String exceptionMessage) {
        super(exceptionMessage);
    }
}
