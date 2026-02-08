
package Controllers;

import ModelClasses.ExpenseManager;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class DeleteExpenseController implements Initializable, ControllerWithExpenseManager {

    @FXML
    private TextField tfID;
    
    private ExpenseManager expenseManager;
     
    @FXML
    private Button GoBackButton;
    
    public DeleteExpenseController(){
        
        
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
    }    

    public void setExpenseManager(ExpenseManager expenseManager) {
        
        this.expenseManager = expenseManager;
        System.out.println("Expense manager initialized");
        
        if(this.expenseManager!=null){
            System.out.println("true");
        }
        
    }
    
    @FXML
    private void DeleteBtnClicked(ActionEvent event) {
        
        String idText = tfID.getText().trim();  // Get the text from the TextField

        // Check if the ID is a valid number
        if (idText.isEmpty()) {
            showAlert("Error", "Please enter a valid expense ID.");
            return;
        }

        try {
            int expenseId = Integer.parseInt(idText);  // Parse the ID to integer
            boolean isDeleted = expenseManager.deleteExpense(expenseId);  // Call deleteExpense

            if (isDeleted) {
                showAlert("Success", "Expense deleted successfully!");
            } 
            else {
                showAlert("Error", "Expense with the provided ID does not exist.");
            }

        } catch (NumberFormatException e) {
            // Handle invalid ID input
            showAlert("Error", "Invalid ID format. Please enter a numeric ID.");
        }
    }
    
    // Method to show a simple Alert dialog for success/error
    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void goBack(ActionEvent event) {
        
        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Views/MainView.fxml"));
            AnchorPane root = loader.load();

            // Pass the ExpenseManager instance
            MainViewController mainController = loader.getController();
            mainController.setExpenseManager(expenseManager);

            // Set the new scene
            Stage stage = (Stage) GoBackButton.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (IOException e) {
            
            e.printStackTrace();
        }
    }
    
}
