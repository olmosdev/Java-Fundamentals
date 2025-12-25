
public class ForLoop {

    public static void main(String args[]) {
        // While() uses a global or external counter
        // For() uses a local counter
        // With this, we are handeling the scope of variables
        for (var counter = 0; counter < 3; counter++) {
            System.out.println("counter = " + counter);
        }
    }
}
