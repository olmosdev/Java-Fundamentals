package Testing;

public class Test {

    // Class's global variable
    static String firstMessage = "Hi there!"; // Using "static" at the beginning to be abled to be called in other static methods
    static boolean secondMessageStatus = false;

    /*
        As we can see, the main method is a static function. Because of that, we are only allowed to call other static methods inside
     */
    public static void main(String[] args) {
        // Local variable of this function
        String secondMessage = "Do you like pizza?";

        PrintAllVariables();

        if (secondMessageStatus) {
            System.out.printf("secondMessage (Main method's variable (local)): %s (Printed from main() instead of PrintAllVariables())\n", secondMessage);
        } else {
            System.out.println("Everything's ok");
        }
    }

    public static void PrintAllVariables() {
        // Local variable of this function
        String thirdMessage = "I love pizza UwU";

        System.out.println("PrintAllVariables() is trying to print all previously declared variables in the class");
        System.out.printf("firstMessage (Class's variable (global)): %s \n", firstMessage);

        try {
            System.out.printf("secondMessage (Main method's variable (local)): %s \n", secondMessage);
        } catch (Exception e) { // e or er
            System.out.println("secondMessage (Main method's variable (local)): Unreachable variable from PrintAllVariables()");
            //System.out.println(e);
            secondMessageStatus = true;
        }

        System.out.printf("thirdMessage (PrintAllVariables method's variable (local)): %s \n", thirdMessage);
    }
}
