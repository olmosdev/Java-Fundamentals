package mx.com.gm.pcworld;

public class Keyboard extends InputDevice {

    private final int keyboardId;
    private static int keyboardCounter;

    // If the parent class has a contructor with two arguments, at any time we have to use it here. 
    // That's why we have to implement a contructor with two arguments in the class that inherits.
    public Keyboard(String inputType, String brand) {
        super(inputType, brand);
        this.keyboardId = ++Keyboard.keyboardCounter;
    }

    @Override
    public String toString() {
        return String.format("Keyboard{keyboardId=%d, parentClassInfo=%s\n}", keyboardId, super.toString());
    }
}
