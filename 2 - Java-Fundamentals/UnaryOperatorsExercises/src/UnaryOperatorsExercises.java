public class UnaryOperatorsExercises {
    public static void main(String args[]){
        // Changing number sign (Positive to negative)
        var a = 3;
        System.out.println("a = " + a);
        a = -a;
        System.out.println("a = " + a);
        a = -a;
        System.out.println("a = " + a);
        
        // Boolean values only
        var b = true;
        System.out.println("b = " + b);
        b = !b;
        System.out.println("b = " + b);
        
        // Increment (pre-increment)
        // First the variable (c) is incremented and then its value is used
        int c = 4;
        int d = ++c;
        System.out.println("c = " + c); // That's why both variables have the same value
        System.out.println("d = " + d);
        
        // Increment (post-increment)
        // First the value of the variable G is assigned and then the variable G is incremented
        int e = 4;
        int f = e++;
        System.out.println("e = " + e);
        System.out.println("f = " + f);
        System.out.println("e = " + e);
        
        // Decrement (Pre-decrement)
        c = 2;
        d = --c;
        System.out.println("c = " + c);
        System.out.println("d = " + d);
        
        // Decrement (Post-decrement)
        e = 2;
        f = e--;
        System.out.println("e = " + e);
        System.out.println("f = " + f);
        
    }
}
