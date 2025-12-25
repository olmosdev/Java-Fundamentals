package test;

import domain.BestFriend;
import domain.Cake;

public class FinalKeywordTest {
    // Run this despite the errors marked by the IDE
    public static void main(String[] args) {

        final int myNumber = 18;
        System.out.println("myNumber = " + myNumber);
        System.out.println("Adding + 2 to myNumber");
        
        try {
            myNumber += 2;
        } catch (Exception e) {
            System.out.println("Error!");
            System.out.println("A variable of type 'final' cannot change its value");
        }
        
        System.out.println("Who's my Best Friend? ");
        BestFriend.whoIsShe();
        System.out.println("Trying to change my best friend for another");
        
        try {
            BestFriend.MI_BESTFRIEND = "Karol G";
        } catch (Exception e) {
            System.out.println("There is no another best friend");
            System.out.println("It's impossible to change the value of a static final variable");
        }
        
        // When we create an object, we can assign a new memory referece or we can assign a new object of the same type
        Cake myCake = new Cake();
        myCake = new Cake();
        // But, with final it's not like that. However, it works the same as any object
        final Cake newCake = new Cake();
        // newCake = new Cake(); we'll get an error
        myCake.setFlavor("Chocolate");
        myCake.info();
        myCake.setFlavor("Blueberries");
        myCake.info();

    }
}
