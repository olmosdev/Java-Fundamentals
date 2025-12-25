
import java.util.Scanner;

public class GradingSystem {

    public static void main(String args[]) {
        // This exercise is related to the section 6 (Java fundamentals - Control statements)
        double grade;
        Scanner scanner = new Scanner(System.in);
        String finalGrade;

        System.out.println("Enter your subject grade (between 0 and 10): ");
        grade = Double.parseDouble( scanner.nextLine() );
        
        if ( (grade <= 10) && (grade >= 9) ) {
            finalGrade = "A";
        } else if ( (grade < 9) && (grade >= 8) ) {
            finalGrade = "B";
        } else if ( (grade < 8) && (grade >= 7) ) {
            finalGrade = "C";
        } else if ( (grade < 7) && (grade >= 6) ) {
            finalGrade = "D";
        } else if ( (grade < 6) && (grade >= 0) ) {
            finalGrade = "F";
        } else {
            finalGrade = "Unknown grade";
        }
        
        System.out.printf("Your %.2f is equal to %s \n", grade, finalGrade);
    }
}
