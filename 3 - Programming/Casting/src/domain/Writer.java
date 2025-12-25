package domain;

public class Writer extends Employee {
    
    final WritingType writingType;
    
    public Writer(String name, double salary, WritingType writingType) {
        super(name, salary);
        this.writingType = writingType;
    }
    
    @Override
    public String getDetails() {
        return String.format("%s -> Writing type: %s\n", super.getDetails(), this.writingType.getDescription());
    }

    @Override
    public String toString() {
        return String.format("Writer{writingType=%s, parent_class=%s}", writingType, super.toString());
    }
    
    public WritingType getWritingType() {
        return this.writingType;
    }
}
