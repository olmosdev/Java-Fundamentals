// The package that contains the classes that solve the problem being analyzed is known as "Domain",
package domain;

public class Pizza {
    /*
    When we create an attribute as follows, the access modifier is "default" or "package". This attribute can be accessed from
    other classes that are in the same package. Otherwise, not. An outside package is not allowed.
    String name;
    */

    // Other classes, even classes that belong to the same package cannot have access to modify any Pizza's attributes
    private String name;
    private double price;
    private boolean sold;

    public Pizza(String name, double price, boolean sold) {
        this.name = name;
        this.price = price;
        this.sold = sold;
    }
    
    // This IDE allow us to use LEFT CLICK + Insert Code + Getter and Setter. Try it, but in this case the code is manual
    // Getters and Setters have to be public
    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getPrice() {
        return this.price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    /*
    Note: When you are going to create the Setter and Getter for boolean attributes, the methods that will belong to them
    have to start with "is" instead of "get" becuase that means it is a question due to those attributes have two states: true or false
    */
    public boolean isSold() {
        return this.sold;
    }
    
    public void setSold(boolean sold) {
        this.sold = sold;
    }
    
    // toString() allows us to print the state of the object. Converts each of the class attributes to a string.
    public String toString() {
        // http://mundogeek.net/archivos/2009/05/17/formateo-de-cadenas-en-java/
        return String.format("Pizza object: [ Name: %s Price: $%f Is it sold? %b ]\n", this.name, this.price, this.sold);
    }
}
