package test;

public class VariableArgumentsTest {
    
    public static void main(String[] args) {
        printNumbers(3, 4, 5, 6);
        printNumbers(1, 2);
        manyParameters("Some super numbers", 2, 40, 100, 54, 55);
    }
    
    // VARARGS have to be at the end of defined arguments (must be the last parameter) in the signature of our method
    // Internally they function as an array
    private static void manyParameters(String stuffName, int... numbers) {
        System.out.println("List of " + stuffName);
        printNumbers(numbers);
    }
    
    // Receiving an undefined number of elements without using arrays
    private static void printNumbers(int... numbers) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("-> " + numbers[i]);
        }
    }
}
