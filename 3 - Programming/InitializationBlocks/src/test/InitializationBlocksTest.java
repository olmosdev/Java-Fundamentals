package test;

import domain.Person;

public class InitializationBlocksTest {

    public static void main(String[] args) {
        Person firstPerson = new Person();
        System.out.println("firstPerson = " + firstPerson);
        System.out.println("");
        Person secondPerson = new Person();
        System.out.println("secondPerson = " + secondPerson);
    }
}
