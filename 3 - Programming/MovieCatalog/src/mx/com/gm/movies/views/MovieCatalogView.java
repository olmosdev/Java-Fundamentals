package mx.com.gm.movies.views;

import java.util.Scanner;
import mx.com.gm.movies.service.*;

/*
Working with the presentation layer that communicates with the business (service) layer. However, it doesn't communicate with the 
data layer. This is known as "Low coupling and High cohesion."
Low coupling: Using the fewest relationships between classes.
High cohesion: Each class is responsible for carrying out its task and nothing else.
The data layer is responsible for communicating with the file. The business layer is responsible for carrying out the operations 
of our application. The presentation layer is responsible for showing information to the user, and also reading information from the user.
*/
public class MovieCatalogView {

    public static void main(String[] args) {
        var option = -1;
        var scanner = new Scanner(System.in);
        IMovieCatalog catalog = new MovieCatalogImplementation();
        StringBuilder menu = new StringBuilder();
        
        menu.append("::: MOVIES CATALOG :::").append("\n\n");
        menu.append("[0] Exit").append("\n");
        menu.append("(1) Initialize movie catalog").append("\n");
        menu.append("(2) Add a movie").append("\n");
        menu.append("(3) Display movies").append("\n");
        menu.append("(4) Search for a movie").append("\n\n");
        menu.append("Choice: ");
        
        while (option != 0) {
            System.out.println(menu);
            option = Integer.parseInt(scanner.nextLine());
            
            switch (option) {
                case 0:
                    System.out.println("Thanks! Come back again (soon)");
                    break;
                case 1:
                    catalog.initializeMovieCatalog();
                    break;
                case 2:
                    System.out.println("Type the movie: ");
                    var movieName = scanner.nextLine();
                    catalog.addMovie(movieName);
                    break;
                case 3:
                    System.out.println("Recently added movies:");
                    catalog.displayMovies();
                    break;
                case 4: 
                    System.out.println("Movie to be searched: ");
                    var seacrh = scanner.nextLine();
                    catalog.searchMovie(seacrh);
                    break;
                default:
                    System.out.println("Unknown option");
                    break;
            }
        }
        
    }
}
