package passbyvalue;

public class PassByValue {
    
    public static void main(String[] args) {
        /*
        Remeber: We are inside a static function, so the methods that we are going to call from this method (main)
        must be static. Only static methods can call other static methods.
        Note: Primitive types only pass a copy of their values to other mehtods.
        */
        var argument = 10; // Local variable of this method
        System.out.println("argument = " + argument);
        
        changeValue(argument); // Trying to modigy the value of the variable "argument"
        
        // It can't be possible since we receive a copy of the variable's value and not the variable itself.
        System.out.println("argument = " + argument);
        
        // Simulating pass by reference
        var x = 10;
        System.out.println("x = " + x);
        x = changeMyValue(x);
        System.out.println("x = " + x);
    }
    
    public static void changeValue(int parameter) {
        /*
        We are going to receive a primitive type argument because "pass by value" applies to primitive types like:
        int, long, double, etc
        */
        System.out.println("parameter = " + parameter);
        parameter += 15;
        System.out.println("parameter = " + parameter);
    }
    
    /*
    How to simulate pass by reference? With a function that returns the changed value to the original variable that 
    is passing a copy of its value to the function
    */
    public static int changeMyValue(int y) {
        System.out.println("y = " + y);
        y += 15;
        System.out.println("y = " + y);
        return y;
    }
}
