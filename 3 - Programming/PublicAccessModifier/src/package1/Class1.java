package package1;

// Because it's a public class, this class is reachable anywhere
public class Class1 {

    // This attribute is accessible from anywhere without the need for a Getter or Setter because it's public
    public String publicAttribute = "I'm a public attribute";

    // From another class and without restrictions we can access this constructor to create objects of this class
    public Class1() {
        System.out.println("I'm a public constructor from Class1");
    }

    public void publicMethod() {
        System.out.println("I'm a public method from Class1 being executed anywhere");
    }
}
