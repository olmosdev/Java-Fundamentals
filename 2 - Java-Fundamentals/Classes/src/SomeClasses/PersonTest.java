package SomeClasses;

public class PersonTest {

    public static void main(String[] args) {
        // Creating an object
        Person personOne = new Person(); // The constructor returns a memory reference when the object was created in memory
        System.out.println("personOne = " + personOne);
        personOne.firstName = "Yolanda";
        personOne.lastName = "Castillo";
        personOne.ShowInfo();
        
        Person personTwo = new Person();
        System.out.println("personTwo = " + personTwo);
        personTwo.ShowInfo(); // null = absence of value
        personTwo.firstName = "Karla";
        personTwo.lastName = "Mendez";
        personTwo.ShowInfo();
        
    }
}
