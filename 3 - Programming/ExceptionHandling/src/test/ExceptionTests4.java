package test;

import static arithmetic.Arithmetic.integerDivision;
import exceptions.ExceptionOperation2;

public class ExceptionTests4 {

    public static void main(String[] args) {
        var result = 0;

        System.out.println("Trying: 10 / 0");
        try {
            result = integerDivision(10, 0);
        } catch (ExceptionOperation2 e) { // Primero las clases de menor jerarquía (subclasses or child class)
            System.out.println("An error occurred. Type: " + e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        } catch (Exception e) { // Then the highest hierarchy classes (parent class)
            System.out.println("An error occurred. Type: " + e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        } finally {
            /*
            This block will always be executed whether or not an error has occurred. The "finally" block can be used to close 
            any resource as in the case of database connections.
            */
            System.out.println("The division has been evaluated");
        }
        System.out.println("result = " + result);
        
        System.out.println("Trying: 10 / 'Hola'");
        try {
            result = 10 / "Hola";
        } catch (ExceptionOperation2 e) { // Primero las clases de menor jerarquía (subclasses or child class)
            System.out.println("An error occurred. Type: " + e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        } catch (Exception e) { // Then the highest hierarchy classes (parent class)
            System.out.println("An error occurred. Type: " + e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        } finally {
            /*
            This block will always be executed whether or not an error has occurred. The "finally" block can be used to close 
            any resource as in the case of database connections.
            */
            System.out.println("The division has been evaluated");
        }
        System.out.println("result = " + result);
    }
}
