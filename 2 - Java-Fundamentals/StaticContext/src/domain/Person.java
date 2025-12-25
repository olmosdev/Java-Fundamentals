package domain;

public class Person {

    private int id;
    private String name;
    private static int peopleCounter; // It is related to the class, not to the created objects

    public Person(String name) {
        this.name = name;
        /*
        Not recommended for accessing static attributes. Remember that the "this" operator refers 
        to the class memory when creating an object.
        this.peopleCounter++;
        It's better to use the class reference, like this.
         */
        Person.peopleCounter++;
        this.id = Person.peopleCounter;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static int getPeopleCounter() {
        return peopleCounter;
    }

    public static void setPeopleCounter(int aPeopleCounter) {
        peopleCounter = aPeopleCounter;
    }
    
    /*
    This expression is known as "An annotation." It means that it adds extra information to the method we are defining. 
    Indicates that we are overriding the "toString()" method. Remember that all objects are inherited from the Object class, 
    so this is a method that belongs to it, but we are overriding it for our class.
                    |
                    v
    */
    @Override
    public String toString() {
        return "Person{" + "id=" + id + ", name=" + name + '}';
    }
    
    
}
