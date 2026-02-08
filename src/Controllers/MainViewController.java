package Controllers;

import ModelClasses.ExpenseManager;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class MainViewController implements Initializable, ControllerWithExpenseManager {

    @FXML
    private Button showAddExpenseView;
    @FXML
    private Button showDeleteExpenseView;
    @FXML
    private Button showViewExpensesView;
    @FXML
    private Button showViewByCategoryView;
    
    private ExpenseManager expenseManager;
     
    public MainViewController() {
       
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
      
    }    
   
    @FXML
    private void showAddExpenseView() throws IOException {
        
        showView("/Views/AddExpense.fxml");
    }

    @FXML
    private void showViewExpensesView() throws IOException {
        
        showView("/Views/ViewExpenses.fxml");
    }

    @FXML
    private void showViewByCategoryView() throws IOException {
        
        showView("/Views/ViewByCategory.fxml");
    }

    @FXML
    private void showDeleteExpenseView() throws IOException {
        
      showView("/Views/DeleteExpense.fxml");
    }
    
    // A utility method to load FXML, pass ExpenseManager, and reuse the stage
    private void showView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            // Get the controller of the loaded view and pass the ExpenseManager
            Object controller = loader.getController();
            if (controller instanceof ControllerWithExpenseManager) {
                ((ControllerWithExpenseManager) controller).setExpenseManager(expenseManager);
                
            }

            // Get the current stage and set the new scene
            Stage stage = (Stage) showAddExpenseView.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
             
        }
    }

    @Override
    public void setExpenseManager(ExpenseManager expenseManager) {
        
        this.expenseManager = expenseManager;
        System.out.println("Expense manager initialized");
        
        if(this.expenseManager!=null){
            System.out.println("true");
            
        }
    }
}