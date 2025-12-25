public class AssignmentOperatorExercises {
    public static void main(String args[]){
        int a = 3, b = 2;
        int c = a + 5 - b;
        System.out.println("c = " + c);
        
        // Using Compound assignment operators
        a += 7;
        System.out.println("a = " + a);
        
        a *= 3;
        System.out.println("a = " + a);
        
        a /= 2;
        System.out.println("a = " + a);
        
        a -= 6;
        System.out.println("a = " + a);
        
        a %= 2;
        System.out.println("a = " + a);
    }
}
