public class RelationalAndEqualityOperatorsExercises {
    public static void main(String args[]){
        int a = 3;
        int b = 2;
        boolean result;
        
        result = (a == b);
        System.out.println("result = " + result);
        
        result = a != b;
        System.out.println("result = " + result);
        
        // When we work with strings, the operator "==" doesn't work as we suppose
        String firstMessage = "Hi there!";
        String secondMessage = "Goodbye";
        // Comparing the memory reference of objects
        result = firstMessage == secondMessage;
        System.out.println("result = " + result); 
        result = firstMessage == firstMessage;
        System.out.println("result = " + result);
        result = firstMessage.equals(secondMessage); // Comparing the contents of a string
        System.out.println("result = " + result);
        // If we change the content of secondMessage to the same thing that contains the firstMessage we'll get True
        // This is due to the way java handles strings and objects handling when we work directly with the string type
        secondMessage = "Hi there!";    
        result = firstMessage == secondMessage;
        System.out.println("result... = " + result);
    }
}
