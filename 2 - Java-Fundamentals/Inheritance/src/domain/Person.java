package domain;

public class Person {
    // We use "protected" to directly access the variable from the child class (without Getters or setters)
    protected String name; 
    protected char gender;
    protected int age;
    protected String address;
    
    public Person() {
        
    }
    
    public Person(String name) {
        this.name = name;
    }
    
    // Ctrl + Insert Code... +  Constructor (Select all attributes)
    public Person(String name, char gender, int age, String address) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.address = address;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return this.gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Person{");
        sb.append("name=").append(name);
        sb.append(", gender=").append(gender);
        sb.append(", age=").append(age);
        sb.append(", address=").append(address);
        sb.append(", ").append(super.toString()); // "super" is referencing the parent class (Object)
        sb.append('}');
        return sb.toString();
    }
    
}
