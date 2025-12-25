
public class SwitchCase {

    public static void main(String args[]) {
        int input = 5;
        String output;

        switch (input) {
            case 1:
                output = "Number one";
                /*
                    If we don´t write this word, the switch statement will continue making comparisons 
                    with the anothers expressions
                 */
                break; // To finish the comparisons and to finish the switch case
            case 2:
                output = "Number two";
                break;
            case 3:
                output = "Number three";
                break;
            case 4:
                output = "Number four";
                break;
            default:
                output = "Unknown number";
        }
        
        System.out.printf("%d = %s \n", input, output);
    }
}
