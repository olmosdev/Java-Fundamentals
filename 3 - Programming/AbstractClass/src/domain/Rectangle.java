package domain;

public class Rectangle extends GeometricFigure {
    
    public Rectangle(String figureType) {
        super(figureType);
    }
    
    // Implementing pending method of abstract class
    // (It's not an overwrite, it's a first time implementation)
    @Override // We can use this annotation
    public void draw() {
        System.out.println("Printing a: " + this.getClass().getSimpleName());
    }
}
