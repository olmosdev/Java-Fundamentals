package test;

import java.util.*;
/*
Collection (Interface):
    Set (Interface, We are inheriting from the "Collections" interface) -> HashSet (Class)
    List (Interface, We are inheriting from the "Collections" interface) -> ArrayList (Class)
Map (Interface, We are not inheriting from the "Collections" interface) -> HashMap (Class)
*/

public class CollectionsTest {

    public static void main(String[] args) {
        /*
        ArrayList: Similar to a simple array.
        Advantages: 
            Can grow dynamically without defining a size.
            Maintain the order of how elements are added.
        Remember that collections are or implement interfaces
        Any type of object can be added
        */
        // Assigning an ArrayList object or reference to an "Interface" type, in this class to the interface called "List"
        // Variable that uses the interface type = Class that implements the interface
        List myList = new ArrayList(); 
        myList.add("Monday"); 
        myList.add("Tuesday");
        myList.add("Wednesday");
        myList.add("Thursday");
        myList.add("Friday");
        myList.add("Saturday");
        myList.add("Sunday");
        myList.add("Sunday");
        printArrayListOrHashSet(myList);
        
        
        /*
        A Set does not store its elements in order
        Can grow dynamically without defining a size.
        Any type of object can be added.
        A set stores its elements faster because it does not store them in a specific order.
        A set cannot store repeated elements, unlike a list.
        */
        Set mySet = new HashSet();
        mySet.add("Hamburger");
        mySet.add("Pizza");
        mySet.add("Hot Dog");
        mySet.add("Hot Cake");
        mySet.add("Taco");
        mySet.add("Taco");
        printArrayListOrHashSet(mySet);
        
        /*
        A Map stores key and value (Both the key and the value can be of type Object").
        */
        Map myMap = new HashMap();
        myMap.put("name", "Kenia Solis");
        myMap.put("age", 25);
        myMap.put("married", false);
        
        String name = (String) myMap.get("name"); // This returns an Object type (We need to do "Downcasting")
        System.out.println("name = " + name);
        int age = (int) myMap.get("age");
        System.out.println("age = " + age);
        boolean married = (boolean) myMap.get("married");
        System.out.println("married = " + married);
        printArrayListOrHashSet(myMap.keySet()); // Returns a set with each map key
        printArrayListOrHashSet(myMap.values());
    }
    
    /*
    This function will receive the most generic type ((The "collection" interface, since it is the parent interface for the "List" 
    and "Set" types)).
    Applying polymorphism again.
    */
    public static void printArrayListOrHashSet(Collection collection) {
        System.out.println("collection = " + collection);
        System.out.println("Received type: " + collection.getClass().getName());
        System.out.println("Received type: " + collection.getClass().getSimpleName());
        
        for (Object element: collection) { // Object or var can be used instead
            System.out.println("element = " + element);
        }
        System.out.println(".");
        
        // Starting with Java 8, we have Lambda functions or Arrow functions (Better known in Java as Functional Operation)
        collection.forEach(element -> {
            System.out.println("element = " + element);
        });
        System.out.println("");
    }
}
