public class Variables {
    public static void main(String args[]){
        // Primitive data
        
        int myInteger = 10;
        System.out.println(myInteger);
        myInteger = 13;
        System.out.println(myInteger);
        
        // "String" is not a primitive data, but it's a Java class
        String myString = "I love pizza with pineapple";
        System.out.println(myString); // sout + tab
        myString = "UwU";
        System.out.println(myString); // Press ctrl + click on any variable to see its definition
        
        // Data inference
        var myAge = 21;
        System.out.println("myAge = " + myAge); // soutv + tab
        var myName = "Diego Olmos";
        System.out.println("myName = " + myName);
        
        // Ways to define any variable
        var myVariable = 12;
        System.out.println("myVariable = " + myVariable);
        var _myVariable = 12;
        System.out.println("_myVariable = " + _myVariable);
        var $myVariable = 12;
        System.out.println("$myVariable = " + $myVariable);
        
    }
}
