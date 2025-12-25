package test;
import operations.Operations;

class OperationTest {
    public static void main(String[] args) {
        var result = Operations.sum(5, 3);
        System.out.println("result = " + result);
        
        var result2 = Operations.sum(2.0, 3);
        System.out.println("result2 = " + result2);
        
        var result3 = Operations.sum(2L, 3);
        System.out.println("result3 = " + result3);
        var result4 = Operations.sum(2D, 3);
        System.out.println("result4 = " + result4);
        var result5 = Operations.sum(2F, 3);
        System.out.println("result5 = " + result5);
    }
}
