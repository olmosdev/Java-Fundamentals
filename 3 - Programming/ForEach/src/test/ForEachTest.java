package test;

import domain.Person;

public class ForEachTest {
    
    public static void main(String[] args) {
        int[] ages = {5, 6, 8, 9};
        
        // Classic For Loop
        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i]);
        }
        System.out.println("");
        // Improved For Loop
        for (int age: ages) {
            System.out.println(age);
        }
        
        // Note: We cannot use "var" keyword to declare an array
        Person[] people = {new Person("Fiorella"), new Person("Antonela"), new Person("Karoline")};
        for (Person person: people) {
            System.out.println("person = " + person);
        }
        System.out.println("");
        /*
        Sometimes, we can use parent classes to iterate arrays since a parent class can store a reference of a child class. 
        But this can't be the other way around.
        */
        for (Object person: people) {
            System.out.println("person = " + person);
        }
    }
}
