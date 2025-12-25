package test;

import static filemanagement.FileManagement.*;

public class FileManagementTests {
    
    public static void main(String[] args) {
        /*
        Specifying routes
        Windows: var fileName = "C:\\foldername\\myFile.txt"
        Mac or Linux: var fileName = "/foldername/myFile.txt" In Linux, make sure that the folder where the file will be has write permissions
        */
        var filePath = "myFile.txt";
        createFile(filePath);
        writeFile(filePath, "I want to eat pizza :)");
        addContentToFile(filePath, "I want to eat tacos :)");
        addContentToFile(filePath, "I want to eat cheeseburger :)");
        readFile(filePath);
    }
}
