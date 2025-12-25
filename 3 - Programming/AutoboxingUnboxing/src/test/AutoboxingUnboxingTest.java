package test;

public class AutoboxingUnboxingTest {
    
    public static void main(String[] args) {
        /*
            This topic is related to Primitive Types in Java.
            Each of the primitive types has an associated Java class known as a "Wrapper Class".
            int -> Integer
            long -> Long
            float -> Float
            double -> Double
            boolean -> Boolean
            byte -> Byte
            char -> Character
            short -> Short
            Wrapper classes are of type "object". Therefore, each class has its respective methods.
        */
        
        // Autoboxing (We are wrapping a primitive type into an Object type)
        Integer number = 10;
        System.out.println("number = " + number);
        System.out.println("number: double = " + number.doubleValue());
        
        // Unboxing (Extracting the primitive value stored in a variable of type Object)
        int myNumber = number; // Recovering only the value and not the methods
        System.out.println("myNumber = " + myNumber);
    }
}
