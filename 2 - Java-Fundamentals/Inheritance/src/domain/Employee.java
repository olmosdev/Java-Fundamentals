package domain;

// Java only has simple inheritance. It's not the same as Python which has multiple inheritance
public class Employee extends Person{
    // Protected to handle inheritance. Private to not handle it.
    private int employeeId;
    private double salary;
    private static int employeeCounter;
    
    // What does Constructor overloading mean? It refers to the use of more than one contructor in an instance class.
    public Employee(){
        // super() here, implicitly super() is being called by the compiler
        //...put it here. So, It does not matter if we create a new object with different constructors (1)
        this.employeeId = ++Employee.employeeCounter; 
    }
    
    public Employee(String name, double salary) {
        // Now, internally we are going to call from this contructor with arguments to the empty constructor... (2)
        // super(name); ...for obvious reasons, we cannot use "super" anymore (2)
        this(); //  Calling the empty constructor
        // But, how can we initialize the attributes of the parent class? Manually.
        this.name = name;
        // To always initialize an ID for each new created object we need to remove the following line of code and... (1)
        //this.employeeId = ++Employee.employeeCounter;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee{");
        sb.append("\n\t");
        sb.append("employeeId=").append(this.employeeId);
        sb.append(", salary=").append(this.salary);
        sb.append(", name=").append(this.name);
        sb.append(", ").append(super.toString()); // Calling a method of the parent class
        sb.append("\n");
        sb.append('}');
        return sb.toString();
    }
    
}
