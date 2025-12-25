import java.util.Scanner;

// This exercise is related to the Section 2 (Java fundamentals: Variables in Java)
public class DetailsOfABook {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Type the title of the book: ");
        String title = scanner.nextLine();
        System.out.println("Type the author related to the book: ");
        String author = scanner.nextLine();
        System.out.printf("%s written by %s \n", title, author);
    }
}
