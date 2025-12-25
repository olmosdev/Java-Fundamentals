
import java.util.Scanner;


public class IfElseStatementExercise {

    public static void main(String args[]) {
        // Calculating the season of the year
        byte month;
        String season;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter any month (month number): ");
        //month = Byte.parseByte(scanner.nextLine());
        month = scanner.nextByte();
        
        // Winter season
        if (month == 1 || month == 2 || month == 12) {
            season = "Winter season";
            
        } else if (month == 3 || month == 4 || month == 5) {
            season = "Spring season";
            
        } else if (month == 6 || month == 7 || month == 8) {
            season = "Summer season";
            
        } else if (month == 9 || month == 10 || month == 11) {
            season = "Autumn season";
            
        } else {
            season = "Unknown season";
        }
        
        System.out.println("season = " + season);
    }
}
