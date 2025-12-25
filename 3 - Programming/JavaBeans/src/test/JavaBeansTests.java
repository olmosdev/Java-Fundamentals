package test;

import domain.PersonBean;

public class JavaBeansTests {
    
    /*
    Why does the PersonBean class implement the "Serializable" interface? Because if the object needs to be transferred from one server 
    to another server over the network, this is where the concept of "Serialization" and "Deserialization" has to be applied. In other 
    words, we are converting our object into binary language (0 and 1).
    */
    public static void main(String[] args) {
        PersonBean person = new PersonBean();
        person.setName("Karoline");
        person.setLastName("Solis");
        System.out.println("person = " + person);
        
        System.out.println("Name = " + person.getName());
        System.out.println("Last name = " + person.getLastName());
    }
}
