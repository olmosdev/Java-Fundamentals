package test;
// API Collections supports generic types. Generic Collections
import java.util.*;

public class CollectionsTest {

    public static void main(String[] args) {
        // Indicate the type that the interface will use = Use diamond notation "<>"
        //List<String> myList = new ArrayList<String>(); // Reunant typ argumnts in new exprssion (use diamond operator instead)
        List<String> myList = new ArrayList<>(); // Only receives strings
        myList.add("Monday"); 
        myList.add("Tuesday");
        myList.add("Wednesday");
        myList.add("Thursday");
        myList.add("Friday");
        myList.add("Saturday");
        myList.add("Sunday");
        myList.add("Sunday");
        // No need to cast
        String element = myList.get(0); // It needs a index
        System.out.println("element = " + element);
        printArrayListOrHashSet(myList);
        
        Set<String> mySet = new HashSet<>();
        mySet.add("Hamburger");
        mySet.add("Pizza");
        mySet.add("Hot Dog");
        mySet.add("Hot Cake");
        mySet.add("Taco");
        mySet.add("Taco");
        printArrayListOrHashSet(mySet);
        
        Map<String, Object> myMap = new HashMap<>();
        myMap.put("name", "Kenia Solis");
        myMap.put("age", 25);
        myMap.put("married", false);
        
        String name = (String) myMap.get("name"); 
        System.out.println("name = " + name);
        int age = (int) myMap.get("age");
        System.out.println("age = " + age);
        boolean married = (boolean) myMap.get("married");
        System.out.println("married = " + married);
        printArrayListOrHashSet(myMap.keySet()); 
        printGenericArrayListOrHashSet(myMap.values());
        
        Map<String, String> myMap2 = new HashMap<>();
        myMap2.put("name1", "Karolina");
        myMap2.put("name2", "Kenia");
        myMap2.put("name3", "Sandra");
        myMap2.put("name4", "Sonia");
        System.out.println("myMap2 = " + myMap2);
        // If we try to add a new value with the duplicate key, this will automatically update the value that is related to that key
        myMap2.put("name3", "Sofia");
        System.out.println("myMap2 = " + myMap2);
        // No need to cast
        String gotElement = myMap2.get("name2");
        System.out.println("gotElement = " + gotElement);
        printArrayListOrHashSet(myMap2.keySet()); 
        printArrayListOrHashSet(myMap2.values());
    }
    
    public static void printArrayListOrHashSet(Collection<String> collection) {
        System.out.println("collection = " + collection);
        System.out.println("Received type: " + collection.getClass().getSimpleName());
        
        //collection.forEach(element -> {
        //    System.out.println("element = " + element);
        //});
        for (String element: collection) {
            System.out.println("element = " + element);
        }
        System.out.println("");
    }
    
    // Collection collection == Collection<Object> collection
    public static void printGenericArrayListOrHashSet(Collection collection) {
        System.out.println("collection = " + collection);
        System.out.println("Received type: " + collection.getClass().getSimpleName());
        
        collection.forEach(element -> {
            System.out.println("element = " + element);
        });
        System.out.println("");
    }
}
