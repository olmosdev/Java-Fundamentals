package dataaccess;

// "Interface" is a new type that is not a class, therefore do not inherit from the "Object" class
// There is also inheritance in interfaces
// The name of this file starts with a capital "i" to indicate that there is an "interface" here.

public interface IDataAccess {
    // In interfaces, if we add attributes, they automatically become constants (public static final)
    int MAXIMUM_RECORDS = 10; // Attributes have to be initialized no matter what since an interface does not have constructors
    
    // Any method that we add automatically is public and abstract (public abstract)
    // Ctrl click on the attributes or methods to see access modifiers
    // An interface focuses on behaviors
    void insert();
    void select();
    void update();
    void delete();
}
