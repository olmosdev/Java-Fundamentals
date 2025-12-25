package mx.com.gm.movies.service;

// Service == Bussiness (In other words, this is the business layer)
// The business layer (service) is responsible for processing exceptions so as not to propagate them.
import mx.com.gm.movies.data.DataAccessImplementation;
import mx.com.gm.movies.data.IDataAccess;
import mx.com.gm.movies.domain.Movie;
import mx.com.gm.movies.exceptions.DataAccessException;

public class MovieCatalogImplementation implements IMovieCatalog {

    private final IDataAccess data;

    public MovieCatalogImplementation() {
        this.data = new DataAccessImplementation();
    }

    @Override
    public void addMovie(String movieName) {
        Movie movie = new Movie(movieName);
        boolean append = false;

        try {
            append = data.exists(RESOURCE_PATH);
            data.insert(movie, RESOURCE_PATH, append);
        } catch (DataAccessException ex) {
            System.out.println("Data Access error");
            ex.printStackTrace(System.out);
        }
    }

    @Override
    public void displayMovies() {
        try {
            var movies = this.data.selectAll(RESOURCE_PATH);
            for (var movie : movies) {
                System.out.println("-> " + movie);
            }
        } catch (DataAccessException ex) {
            System.out.println("Data Access error");
            ex.printStackTrace(System.out);
        }
    }

    @Override
    public void searchMovie(String movieName) {
        String search = null;
        try {
            search = data.select(RESOURCE_PATH, movieName);
        } catch (DataAccessException ex) {
            System.out.println("Data Access error");
            ex.printStackTrace(System.out);
        }
        
        System.out.println(".:. " + search + " .:.");
    }

    @Override
    public void initializeMovieCatalog() {
        try {
            if (this.data.exists(RESOURCE_PATH)) {
                data.delete(RESOURCE_PATH);
                data.create(RESOURCE_PATH);
            } else {
                data.create(RESOURCE_PATH);
            }
        } catch (DataAccessException ex) {
            System.out.println("An error has occurred trying to initialize the movie catalog");
            ex.printStackTrace(System.out);
        }
    }

}
