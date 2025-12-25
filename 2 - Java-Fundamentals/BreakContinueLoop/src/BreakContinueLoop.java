
public class BreakContinueLoop {
    
    public static void main(String args[]) {
        for (var counter = 0; counter <= 10; counter++) {
            if (counter % 2 != 0) {
                continue; // Go to the next iteration and ignore the remaining code
            }
            if (counter == 6) {
                System.out.println("counter = " + counter);
                break; // Break the loop
            }
            System.out.println("counter = " + counter);
        }
    }
}
