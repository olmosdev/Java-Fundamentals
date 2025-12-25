public class PrimitiveTypes {
    public static void main(String args[]){
        // Primivite types (Integer only)
        /* byte, short, int, long: 8 bits, 16 bits, 32 bits, 64 bits */
        byte byteNumber = (byte)129; // Forcing type conversion (Possible lossy conversion from int to byte)
        System.out.println("byteNumber = " + byteNumber);
        System.out.println("Byte - Minimum value: " + Byte.MIN_VALUE);
        System.out.println("Byte - Maximum value: " + Byte.MAX_VALUE);
        
        short shortNumber = (short)32790;
        System.out.println("shortNumber = " + shortNumber);
        System.out.println("Short - Minimum value: " + Short.MIN_VALUE);
        System.out.println("Short - Maximum value: " + Short.MAX_VALUE);
        
        int integerNumber = (int)2147483648L; // Special case (Handeling long literals, add L/l to the end)
        System.out.println("integerNumber = " + integerNumber);
        System.out.println("Integer - Minimum value: " + Integer.MIN_VALUE);
        System.out.println("Integer - Maximum value: " + Integer.MAX_VALUE);
        
        long longNumber = 223372036854775807L; // Double (D) or Float (F)
        System.out.println("longNumber = " + longNumber);
        System.out.println("Long - Minimum value: " + Long.MIN_VALUE);
        System.out.println("Long - Maximum value: " + Long.MAX_VALUE);
        //long secondLongNumber = 9223372036854775809; // If we try this, we'll get an error
        long secondLongNumber = (long)9223372036854775809D; // We can use D or F
        System.out.println("secondLongNumber = " + secondLongNumber);
        
        // Primitive types (Float only)
        // Float (32 bits) and Double (64 bits)
        // In Java, Float type literals are of type double by default
        // For that reason we need to add an "F" or "f" at the end
        float floatNumber = 10.0F; // It can be a literal of type integer (10) or a literal of type float (10.0)
        System.out.println("floatNumber = " + floatNumber);
        float secondFloatNumber = (float)10.0; // Or we can do this
        System.out.println("secondFloatNumber = " + secondFloatNumber); // This use an exponential notation
        System.out.println("Float - Minimum value: " + Float.MIN_VALUE);
        System.out.println("Float - Maximum value: " + Float.MAX_VALUE);
        // Using the maximun value
        float thirdFloatNumber = 3.4028235E38F; // This works
        thirdFloatNumber = (float)3.4028235E38; // Also, this works
        thirdFloatNumber = (float)3.4028236E38D;
        System.out.println("thirdFloatNumber = " + thirdFloatNumber);
        float fourthFloatNumber = (float)3.4028235E38;
        System.out.println("fourthFloatNumber = " + fourthFloatNumber);
        
        double doubleNumber = 10;
        System.out.println("doubleNumber = " + doubleNumber);
        System.out.println("Double - Minimum value: " + Double.MIN_VALUE);
        System.out.println("Double - Maximum value: " + Double.MAX_VALUE);
        double secondDoubleNumber = 1.7976931348623157E308;
        // In this case, it is not necessary to add "D" at the end (It's optional)
        System.out.println("secondDoubleNumber = " + secondDoubleNumber);
        
        // Char (You need to use a simple quote)
        char myChar = 'a';
        System.out.println("myChar = " + myChar);
        // Using unicode: https://en.wikipedia.org/wiki/List_of_Unicode_characters
        var mySecondChar = '\u0021';
        System.out.println("mySecondChar = " + mySecondChar);
        char myThirdChar = 33;
        System.out.println("myThirdChar = " + myThirdChar);
        char myFourthChar = '!';
        System.out.println("myFourthChar = " + myFourthChar);
        /*
            If we want to do the latter using inference with VAR that will work,
            exepct for the use of the literal decimal (33).
            To solve this, we need to do the next thing:
        */
        var myFifthChar = (char)33;
        System.out.println("myFifthChar = " + myFifthChar);
        
        // Char to Int (16 bits to 32 bits)
        int charToInt = '!';
        System.out.println("charToInt = " + charToInt);
        
        int letter = 'a';
        System.out.println("letter = " + letter);
        
        // Boolean type (true or false)
        boolean myBoolean = true;
        System.out.println("myBoolean = " + myBoolean);
        // A little example
        if(myBoolean){
            System.out.println("=)");
        }else{
            System.out.println("=(");
        }
        // Another example
        var age = 14;
        //var isAnAdult = age >= 18;
        if (age >= 18) {
            System.out.println("You're an adult");
        } else {
            System.out.println("You aren't an adult");
        }
    }
}
