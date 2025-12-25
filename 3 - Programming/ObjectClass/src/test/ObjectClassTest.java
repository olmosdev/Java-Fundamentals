package test;

import domain.Employee;

public class ObjectClassTest {

    public static void main(String[] args) {
        // IMPORTANT RULE WHEN IMPLEMENTING "equals()": If we add equals() we must implement hashCode()
        Employee firstEmployee = new Employee("Karolina", 6000.72);
        Employee secondEmployee = new Employee("Karolina", 6000.72);
        compareObjects(firstEmployee, secondEmployee);
        
        // Same reference
        Employee thirdEmployee = firstEmployee;
        compareObjects(firstEmployee, thirdEmployee);
        
        // From uppercase "K" to lowercase "k"
        secondEmployee.setName("karolina"); 
        compareObjects(firstEmployee, secondEmployee);

        
    }
    
    public static void compareObjects(Employee firstEmployee, Employee secondEmployee) {
        // Comparing memory references
        if (firstEmployee == secondEmployee) {
            System.out.println("Same memory reference");
        } else {
            System.out.println("Different memory reference");
        }

        // Comparing the content of objects
        if (firstEmployee.equals(secondEmployee)) {
            System.out.println("Same content");
        } else {
            System.out.println("Different content");
        }
        
        // If the equals() method returns a result, the hashCode() method must return the same result
        // Comparing objects using an integer value
        if (firstEmployee.hashCode() == secondEmployee.hashCode()) {
            System.out.println("Same hashCode value");
        } else {
            System.out.println("Different hashCode value");
        }
        System.out.println("");
    }
}
