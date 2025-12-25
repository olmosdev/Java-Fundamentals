package test;

import dataaccess.*;

public class InterfaceTests {
    
    public static void main(String[] args) {
        /*
        Variables of type "interface" can point to objects of classes that have implemented that interface
        Remember that an abstract class cannot be instantiated, but an interface can. 
        https://www.tokioschool.com/noticias/clases-abstractas-java/
        You can create variables of type "Interface" but not objects of type "Interface"
        When there are common characteristics between classes, abstract classes are used, but when there are only common behaviors, 
        interfaces are used.*/
        //IDataAccess data = new IDataAccess(); not possible
        IDataAccess data = new MySQLImplementation();
        data.select(); // Polymorphism again
        printer(data); // Polymorphism again
        
        data = new OracleImplementation();
        data.select();
        printer(data);
    }
    
    public static void printer(IDataAccess data) {
        data.select();
    }
}
