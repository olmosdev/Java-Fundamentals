package domain;

public class Manager extends Employee {
    
    private String department;
    
    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }
    
    @Override
    /*
    If this method in the parent class had the access modifier "protected", in the subclass or child class its access 
    modifier cannot be changed to a more restrictive one. Its modifiers could be "public", "protected" or "default or package", 
    but not "private". All of the above related to overriding.
    */
    public String getDetails() {
        // When we override a method, we can use the word "super" to re-access a method of the parent class.
        //https://programandoointentandolo.com/2018/10/this-y-super-java.html
        //return String.format("[Name: %s | Salary: %f | Department: %s]\n", this.name, this.salary, this.department);
        // So...
        return String.format("%s -> Depertment: %s", super.getDetails(), this.department);
    }
}
