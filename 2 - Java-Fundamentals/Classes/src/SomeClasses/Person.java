package SomeClasses;

// To access classes from other files we need the keyword "public".
public class Person {

    // Attributes of the class
    String firstName;
    String lastName;

    // Methods
    // Here the "public" keyword refers to the fact that this method can be used outside of this class.
    public void ShowInfo() {
        System.out.println("First name: " + firstName);
        System.out.println("Last name: " + lastName);
    }
}
