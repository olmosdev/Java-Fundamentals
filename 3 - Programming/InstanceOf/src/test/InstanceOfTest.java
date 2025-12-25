package test;

import domain.*;

public class InstanceOfTest {

    public static void main(String[] args) {
        Employee firstEmployee = new Employee("Kaori Ruiz", 2730.60);
        determineType(firstEmployee); // What specific class does it belong to?
        //determineType2(firstEmployee); // What classes do they belong to?

        firstEmployee = new Manager("Sara Link", 3870.50, "Office");
        determineType(firstEmployee);
        //determineType2(firstEmployee);
    }

    // Instance Of: Determine the type of something at runtime
    // It allows us to ask what type of reference a certain variable is pointing to.
    public static void determineType(Employee employee) {
        // Ask about subclasses to more generic classes
        // If the variable "employee" is pointing to an in-memory object of type "Manager"
        // Is the employee variable pointing to an object of type manager?
        if (employee instanceof Manager) {
            System.out.println("Variable was received. Type -> Manager (Class or Parent class)");
            System.out.println("Converting from Employee to Manager");
            Manager manager = (Manager) employee;
            System.out.println("manager's department = " + manager.getDepartment());

        } else if (employee instanceof Employee) {
            System.out.println("Variable was received. Type -> Employee (Subclass or Child class)");
            
            try {
                /*
                At the build level, the conversion is correct. But at runtime, no.
                We cannot convert a parent class to a child class
                Polymorphism can only be seen at run time and not at compile time.
                */
                System.out.println("Converting from Employee to Manager");
                Manager manager = (Manager) employee;
                System.out.println("manager = " + manager.getDepartment());
            } catch (ClassCastException cce) {
                System.out.println(((Object) cce).getClass().getName());
                System.out.println("Converting from Employee to Employee");
                System.out.println("employee = " + employee.getDetails());
            }

        } else if (employee instanceof Object) {
            System.out.println("Variable was received. Type -> Objcect (Parent super class");
            System.out.println("Converting from Employee to Object");
            ((Object) employee).toString();
        }
    }

    public static void determineType2(Employee employee) {
        if (employee instanceof Manager) {
            System.out.println("[] Variable was received. Type -> Manager (Class or Parent class)");
        }
        if (employee instanceof Employee) {
            System.out.println("[] Variable was received. Type -> Employee (Subclass or Child class)");
        }
        if (employee instanceof Object) {
            System.out.println("[] Variable was received. Type -> Objcect (Parent super class");
        }
        System.out.println("");
    }
}
