package Operations;

public class Arithmetic {

    // Attributes
    int firstNumber; // As these are class attributes, java assigns them default values
    int secondNumber;

    // Constructor: If we don't code a constructor manually, Java will do that through the compiler automatically
    // This is an empty constructor. A constructor does not return something
    public Arithmetic() {
        System.out.println("Executing the constructor");
    }
    
    // Constructor overload
    public Arithmetic(int firstNumber, int secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        System.out.println("Executing constructor with arguments");
    }

    // Methods
    public void Add() {
        int result = firstNumber + secondNumber;
        System.out.printf("%d + %d = %d\n", firstNumber, secondNumber, result);
    }

    public int ReturnSum() {
        //int result = firstNumber + secondNumber;
        //return result;
        return firstNumber + secondNumber;
    }

    // Defining arguments
    // Arguments are part of the method signature
    public int AddWithArguments(int firstNumber, int secondNumber) {
        // Using "this" keyword
        // The usage of the "this" keyword is optional, but it makes our code more readable
        // You can use "this" anywhere in the code within the same class
        // This refers to the same class (same memory address where the class is located)
        // When the method's arguments have the same name as the class's attributes we use "this" to set the difference
        // Note: Static methods cannot make use of the keyword "this"
        this.firstNumber = firstNumber;  // class's attribute = method's arguments
        this.secondNumber = secondNumber;
        //return firstNumber + secondNumber;
        return this.ReturnSum();
    }
}
