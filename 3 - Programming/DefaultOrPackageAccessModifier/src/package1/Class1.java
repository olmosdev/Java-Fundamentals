package package1;

// "Default" or "Package" means "No modifier"
// A class without a modifier cannot be used in other code packages within the same project
class Class1 {

    String defaultOrPackageAttribute = "I'm a default or package attribute";

    Class1() {
        System.out.println("I'm a default or package constructor from Class1");
    }

    void defaultOrPackageMethod() {
        System.out.println("I'm a default or package method from Class1");
    }
}
 
