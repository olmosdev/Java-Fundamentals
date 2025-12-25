package test;

/*
The parent class of all exceptions is called "Throwable".
Classes that inherit from the "Exception" class are known as "CheckException". The compiler forces us to create a Try-Catch block.
Classes derived from the "RuntimeException" class are known as "UncheckException". The compiler does not force us to create 
a Try-Catch block.
*/

public class ExceptionTests {
    
    public static void main(String[] args) {
        var result = 0;
        
        System.out.println("Trying: 10 / 0");
        // Avoiding abrupt closure of our program
        try {
            result = 10 / 0;
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getClass().getName());
            System.out.println("An error occurred: " + e.getClass().getSimpleName());
            // Exception stack
            // This needs to receive where the information is going to be sent (but it is not mandatory). 
            e.printStackTrace(System.out);
        }
        System.out.println("result = " + result);
    }
}
