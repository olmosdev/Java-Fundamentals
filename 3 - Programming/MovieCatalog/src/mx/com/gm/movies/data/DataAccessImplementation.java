package mx.com.gm.movies.data;

// Fulfilling the contract defined in the interface*
import java.io.*;
import java.util.*;
import mx.com.gm.movies.domain.Movie;
import mx.com.gm.movies.exceptions.*;

public class DataAccessImplementation implements IDataAccess {

    @Override
    public boolean exists(String resourcePath) /*throws DataAccessException*/ {
        File file = new File(resourcePath);
        return file.exists();
    }

    @Override
    public void create(String resourcePath) throws DataAccessException {
        var file = new File(resourcePath);
        try {
            var output = new PrintWriter(new FileWriter(file));
            output.close();
            System.out.printf("The following file has been created: %s\n", resourcePath);
        } catch (IOException ex) {
            ex.printStackTrace(/*System.out*/);
            throw new DataAccessException("An error occurred while creating the file: " + ex.getMessage());
        }
    }

    @Override
    public List<Movie> selectAll(String resourcePath) throws DataReadException {
        var file = new File(resourcePath);
        List<Movie> movies = new ArrayList<>();

        try {
            BufferedReader input = new BufferedReader(new FileReader(file));
            String line = null;

            line = input.readLine();
            while (line != null) {
                Movie movie = new Movie(line);
                movies.add(movie);
                line = input.readLine();
            }

            input.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(/*System.out*/);
            throw new DataReadException("An error occurred while selecting all movies: " + ex.getMessage());
        } catch (IOException ex) {
            ex.printStackTrace(/*System.out*/);
            throw new DataReadException("An error occurred while selecting all movies: " + ex.getMessage());
        }

        return movies;
    }

    @Override
    public String select(String resourcePath, String search) throws DataReadException {
        var file = new File(resourcePath);
        StringBuilder result = new StringBuilder("");
        try {
            var input = new BufferedReader(new FileReader(file));
            String line = null;
            var index = 1;

            line = input.readLine();
            while (line != null) {
                if (search != null && search.equalsIgnoreCase(line)) {
                    result.append("The movie").append( " '" ).append(line).append("' ");
                    result.append(" was found in index: ").append(index);
                    break;
                }
                line = input.readLine();
                index++;
            }
            
            input.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(/*System.out*/);
            throw new DataReadException("An error occurred while searching for the movie: " + ex.getMessage());
        } catch (IOException ex) {
            ex.printStackTrace(/*System.out*/);
            throw new DataReadException("An error occurred while searching for the movie: " + ex.getMessage());
        }
        
        return (result.toString().equals("")) ? "Null" : result.toString();
    }

    @Override
    public void insert(Movie movie, String resourcePath, boolean append) throws DataWriteException {
        var file = new File(resourcePath);
        try {
            var output = new PrintWriter(new FileWriter(file, append));
            output.println(movie.toString());
            output.close();
            System.out.println(String.format("The movie '%s' was added\n", movie));
        } catch (IOException ex) {
            ex.printStackTrace(/*System.out*/);
            throw new DataWriteException("An error occurred while inserting all the movies: " + ex.getMessage());
        }
    }

    @Override
    public void delete(String resourcePath) /*throws DataAccessException*/ {
        var file = new File(resourcePath);
        if (file.exists()) file.delete();
        System.out.println("Th file was deleted");
    }

}
