
package MainApp;

import Controllers.ControllerWithExpenseManager;
import ModelClasses.ExpenseManager;
import java.io.IOException;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppStart extends Application{
    
    public static void main(String[] args){
      
        launch();
    }
    
    @Override
    public void start(Stage stage) throws IOException {
        
        // Create ExpenseManager instance
        ExpenseManager expenseManager = new ExpenseManager();
        
        if(expenseManager!=null)
           System.out.println("expense manager object is created");
    

        // Use FXMLLoader instance to load the FXML and get the controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/MainView.fxml"));
        Parent root = loader.load(); // Load the FXML

        // Get the controller and set the ExpenseManager
        ControllerWithExpenseManager mainController = loader.getController();
        mainController.setExpenseManager(expenseManager);

        // Set up the scene
        Scene s1 = new Scene(root);
        stage.setTitle("Expense Tracker App");
        stage.setScene(s1);
        stage.show();
    
    
    }
    
}
