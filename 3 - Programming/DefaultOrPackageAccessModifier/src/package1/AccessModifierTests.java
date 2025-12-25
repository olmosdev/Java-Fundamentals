package package1;

// // It's no necessary to do this import being in the same package
import package1.Class1;
import package1.SubClass;

public class AccessModifierTests {
    
    public static void main(String[] args) {
        Class1 firstObject = new Class1();
        System.out.println("firstObject = " + firstObject);
        System.out.println("firstObject.defaultOrPackageAttribute = " + firstObject.defaultOrPackageAttribute);
        firstObject.defaultOrPackageMethod();
        
        System.out.println("The same but from a SubClass");
        
        SubClass secondObject = new SubClass();
        System.out.println("secondObject = " + secondObject);
    }
}
