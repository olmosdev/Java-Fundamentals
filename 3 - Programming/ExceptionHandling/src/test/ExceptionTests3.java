package test;

/*
The parent class of all exceptions is called "Throwable".
Classes that inherit from the "Exception" class are known as "CheckException". The compiler forces us to create a Try-Catch block.
Classes derived from the "RuntimeException" class are known as "UncheckException". The compiler does not force us to create 
a Try-Catch block.
If we use Runtime Exception, the compiler does not force you to process an exception. However, the error will always be reflected 
in the console.
It is more advisable to use RuntimeException to have more readable code.
*/

import static arithmetic.Arithmetic2.integerDivision;

public class ExceptionTests3 {
    
    public static void main(String[] args) {
        var result = 0;
        
        System.out.println("Trying: 10 / 0");
//        try {
            result = integerDivision(10, 0);
//        } catch (Exception e) {
//            System.out.println("An error occurred: " + e.getClass().getName());
//            System.out.println("An error occurred: " + e.getClass().getSimpleName());
//            e.printStackTrace(System.out);
//            System.out.println(e.getMessage());
//        }
        System.out.println("result = " + result);
    }
}
