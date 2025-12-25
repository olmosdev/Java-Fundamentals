public class Concatenation {
    public static void main(String args[]){
        // Simple concatenation
        var name = "Marisol";
        var title = "is an Student";
        var union = name + " " + title;
        System.out.println("union = " + union);
        
        // With numbers
        var firstNumber = 5;
        var secondNumber = 7;
        System.out.println(firstNumber + secondNumber);
        
        // Using String context (Java only)
        System.out.println(firstNumber + secondNumber + union); // the numbers are added correctly here
        System.out.println(union + firstNumber + secondNumber); // If there is a string first, the rest will also be string
        System.out.println(union + (firstNumber + secondNumber)); // But, See what happens when we modify the priority
        
    }
}
