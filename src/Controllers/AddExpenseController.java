
package Controllers;

import ModelClasses.Expense;
import ModelClasses.ExpenseManager;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


public class AddExpenseController implements Initializable, ControllerWithExpenseManager {

    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField tfCategory;
    @FXML
    private TextField tfAmount;
    @FXML
    private TextField tfQuantity;
    @FXML
    private TextArea taDescription;

    private ExpenseManager expenseManager;
    @FXML
    private Button goBackButton;
    
    public AddExpenseController() {
        // Default constructor 
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
    }    

    @FXML
    private void AddBtnClicked(ActionEvent event) {
        
        // Step 1: Get user inputs
        LocalDate selectedDate = datePicker.getValue();
        String category = tfCategory.getText().trim();
        String amountText = tfAmount.getText().trim();
        String quantityText = tfQuantity.getText().trim();
        String description = taDescription.getText().trim();

        // Step 2: Validate inputs
        if (selectedDate == null || category.isEmpty() || amountText.isEmpty() || quantityText.isEmpty()) {
            
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill in all the fields correctly.");
            return;
        }

        double amount = 0.0;
        int quantity = 0;
        
        try {
            // Convert amount and quantity to appropriate types
            amount = Double.parseDouble(amountText);
            quantity = Integer.parseInt(quantityText);

            // Validate if amount and quantity are positive
            if (amount <= 0 || quantity <= 0) {
                
                showAlert(Alert.AlertType.ERROR, "Error", "Amount and quantity should be positive numbers.");
                return;
            }

        } catch (NumberFormatException e) {
            // If the user entered an invalid number
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid number format for amount or quantity.");
            return;
        }
        // Step 3: Create Expense object
        Expense newExpense = new Expense(selectedDate, category, amount, quantity, description);

        // Step 4: Add the new expense using ExpenseManager
        expenseManager.addExpense(newExpense);

        clearFields();

        // Step 5: Confirm the expense was added
        showAlert(Alert.AlertType.INFORMATION, "Success", "Expense added successfully!");  
    }
    
    // Clear all the fields after adding the expense
    private void clearFields() {
        datePicker.setValue(null);
        tfCategory.clear();
        tfAmount.clear();
        tfQuantity.clear();
        taDescription.clear();
    }
    
    public void setExpenseManager(ExpenseManager expenseManager) {
        
        this.expenseManager = expenseManager;
        System.out.println("Expense manager initialized");
        
        if(this.expenseManager!=null){
            System.out.println("true");
            
        }
        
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
            Stage stage = (Stage) goBackButton.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (IOException e) {
            
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
    
   
    

