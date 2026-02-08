
package ModelClasses;
import java.io.File;
import java.io.IOException;

public class FileUtil {
    
    private static final String FILE_PATH = "expenses.csv"; // Path to the file where expenses will be stored
    
    public static void createFileIfNotExists() {
        
        File file = new File(FILE_PATH);
        
        if (!file.exists()) {
            try {
              
                file.createNewFile();
                
            } catch (IOException e) {
                
                System.out.println("Error creating file: " + e.getMessage());
            }
        }
    }
    
}
