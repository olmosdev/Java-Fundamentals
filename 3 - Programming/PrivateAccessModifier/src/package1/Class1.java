package package1;

class Class1 {

    private String privateAttribute = "I'm a private attribute from Class1";
    
    // This constructor can only be used within this same class
    private Class1() {
        System.out.println("I'm a private constructor from Class1");
    }
    
    public Class1(String something) {
        this(); // ctrl + click
        System.out.println("I'm a public constructor from Class1. Created to call the private constructor");
    }

    private void privateMethod() {
        System.out.println("I'm a private method from Class1");
    }
    
    // Encasuplation (https://garycordero1690.medium.com/opp-basics-e69d1d794c6a)
    public void callPrivateMethod() {
        this.privateMethod();
        System.out.println("This method was created to call a private method");
    }
    
    public String getPrivateAttribute() {
        return privateAttribute;
    }

    public void setPrivateAttribute(String privateAttribute) {
        this.privateAttribute = privateAttribute;
    }
}
 
