import java.text.MessageFormat;

public class ArithmeticOperatorsExercises {
    public static void main(String args[]){
        int a = 3, b = 2;
        var result = a + b; // This variable will always be an integer due to the first operation
        System.out.println("result (Addition) = " + result);
        
        result = a - b;
        System.out.println("result = (Subtraction) " + result);
        
        result = a * b;
        System.out.println("result (Multiplication) = " + result);
        
        result = a / b; // We'll get an integer as a result due to the above explanation
        System.out.println("result (Division) = " + result);
        
        // To get a float number, the operation requires at least one number of type float to make the inference
        var secondResult = (a * 1.0) / b; 
        System.out.println("secondResult (Division) = " + secondResult);
        
        result = a % 2;
        System.out.println("result (Remainder of division) = " + result);
        
        // Even or odd
        // When there is only one line as an instruction, we don't need "{}"
        if (a % 2 == 0)
            System.out.println(MessageFormat.format("{0} is even", a));
        else
            System.out.println(MessageFormat.format("{0} is odd", a));
        
    }
}
