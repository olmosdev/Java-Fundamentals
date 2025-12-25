package test;

import domain.Customer;
import domain.Employee;
import java.util.Date;

public class InheritanceTest {
    public static void main(String[] args) {
        Employee firstEmployee = new Employee("Diego Olmos", 7000.0);
        System.out.println("firstEmployee = " + firstEmployee);
        
        Employee secondEmployee = new Employee("Cat Valentine", 7000.1);
        System.out.println("secondEmployee = " + secondEmployee);
        
        Employee emptyEmployee = new Employee();
        System.out.println("emptyEmployee = " + emptyEmployee);
        
        Customer firstCustomer = new Customer(new Date(), true, "Teresa Dominguez", 'F', 23, "Melbourne Millbrook #151413");
        System.out.println("firstCustomer = " + firstCustomer);
        
        var registrationDate = new Date();
        Customer secondCustomer = new Customer(registrationDate, true, "Maria Marquez", 'F', 23, "Japan Millbrook #151413");
        System.out.println("secondCustomer = " + secondCustomer);
    }
}
