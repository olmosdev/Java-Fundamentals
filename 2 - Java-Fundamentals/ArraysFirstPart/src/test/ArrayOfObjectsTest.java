package test;

import domain.Person;

public class ArrayOfObjectsTest {

    public static void main(String[] args) {
        // Value of "object" type == null
        // numbers == 0
        Person[] people = new Person[2];
        people[0] = new Person("Yolanda");
        people[1] = new Person("Carmen");
        
        // Ways to loop through an array
        for (int index = 0; index < people.length; index++) {
            System.out.printf("person %d = %s\n", index, people[index]);
        }
        
        for (Person person : people) {
            System.out.println(person);
        }
        
        // Using summary syntax
        Person people2[] = {new Person("Maria"), new Person("Mikaela")};
        for (Person person : people2) {
            System.out.println(person);
        }
    }
}
