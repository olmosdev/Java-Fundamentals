package test;

import domain.Manager;

public class OverridingTest {
    
    public static void main(String[] args) {
        Manager firstManager = new Manager("Sonia Lopez", 5700.50, "Sales");;
        System.out.println("firstManager = " + firstManager.getDetails());
    }
}
