package arithmetic;

import exceptions.ExceptionOperation2;

public class Arithmetic2 {
    
    // This method is not reporting any exceptions in the method signature
    public static int integerDivision(int numerator, int denominator) { 
        if (denominator == 0) {
            throw new ExceptionOperation2("Can't divide by 0");
        }
        return numerator / denominator;
    }
}
