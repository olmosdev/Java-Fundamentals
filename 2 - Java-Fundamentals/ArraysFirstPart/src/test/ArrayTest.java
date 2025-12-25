package test;

public class ArrayTest {

    public static void main(String[] args) {
        // Arrays are an "object" type. They inherit from the "object" class

        double foodPrices[] = new double[3];
        System.out.println("foodPrices = " + foodPrices);
        foodPrices[0] = 19.90;
        foodPrices[1] = 39.90;
        foodPrices[2] = 54.90;
        System.out.println("Recovering the second price: " + foodPrices[1]);

        // If we do the next, the IDE won't report an error. Why? This is known as a runtime error and not a compile-level error
        System.out.println("Trying foodPrices[3] = 12.24;");
        try {
            foodPrices[3] = 12.24;
        } catch (Exception e) {
            System.out.println("That was not possible :(");
        }

        // Another wat to define an array without setting a size and assigning elements at the same time
        // https://www.freecodecamp.org/espanol/news/como-imprimir-arreglos-en-java/
        String[] food = {"Chocolate Big Cookie", "Simple Burger", "Simple CheeseBurger"};

        for (int index = 0; index < foodPrices.length; index++) {
            // https://codigofacilito.com/articulos/format-string-java
            // %s (string), %d (integer), %b (boolean), %f (float)
            System.out.printf("%s: %.2f\n", food[index], foodPrices[index]);
            // Using String.Format: https://www.geeksforgeeks.org/java-string-format-method-with-examples/
            String str = String.format("%s: %.2f", food[index], foodPrices[index]);
            System.out.println(str);
            // Using StringBuilder: https://www.geeksforgeeks.org/stringbuilder-class-in-java-with-examples/
            StringBuilder text = new StringBuilder("Food: ");
            text.append(food[index]);
            text.append(" -> $");
            text.append(foodPrices[index]);
            text.append(" MXN");
            System.out.println(text);
        }
    }
}
