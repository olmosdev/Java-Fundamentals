package mx.com.gm.movies.service;

public interface IMovieCatalog {
    String RESOURCE_PATH = "movies.txt";
    
    void addMovie(String movieName);
    
    void displayMovies();
    
    void searchMovie(String movieName);
    
    void initializeMovieCatalog();
}
