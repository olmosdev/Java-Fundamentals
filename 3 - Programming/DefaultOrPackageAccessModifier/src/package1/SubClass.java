package package1;

import package1.Class1; // It's no necessary to do this import being in the same package

public class SubClass extends Class1 {

    public SubClass() {
        // Executing the constructor of the parent class
        super(); // ctrl + click on here
        this.defaultOrPackageAttribute = "defaultOrPackageAttribute was modified by a SubClass of Class1";
        System.out.println("defaultOrPackageAttribute = " + this.defaultOrPackageAttribute);
        this.defaultOrPackageMethod();
    }
}