package test;

import package1.Class1;

public class AccessModifierTests {
    
    public static void main(String[] args) {
        Class1 firstObject = new Class1();
        System.out.println("firstObject = " + firstObject);
        System.out.println("firstObject.publicAttribute = " + firstObject.publicAttribute);
        firstObject.publicMethod();
    }
}
