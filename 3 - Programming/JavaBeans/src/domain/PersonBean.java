/*
The suffix "Bean" in the name of this file is not necessary, but is usually added to the name of a file that 
is going to be a JavaBean just for custom.
*/
package domain;

import java.io.Serializable;

// This class is considered a JavaBean due to its characteristics
public class PersonBean implements Serializable {
    // 1. Attributes in a JavaBean class must be private. Additionally, the class must implement the "Serializable" interface
    private String name;
    private String lastName;
    
    // 2. It is mandatory to at least have an empty constructor and that it be public
    public PersonBean() {
        
    }
    
    public PersonBean(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
    }
    
    // 3. Each private attribute of our class must have a Getter and Setter associated with it. They must be public
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    // It is optional to implement "toString()", "hashCode()" and "equals()"
    @Override
    public String toString() {
        return "PersonBean{" + "name=" + name + ", lastName=" + lastName + '}';
    }
    
}
