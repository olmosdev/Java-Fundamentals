
public class DoWhileLoop {

    public static void main(String args[]) {
        // While: First think and then act
        // Do While: First act and then think
        var counter = 0;
        do {
            // This piece of code is executed once regardless of whether the initial expression is false
            System.out.println("counter = " + counter);
            counter++; // Handeling the loop
        } while (counter < 3);
    }
}
