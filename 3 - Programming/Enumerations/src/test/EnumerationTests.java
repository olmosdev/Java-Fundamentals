package test;

import enumeration.Continents;
import enumeration.Days;

public class EnumerationTests {

    public static void main(String[] args) {
        System.out.println("Day 1: " + Days.MONDAY);
        guessDayOfTheWeek(Days.MONDAY);
        guessDayOfTheWeek(Days.SUNDAY);
        
        System.out.println("Fourth continent: " + Continents.AFRICA);
        System.out.println("Number of countries on the fourth continent: " + Continents.AFRICA.getCountries());
        System.out.println("Size of the fourth continent: " + Continents.AFRICA.getArea());
        
        System.out.println("First continent: " + Continents.NORTH_AMERICA);
        System.out.println("Number of countries on the first continent: " + Continents.NORTH_AMERICA.getCountries());
        System.out.println("Size of the first continent: " + Continents.NORTH_AMERICA.getArea());
    }

    public static void guessDayOfTheWeek(Days day) {
        /*switch (day) {
            case MONDAY:
                System.out.println("First day of the week");
                break;
            case TUESDAY:
                System.out.println("Second day of the week");
                break;
            case WEDNESDAY:
                System.out.println("Third day of the week");
                break;
            case THURSDAY:
                System.out.println("Fourth day of the week");
                break;  
            case FRIDAY:
                System.out.println("Fifth day of the week");
                break;    
            default:
                System.out.println("It's Weekend");*/
        // Using "rule switch"
        switch (day) {
            case MONDAY -> System.out.println("First day of the week");
            case TUESDAY -> System.out.println("Second day of the week");
            case WEDNESDAY -> System.out.println("Third day of the week");
            case THURSDAY -> System.out.println("Fourth day of the week");
            case FRIDAY -> System.out.println("Fifth day of the week");
            default -> System.out.println("It's Weekend");
        }
    }
}
