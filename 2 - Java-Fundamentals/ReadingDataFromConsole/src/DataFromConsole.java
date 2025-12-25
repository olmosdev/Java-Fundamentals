import java.util.Scanner;
import java.text.MessageFormat;

public class DataFromConsole {
    public static void main(String args[]){
        Scanner console = new Scanner(System.in); 
        // To see: https://www.delftstack.com/es/howto/java/java-string-interpolation/
        // Or: https://www.baeldung.com/java-string-interpolation
        
        System.out.println("Type a message: ");
        var message = console.nextLine();
        System.out.println("Who's the recipient?: ");
        var recipient = console.nextLine();
        String notification = MessageFormat.format("[{0}] was sent to {1}", message, recipient);
        System.out.println(notification);
        
    }
}
