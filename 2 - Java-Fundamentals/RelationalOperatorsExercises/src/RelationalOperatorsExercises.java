
public class RelationalOperatorsExercises {

    public static void main(String args[]) {
        int a = 3;
        int b = 2;
        boolean result;

        result = a > b; // Greater than
        System.out.println("result = " + result);
        result = a < b; // Less than
        System.out.println("result = " + result);
        result = 3 >= a; // Greater than or equal to
        System.out.println("result = " + result);
        result = 2 <= b; // Less than or equal to
        System.out.println("result = " + result);

        // Even or odd
        if (a % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        // Adult or not
        int age = 21;
        int comingOfAge = 18;
        if (age >= comingOfAge) {
            System.out.println("Adult");
        } else {
            System.out.println("Teenager");
        }
    }
}
