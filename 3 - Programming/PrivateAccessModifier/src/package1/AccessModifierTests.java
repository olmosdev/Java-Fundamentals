package package1;

// // It's no necessary to do this import being in the same package
import package1.Class1;
import package1.SubClass;

public class AccessModifierTests {
    
    public static void main(String[] args) {
        Class1 firstObject = new Class1("Invoking the public constructor");
        System.out.println("firstObject = " + firstObject);
        System.out.println("privateAtribute = " + firstObject.getPrivateAttribute());
        firstObject.setPrivateAttribute("Private attribute from Class1 was modified successfully");
        System.out.println("privateAtribute = " + firstObject.getPrivateAttribute());
        firstObject.callPrivateMethod();
    }
}
