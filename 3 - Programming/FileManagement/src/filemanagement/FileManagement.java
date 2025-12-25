package filemanagement;

import java.io.*;

public class FileManagement {
    public static void createFile(String filePath) /*throws FileNotFoundException*/ { // This is reporting the exception in the method signature (the commented code on the left)
        File file = new File(filePath);
        
        if (file.exists()) {
            System.out.println("Currently, the file already exists");
            return;
        }
        
        /*
        When we create a PrintWriter object, its constructor throws an exception when a file cannot be created.
        With what we have studied we can do two things:
        + Add a Try-Catch block.
        + Report the exception in the method signature.
        The exception is "FileNotFoundException" which inherits from the "Exception" class, therefore this exception is 
        of type "CheckException". Which means that we must process it so that the compiler does not give us an error.
        The exceptions that inherit from the "RuntimeException" class are of type "UncheckException", so the compiler does not 
        force us to process them.
        */
        try {
            PrintWriter output = new PrintWriter(file);
            output.close();
            System.out.println("The file has been created successfully");
        } catch (FileNotFoundException ex) {
            // Reporting the exception
            ex.printStackTrace(System.out);
        }
    }
    
    // With this method we are deleting the content of the already existing file and replacing it with the new content
    public static void writeFile(String filePath, String content) {
        File file = new File(filePath);
        
        try {
            PrintWriter output = new PrintWriter(file);
            output.println(content); // This method can receive any object type
            output.close();
            System.out.println("The content was written to the file");
        } catch (FileNotFoundException ex) {
            // Reporting the exception
            ex.printStackTrace(System.out);
        }
    }
    
    public static void addContentToFile(String filePath, String content) {
        File file = new File(filePath);
        
        try {
            PrintWriter output = new PrintWriter(new FileWriter(file, true));
            output.println(content); // This method can receive any object type
            output.close();
            System.out.println("The content was added to the file");
        } catch (FileNotFoundException ex) {
            // Reporting the exception
            ex.printStackTrace(System.out);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
    }
    
    public static void readFile(String filePath) {
        var file = new File(filePath);
        try {
            // Storing character by character. Therefore, reading complete lines
            // FileReader does not read entire lines
            var input = new BufferedReader(new FileReader(file));
            var text = input.readLine(); // Just reading the first line
            
            while(text != null) {
                System.out.println(":> " + text);
                text = input.readLine();
            }
            input.close();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace(System.out);
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
    }
}
