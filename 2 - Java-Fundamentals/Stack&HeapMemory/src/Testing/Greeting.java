package Testing;

public class Greeting {
    String name;
    
    public Greeting(String name) {
        this.name = name;
    }
    
    public void Greet() {
        System.out.printf("Hi, %s\n", this.name);
    }
}
