// Scripts responsible for testing must be hosted in other packages
package test;

// All clases are imported, but only those that will be used will be loaded into memory
import domain.Pizza; // Or use import domain.*;

public class TestPizza {
    public static void main(String[] args) {
        Pizza myFood = new Pizza("Without brand - Pepperoni Pizza", 99.00, false);
        // http://puntocomnoesunlenguaje.blogspot.com/2012/08/java-printf.html
        System.out.printf("Name: %s\nPrice: $%f\nIs it sold? %b\n", myFood.getName(), myFood.getPrice(), myFood.isSold());
        System.out.println(myFood.toString()); // println() or print() automatically calls the toString() method. So we can do this
        
        myFood.setName("Dominos - Pepperoni Pizza");
        myFood.setPrice(220.50);
        myFood.setSold(true);
        System.out.printf("Name: %s\nPrice: $%f\nIs it sold? %b\n", myFood.getName(), myFood.getPrice(), myFood.isSold());
        System.out.println(myFood); // Or this
    }
}
