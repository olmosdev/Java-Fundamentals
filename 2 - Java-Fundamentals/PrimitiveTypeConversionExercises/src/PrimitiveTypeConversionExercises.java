import java.util.Scanner;

public class PrimitiveTypeConversionExercises {
    public static void main(String args[]){
        // String to Integer
        var stringNumber = "22";
        System.out.println("stringNumber = " + stringNumber + " (type): " + ((Object)stringNumber).getClass().getSimpleName());
        System.out.println("stringNumber + 1 = " + (stringNumber + 1)); // This works due to the string context
        
        var number = Integer.parseInt(stringNumber);
        System.out.println("number = " + number + " (type): " + ((Object)number).getClass().getSimpleName());
        System.out.println("number + 1 = " + (number + 1)); // Using parenthesis to avoid the string context
        
        // String to Double
        var pi = Double.parseDouble("3.1416");
        System.out.println("pi = " + pi + " (type): " + ((Object)pi).getClass().getSimpleName());
        
        // Request a number from the console
        var console = new Scanner(System.in);
        System.out.println("Please, enter your age: ");
        var age = Integer.parseInt(console.nextLine());
        System.out.println("You're " + age + " years old");
        
        // Int to String
        var anotherAge = String.valueOf("10");
        System.out.println("anotherAge = " + anotherAge + " (type): " + ((Object)anotherAge).getClass().getSimpleName());
        
        // Retrieving a single character from a string
        var fullWord = "Yolanda";
        System.out.println("fullWord (whole word) = " + fullWord + " (type): " + ((Object)fullWord).getClass().getSimpleName());
        var incompleteWord = fullWord.charAt(0); // 0 == index
        System.out.println("incompleteWord (only one character) = " + incompleteWord + " (type): " + ((Object)incompleteWord).getClass().getSimpleName());
        
        /*
            When a variable is inferred with a certain type, that type belongs to it forever, it cannot be changed dynamically 
            like in other programming languages.
        */
        System.out.println("Enter a character (don't try to troll XD): ");
        incompleteWord = console.nextLine().charAt(0);
        System.out.println("You typed:  = " + incompleteWord );
    }
}
