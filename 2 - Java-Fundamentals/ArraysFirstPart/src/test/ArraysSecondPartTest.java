package test;

import domain.Person;

class ArraysSecondPartTest {

    public static void main(String[] args) {
        int[][] ages = new int[3][2]; // Rows, Columns
        System.out.println("ages = " + ages);

        ages[0][0] = 5;
        ages[0][1] = 7;
        ages[1][0] = 8;
        ages[1][1] = 4;
        printArrays(ages);

        // Simplified syntax
        String[][] students = {
            {"Diego Olmos", "Software Engineer"},
            {"Sonia Costa", "Theoretical physics", "snd@gmail.com"}
        };
        String[] headers = {"Name", "Career", "Mail"};
        printArrays(students, headers);
        
        Person[][] people = new Person[3][2];
        people[0][0] = new Person("Karolina");
        people[0][1] = new Person("Teresa");
        printArrays(people);
    }

    public static void printArrays(int[][] arrays) {
        for (byte row = 0; row < arrays.length; row++) {
            for (byte column = 0; column < arrays[row].length; column++) {
                System.out.printf("\t[%d][%d]: %d", row, column, arrays[row][column]);
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void printArrays(Object[][] arrays) {
        for (byte row = 0; row < arrays.length; row++) {
            for (byte column = 0; column < arrays[row].length; column++) {
                System.out.printf("\t[%d][%d]: %s", row, column, arrays[row][column]);
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void printArrays(Object[][] arrays, String[] headers) {
        for (byte index = 0; index < headers.length; index++) {
            System.out.printf("\t[%s]\t", headers[index]);
        }
        System.out.println();
        for (byte row = 0; row < arrays.length; row++) {
            for (byte column = 0; column < arrays[row].length; column++) {
                System.out.printf("\t%s", arrays[row][column]);
            }
            System.out.println();
        }
        System.out.println();
    }
}
