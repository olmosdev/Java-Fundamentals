package test;

import static arithmetic.Arithmetic.integerDivision;

public class ExceptionTests2 {
    
    public static void main(String[] args) {
        var result = 0;
        
        System.out.println("Trying: 10 / 0");
        try {
            result = integerDivision(10, 0);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getClass().getName());
            System.out.println("An error occurred: " + e.getClass().getSimpleName());
            e.printStackTrace(System.out);
            System.out.println(e.getMessage());
        }
        System.out.println("result = " + result);
    }
}
