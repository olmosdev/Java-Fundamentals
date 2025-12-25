
public class OperatorPrecedenceExercises {

    public static void main(String args[]) {
        // Operator precedence: is the order in which the operators in an expression are evaluated
        int x = 5;
        int y = 10;
        var result = ++x + y--; // Current values in this operation: ++x = 6 (pre-increment), y-- (post-decrement) 10
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("result = " + result);
        
        var secondResult = 4 + 5 * 6 / 3; // 4+((5*6)/3) -> 4+((30)/3) -> 4+(10) -> 14
        System.out.println("secondResult = " + secondResult);
        
        // Using parentheses to modify the priority of the last expression
        secondResult = (4 + 5) * 6 / 3; // -> ((4+5)*6)/3 -> (9*6)/3 -> 54/3 -> 18
        System.out.println("secondResult = " + secondResult);
        
    }
}
