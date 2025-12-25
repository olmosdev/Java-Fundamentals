package arithmetic;

import exceptions.ExceptionOperation;

public class Arithmetic {
    
    /*
       We have to indicate to the method that it can throw an exception, therefore, in the method signature we 
       must indicate the type of exception that it can throw.
    */
    public static int integerDivision(int numerator, int denominator) 
            throws ExceptionOperation { // The error is propagated to the calling method
        // Reporting our own exceptions
        if (denominator == 0) {
            throw new ExceptionOperation("Can't divide by 0");
        }
        return numerator / denominator;
    }
}
