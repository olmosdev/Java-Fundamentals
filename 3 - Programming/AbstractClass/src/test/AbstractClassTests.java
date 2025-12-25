// Run this program despite the errors contained
package test;

import domain.GeometricFigure;
import domain.*;

public class AbstractClassTests {
    
    public static void main(String[] args) {
        /*
        Important note: You cannot create objects of the abstract class.
        With the word "abstract" we cannot create objects of the parent class. We are forced to only create objects of the child classes. 
        Even if the abstract class does not have any abstract methods
        */
        
        System.out.println("Trying GeometricFigure figure = new GeometricFigure(); ");
        try {
            GeometricFigure figure = new GeometricFigure(); 
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getClass().getName());
            System.out.println("You cannot create objects of the abstract class");
        }
        
        // Important note: You cannot create objects of the abstract class
        // Polymorphism works to make code more generic
        // Applying the concept of Upcasting (Assigning a child type to a parent type)
        GeometricFigure figure = new Rectangle("Rectangle");
        figure.draw(); // Polymorphism (The common methods are analyzed and the class with the lowest hierarchy (daughter class) is taken as priority.)
    }
}
