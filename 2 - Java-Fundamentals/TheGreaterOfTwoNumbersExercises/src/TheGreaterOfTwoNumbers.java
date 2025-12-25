
import java.util.Scanner;

public class TheGreaterOfTwoNumbers {

    public static void main(String args[]) {
        int firstNumber, secondNumber, result;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the first number: ");
        firstNumber = scanner.nextInt();
        System.out.println("Enter the second number: ");
        secondNumber = scanner.nextInt();
        
        // Java if-else-if ladder Statement
        if (firstNumber > secondNumber) {
            System.out.printf("The greatest number is: %d (first number) \n", firstNumber);
        } else if (secondNumber > firstNumber) {
            System.out.printf("The greatest number is: %d (second number) \n", secondNumber);
        } else {
            System.out.println("The two numbers are the same");
        }
    }
}
