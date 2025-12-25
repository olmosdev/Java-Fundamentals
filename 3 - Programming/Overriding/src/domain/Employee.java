package domain;

public class Employee {

    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    //https://www.geeksforgeeks.org/java-string-format-method-with-examples/
    //https://www.javatpoint.com/java-string-format
    public String getDetails() {
        return String.format("[Name: %s | Salary: %f]\n", this.name, this.salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}
