package test;

import domain.*;

public class CastingTest {

    public static void main(String[] args) {
        // MAKING DOWNCASTING (Converting a parent class to a child class)
        Employee employee;
        
        employee = new Writer("Nissa Gonzales", 3050.07, WritingType.CLASSIC);
        System.out.println("employee = " + employee);
        System.out.println(employee.getDetails());
        // employee.getWritingType(); Not available because it is not a method that the parent class and child class have in common (unlike the "toString()" method)
        System.out.printf("Writing type: %s\n", ((Writer)employee).getWritingType());
        
        // MAKING UPCASTING (Converting a child class to a parent class)
        Writer writer = (Writer) employee;
        System.out.println("Writing type: " + writer.getWritingType());
        
        Employee secondEmployee = writer;
        System.out.println(secondEmployee.getDetails()); // We can access the common methods between the parent class and the child class.
    }
}
