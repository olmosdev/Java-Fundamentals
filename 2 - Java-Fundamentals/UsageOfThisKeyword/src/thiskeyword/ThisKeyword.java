package thiskeyword;

public class ThisKeyword {

    public static void main(String[] args) {
        /*
        If we want to be sure that we are creating an object of type string in a unique 
        memory location (This is valid but not common). The first argument we are sending is an example. The most common is the 
        second argument as an example.
        Person(<adding an object at a single memory location>, <Using is memory space known as "Java String Pool">)
        Java String Pool is used to manage a pool of strings so that they can be reused. Everything to occupy the least amount 
        of information in memory
        Java String Pool: https://www.arquitecturajava.com/java-string-pool-un-concepto-importante/ or 
        https://www.digitalocean.com/community/tutorials/what-is-java-string-pool
        Printf: https://www.baeldung.com/java-printstream-printf
         */
        Person myFakeGirlFriend = new Person(new String("Angela"), "Unknown (At the moment)");
        System.out.println("myFakeGirlFriend = " + myFakeGirlFriend);
        System.out.printf("Hey! This is %s %s\n", myFakeGirlFriend.firstName, myFakeGirlFriend.lastName);
    }
}

/*
In Java, we can only have a class with the "public" access modifier. All other classes can no longer contain such an access modifie 
since it can only be used in the same script or in the same package.
 */
class Person {

    /*
    Since we are not using "public", "protected" or "private" in the declaration of this class, the class attributes implicitly have 
    the "default" or "package" access modifier.
     */
    String firstName;
    String lastName;

    // We've created a constructor with parameters
    Person(String firstName, String lastName) {
        // super(); Even if we don't see it. here is a call to the constructor of the parent class known as "Object"
        this.firstName = firstName;
        this.lastName = lastName;
        System.out.println("Message from the constructor: New person has been created with the following memory reference: " + this);
        new Printer().print(this);
    }
}

class Printer {
    
    public Printer() {
        super(); // Using Object class' constructor to reserve memory
    }

    public void print(Person person) {
        System.out.println("Printer in charge of printing the current person: " + this);
        System.out.println("Printing next person: " + person);
    }
}
