package mx.com.gm.pcworld;

public class Mouse extends InputDevice {

    private final int mouseId;
    private static int mouseCounter;

    // If the parent class has a contructor with two arguments, at any time we have to use it here. 
    // That's why we have to implement a contructor with two arguments in the class that inherits.
    public Mouse(String inputType, String brand) {
        super(inputType, brand);
        this.mouseId = ++Mouse.mouseCounter;
    }

    @Override
    public String toString() {
        return String.format("Mouse{mouseId=%d, parentClassInfo=%s\n}", mouseId, super.toString());
    }
}
