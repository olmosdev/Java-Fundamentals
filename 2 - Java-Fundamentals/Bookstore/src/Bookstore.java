import java.text.DecimalFormat;
import java.util.Scanner;

// This exercise is related to the Section 3 (Java fundamentals: Primitive types in Java)
// Info about printf: http://puntocomnoesunlenguaje.blogspot.com/2012/08/java-printf.html
// More info: https://www.delftstack.com/es/howto/java/print-boolean-using-printf-in-java/
//https://es.stackoverflow.com/questions/29408/como-limitar-la-cantidad-de-decimales-de-un-double
//https://programandoointentandolo.com/2017/11/limitar-numero-decimales-double-float-java.html
public class Bookstore {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the name of the book: ");
        String name = scanner.nextLine();
        System.out.println("Enter the id of the book: ");
        int id = scanner.nextInt();
        System.out.println("Enter the price of the book: ");
        double price = scanner.nextDouble(); // price = Double.parseDouble( scanner.nextLine() )
        System.out.println("Free shipping?: ");
        boolean freeShipping = scanner.nextBoolean(); // freeShipping = Boolean.parseBoolean(scanner.nextLine())
        
        System.out.printf("_> #%d - %s \n", id, name);
        System.out.printf("_> Price: $%.2f MXN [Free shipping: %b] \n", price, freeShipping);
        
        // Trying another thing
        DecimalFormat format = new DecimalFormat("#.##");
        String finalPrice = format.format(price);
        System.out.printf("_> Final price: $%s MXN \n", finalPrice);
        
    }
}
