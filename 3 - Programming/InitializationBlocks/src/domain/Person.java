package domain;

public class Person {

    private final int personId;
    private static int peopleCounter;

    /*
    There are two types:
    1. Static initialization blocks (have execution priority over other non-static initialization blocks)
    2. Non-static initialization blocks (Also known as Dynamic Context)
    Both are executed before the constructor.
    Note: Initialization blocks are not very common to find in java classes.
     */
    
    static {
        // This is a Static initialization block
        // This block is executed then the class is loaded into memory (It's only executed once)
        // In a static block and in static methods you cannot use the "this" keyword. The static context is used.
        System.out.println("Executing a Static Initialization Block");
        ++Person.peopleCounter;
    }
    
    {
        // This is a Non-Static initialization block
        // This is executed every time an object of our class is created
        System.out.println("Executing a Non-Static Initialization Block");
        this.personId = Person.peopleCounter++;
    }
    
    public Person() {
        System.out.println("Executing Person constructor");
    }

    public int getPersonId() {
        return personId;
    }

    @Override
    public String toString() {
        return "Person{" + "personId=" + personId + '}';
    }
    
}
