package test;

import domain.Person;

public class PersonTest {
    /*
    The static context cannot access the dynamic context because the static context is related to classes and 
    we have not created objects yet. The dynamic context has to do with objects and the "this" operator 
    (when we already create objects). The dynamic context can access the static context.
    */
    private int testCounter;
    
    /*
    Why do we always need a static method like "public static void main(String[] args)" to run our programs?
    Easy, the compiler will not to create an object to call the main function to execute the program logic.
    It is easier to call the class directly and directly access the function (PersonTest.main()).
    Static methods can only call other static methods.
    Static methods are associated with the class while non-static methods are associated with objects.
    */
    public static void main(String[] args) {
        // "This" can access the static context because the class is loaded into memory. But this process cannot be reversed.
        // "This" cannot be used within static context
        Person firstPerson = new Person("Yolanda Sardina");
        print(firstPerson);
        //this.testCounter++; it does not work. Static cannot call something non-static
        //testCounter++; it does not work. Static cannot call something non-static
        Person secondPerson = new Person("Zara Linn");
        printt(secondPerson);
    }
    
    // The order of "public" and "static" does not matter. Just those two words before the function's return type
    public static void print(Person person) {
        System.out.println("person = " + person);
    }
    
    public static void printt(Person person) {
        System.out.println("person = " + person);
    } 
    
    // This function will not be called anywhere (there is no where in this script)
    public void countTests() {
        print(new Person("Samantha Vvzquez")); // Non-static can call something static
        this.testCounter++;
        System.out.println("Number of tests performed: " + this.testCounter);
    }
}
