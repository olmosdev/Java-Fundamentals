package operations;

public class Operations {

    /*
    What's Method Overloading? When you define two o more times the same method to be used with the same name but 
    they have different behavior
     */
    public static int sum(int a, int b) {
        System.out.println("sum(int a, int b)");
        // Remainder: Static context has no access to "this" keyword
        return a + b;
    }
    
    /*
    Note: Function return type may vary (It can be: int, void, ...)
    Access modifier can be: (Public <- Protected, Public <- Private, Protected <- Private, Default <- any). No more restrictive
    */
    public static double sum(double a, double b) {
        System.out.println("sum(double a, double b)");
        return a + b;
    }
}
