package domain;

public class Cake {
    public final static double PRICE = 30.55;
    
    public String flavor;

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }
    
    
    
    public final void info() {
        System.out.println("I'm a cake of " + this.flavor);
    }
}
