package ProjectBox;

public class Box {

    // Attributes
    int height;
    int width;
    int depth;

    // Empty construtor
    public Box() {
        System.out.println("Box created successfully");
    }

    // Constructor with parameters that needs to receive arguments (https://youtu.be/Z7pwLrNGbjo?si=gOQG6Q6jkckhgIEZ)
    public Box(int height, int width, int depth) {
        this.height = height;
        this.width = width;
        this.depth = depth;
        System.out.println("Box created successfully");
    }

    public float calculateVolume() {
        return this.height * this.width * this.depth;
    }
}
