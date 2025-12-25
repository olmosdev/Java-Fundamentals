package domain;

public class Engineer extends Human {
    // Trying to override an inheritd method with "final" keyword (It's impossible)
    public void saySomething() {
        System.out.println("Hi there, I'm a Engineer");
    }
    
    @Override
    public void sayIt() {
        System.out.println("Holis! uwu");
    } 
}
