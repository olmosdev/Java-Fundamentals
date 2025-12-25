package package1;

import package1.Class1; // It's no necessary to do this import being in the same package

public class SubClass extends Class1 {

    public SubClass() {
        // Anything that is private to the parent class cannot be called in a subclass.
        // super(); calling the private constructor
        // this.privateAttribute = "privateAttribute was modified by a SubClass of Class1";
        // System.out.println("privateAttribute = " + this.privateAttribute);
        // this.privateMethod();
        super("Invoking the public constructor"); // Calling the public constructor of the parent class. It is the only thing we can have access to from the parent class
    }
}