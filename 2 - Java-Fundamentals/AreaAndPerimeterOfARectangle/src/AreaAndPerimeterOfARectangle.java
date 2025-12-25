
import java.util.Scanner;

public class AreaAndPerimeterOfARectangle{

    public static void main(String args[]) {
        int height, width;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Area and perimeter of a rectangle");
        System.out.println("Enter de height of the rectangle: ");
        height = scanner.nextInt();
        System.out.println("Enter de width of the rectangle: ");
        width = scanner.nextInt();
        
        int area = height * width;
        int perimeter = (height + width) * 2;
        
        System.out.println("[Result] ");
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }
}
