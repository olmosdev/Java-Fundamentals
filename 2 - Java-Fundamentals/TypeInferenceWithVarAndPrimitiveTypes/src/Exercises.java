public class Exercises {
    public static void main(String args[]){
        // Try to do this using Debug mode
        var integerNumber = 10;
        System.out.println("integerNumber = " + integerNumber);
        // How to know the type of any variable using the console
        //https://es.stackoverflow.com/questions/295933/conocer-tipo-de-una-variable-en-java
        System.out.println("integerNumber (Knowing the type) = " + ((Object)integerNumber).getClass().getSimpleName());
        
        var doubleNumber = 10.0;
        System.out.println("doubleNumber = " + doubleNumber);
        System.out.println("doubleNumber (Knowing the type) = " + ((Object)doubleNumber).getClass().getSimpleName());
        
        var floatNumber = 10.0F;
        System.out.println("floatNumber = " + floatNumber);
        System.out.println("floatNumber (Knowing the type) = " + ((Object)floatNumber).getClass().getSimpleName());
        
    }
}
