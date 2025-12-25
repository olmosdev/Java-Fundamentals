public class SpecialChacarcters {
    public static void main(String args[]){
        var something = "=)";
        
        System.out.println("New line: \n" + something);
        System.out.println("Tabulation: \t" + something);
        System.out.println("Recoil: \b\b" + something);
        System.out.println("Single quote: \'" + something + "\'"); // This works with or without the \
        System.out.println("Double quote: \"" + something +"\"");
    }
}
