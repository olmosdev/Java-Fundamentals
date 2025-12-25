
public class IfElseStatementExercise {

    public static void main(String args[]) {
        // From 1 to 4
        var number = 5;
        String text;
        
        if (number == 1) {
            text = "Number one";
        } 
        else if (number == 2) {
            text = "Number two";
        }
        else if (number == 3) {
            text = "Number three";
        } 
        else if (number == 4) {
            text = "Number four";
        }
        else {
            text = "Unknown number";
        }
        
        System.out.println(text);
    }
}
