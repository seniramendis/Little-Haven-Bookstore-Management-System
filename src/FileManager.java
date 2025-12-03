
import java.io.FileWriter;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class FileManager {
    private final String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
    }

    public void saveToFile(Supply supply) throws IOException {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(supply.toCSV());
            writer.write(System.getProperty("line.separator"));
        }
    }
    
}
