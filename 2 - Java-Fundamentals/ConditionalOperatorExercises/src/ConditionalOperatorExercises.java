
import java.util.HashMap;

public class ConditionalOperatorExercises {

    public static void main(String args[]) {
        // Creating somethin similar to python dictionaries in java (associative arrays)
        HashMap person = new HashMap();
        person.put("name", "Marisol");
        person.put("age", "14");
        
        // It's necessary to use toString() because get() returns an Object type
        if (person.get("name").toString().equals("Marisol") && person.get("age").toString().equals("14")) {
            System.out.println("I know you =)");
        } else {
            if (person.get("name").toString().equals("Marisol") || person.get("age").toString().equals("14")) {
                System.out.println("I think I know you =)");
            } else {
                System.out.println("Who the fuck are you?");
            }
        }
    }

}
