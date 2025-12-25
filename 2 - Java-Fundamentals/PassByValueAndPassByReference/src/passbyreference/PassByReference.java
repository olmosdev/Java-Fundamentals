package passbyreference;

import classes.Person;

public class PassByReference {

    public static void main(String[] args) {
        /*
        Remember: When we are working with objects, what variables store are references to objects.
        Note: Primitive types only store values a value. All Java classes inherit from a class called "Object"
        All classes are known as classes of type "object". It is the parent class of all classes in Java.
        the above is the difference between primitive types (pass by value) and "object" types (pass by reference).
         */
        Person anyPerson = new Person(); // Ctrl + right click on "Person" in this line (I said "Person", not "Person()")
        anyPerson.firstName = "Diego";
        anyPerson.lastName = "Olmos";
        System.out.println("Showing original data from \"main()\" function");
        System.out.println("Memory reference of object \"anyPerson\": " + anyPerson);
        anyPerson.showInfo();

        changeValue(anyPerson);

        /*
        With this, we can see that the two targets point to the same memory address.
        Allowing that wherever the original object is passed (in any function), the address of the class will be received, 
        always allowing access to the same attributes and methods and to what is the same class that is received.
         */
        System.out.println("Data modified successfully");
        System.out.println("Memory reference of object \"anyPerson\" after modification: " + anyPerson);
        anyPerson.showInfo();

        System.out.println("New person was created with empty data");
        Person secondPerson = new Person();
        secondPerson.showInfo();
        System.out.println("Original memory reference of \"secondPerson\": " + secondPerson);
        System.out.println("\"anyPerson\" was modified and returned to \"secondPerson\"");
        secondPerson = returnModifiedObject(anyPerson, "Celeste", "Mendoza");
        secondPerson.showInfo();
        System.out.println("Memory reference of \"anyPerson\" after using \"returnModifiedObject()\": " + secondPerson);

        /*
        NOte: Topics covered in this script: PassByReference, PassByValue. use of null and return.
        Raising an error at run time and not at compile time. The compiler does not give any error 
        until we execute our program.
        https://www.youtube.com/watch?v=mCmu7Ps55Dc&ab_channel=latincoder
        https://www.youtube.com/watch?v=VHy6xFXJ1Rw&ab_channel=TodoCode
         */
        Person emptyPerson = null;
        try {
            emptyPerson.firstName = "Yolanda";
        } catch (Exception e) {
            /*
            java.lang is implicitly imported into all programs, so you don't need to explicitly call that class 
            to execute its properties
            */
            e.printStackTrace(); // To see error (the name like: java.lang.NullPointerException)
            emptyPerson = theReasonForTheFailure(emptyPerson);
        } finally {
            emptyPerson = new Person();
            emptyPerson = theReasonForTheFailure(emptyPerson);
        }

    }

    public static void changeValue(Person person) {
        System.out.println("Entering the \"changeValue()\" function to modify data");
        System.out.println("Memory reference of object \"person\": " + person);
        person.firstName = "Marisol";
        person.lastName = "Martinez";
        person.showInfo();
        /*
        "void" does not return anything, but by default the compiler adds "return ;" to the last line. 
        to return the command to the line of code that calls it
         */
    }

    // If we need to return an object instead of a primitive type
    public static Person returnModifiedObject(Person person, String newFirstName, String newLastName) {
        System.out.println("Entering the \"returnModifiedObject()\" function to modify data");
        System.out.println("Memory reference of the received object \"person\": " + person);
        person.firstName = newFirstName;
        person.lastName = newLastName;
        return person; // Directly returning the memory reference of the object
    }

    public static Person theReasonForTheFailure(Person person) {
        if (person == null) {
            System.out.println("The object is null");
            return null;
        }
        System.out.println("The object is not null");
        return person;
    }
}
