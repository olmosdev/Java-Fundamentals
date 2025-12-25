package Operations;

public class ArithmeticTest {
    public static void main(String[] args) {
        Arithmetic arithmetic = new Arithmetic();
        arithmetic.firstNumber = 3;
        arithmetic.secondNumber = 2;
        arithmetic.Add();
        
        int result = arithmetic.ReturnSum();
        System.out.printf("%d + %d = %d\n", arithmetic.firstNumber, arithmetic.secondNumber, result);
        
        // Passing parameters
        result = arithmetic.AddWithArguments(5, 8);
        System.out.printf("5 + 8 = %d\n", result);
        
        // Using different constructors
        Arithmetic firstObject = new Arithmetic();
        System.out.println("firstObject.firstNumber = " + firstObject.firstNumber);
        System.out.println("firstObject.secondNumber = " + firstObject.secondNumber);
        
        Arithmetic secondObject = new Arithmetic(5, 8);
        System.out.println("secondObject.firstNumber = " + secondObject.firstNumber);
        System.out.println("secondObject.secondNumber = " + secondObject.secondNumber);
    }
}
