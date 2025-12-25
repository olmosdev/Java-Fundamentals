package package1;

public class Class1 {

    // "protected" is used to access things that are inherited from a parent class and for the same class
    protected String protectedAttribute = "I'm a protected attribute";

    protected Class1() {
        System.out.println("I'm a protected constructor from Class1. I was called possibly called by a SubClass");
    }
    
    public Class1(String something) {
        System.out.println("It was necessary to create this public constructor to be able to make objects of the parent Class");
    }

    protected void protectedMethod() {
        System.out.println("I'm a protected method from Class1 being executed from a SubClass");
    }
}
