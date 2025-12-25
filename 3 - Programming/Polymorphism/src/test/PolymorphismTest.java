package test;

import domain.*;

public class PolymorphismTest {
    
    public static void main(String[] args) {
        Employee firstEmployee = new Employee("Kaori Ruiz", 2730.60);
        //System.out.println("firstEmployee = " + firstEmployee.getDetails());
        printer(firstEmployee);
        
        Manager firstManager = new Manager("Noemi Arali", 4870.50, "Sales");
        //System.out.println("firstManager = " + firstManager.getDetails());
        printer(firstManager);
        
        /*
        Polymorphism means that we can execute different methods of different types with the same type. whether they are the 
        parent class or daughter class.
        Polymorphism: Multiple forms at runtime.
        What matters is the reference of the object that is being created in memory (what is on the right side creates the object in memory), 
        then it is stored in HEAP memory and that reference is stored in the variable (on the left side).
        For these reasons, we can do the following:
        */
        firstEmployee = new Manager("Sara Link", 3870.50, "Office");
        printer(firstEmployee);
    }
    
    // Applying the concept of polymorphism
    public static void printer(Employee employee) { // Using the most generic type between class and subclass
        /*
        Exactly in the next line the concept of polymorphism is applied
        Why? At runtime, the method that will be executed will depend on the type of reference that 
        the function has received.
        The variable "employee" of type "Employee" can point to and store references to the child class "Manager"
        because they have a relationship between parent class and child class
        Polymorphism: Multiple behaviors depending on the type that is referenced in memory
        */
        String details = employee.getDetails();
        System.out.println("employee = " + details); // 
    }
}
