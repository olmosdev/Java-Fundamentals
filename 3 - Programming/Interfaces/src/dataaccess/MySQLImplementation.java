package dataaccess;

/*
With the keyword "implements" we are forcing the classes that want to implement the "IDataAcess" interface to create the behaviors defined 
in their methods.
If we do not add those methods, we are forced to convert the class that wants to take the behaviors of an interface to an abstract class.
Even if we don't add just one method out of several, we have to convert the class to an abstract class
*/ 
public class MySQLImplementation implements IDataAccess {

    @Override
    public void insert() {
        System.out.println("Insert from MySQL");
    }

    @Override
    public void select() {
        System.out.println("Select from MySQL");
    }

    @Override
    public void update() {
        System.out.println("Update from MySQL");
    }

    @Override
    public void delete() {
        System.out.println("Delete from MySQL");
    }
    
}
