package classes;

public class Person { // Ctrl + right click on "Person" in this line 

    // You need to add the "public" access modifier so that variables can be manipulated from another class or package
    // This is not a best practice, later we will see the issue of encapsulation
    public String firstName;
    public String lastName;

    public void showInfo() {
        System.out.println("First name: " + firstName);
        System.out.println("Last name: " + lastName);
    }
}
