package domain;

public abstract class GeometricFigure {

    protected String figureType;

    protected GeometricFigure(String figureType) {
        this.figureType = figureType;
    }

    // Pending implementation in child classes or subclasses
    public abstract void draw();

    public String getFigureType() {
        return figureType;
    }

    public void setFigureType(String figureType) {
        this.figureType = figureType;
    }

    @Override
    public String toString() {
        return "GeometricFigure{" + "figureType=" + figureType + '}';
    }
}
