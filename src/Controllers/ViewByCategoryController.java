
package Controllers;

import Controllers.ControllerWithExpenseManager;
import Controllers.MainViewController;
import ModelClasses.Expense;
import ModelClasses.ExpenseManager;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class ViewByCategoryController implements Initializable, ControllerWithExpenseManager {

    @FXML
    private TableView<Expense> ExpenseTable;
    @FXML
    private TextField EnterCategoryTextField;
    @FXML
    private TableColumn<Expense, Integer> idColumn;
    @FXML
    private TableColumn<Expense, String> dateColumn;
    @FXML
    private TableColumn<Expense, String> categoryColumn;
    @FXML
    private TableColumn<Expense, Double> amountColumn;
    @FXML
    private TableColumn<Expense, Integer> quantityColumn;
    @FXML
    private TableColumn<Expense, String> descriptionColumn;
    @FXML
    private Button GoBackButton;
    
    private ObservableList<Expense> filteredData; 
    private ExpenseManager expenseManager;

    public ViewByCategoryController(){
         
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
        // Initialize filteredData to be an empty list initially
        filteredData = FXCollections.observableArrayList();

        // Bind the filtered data to the TableView
        ExpenseTable.setItems(filteredData);

        // Set up the table columns using PropertyValueFactory (if using getter methods)
        idColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        dateColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDate().toString()));
        categoryColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCategory()));
        amountColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleDoubleProperty(cellData.getValue().getAmount()).asObject());
        quantityColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getQuantity()).asObject());
        descriptionColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDescription()));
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

    @Override
    public void setExpenseManager(ExpenseManager expenseManager) {
        
        this.expenseManager=expenseManager;
        System.out.println("Expense manager initialized");
        
        if(this.expenseManager!=null){
            System.out.println("true");
        }
    }

 
    // Load filtered data from the file dynamically based on user input
    private void loadFilteredData(String categoryInput) {
        // Create a new list to hold filtered data
        ObservableList<Expense> expensesList = FXCollections.observableArrayList();

        try (BufferedReader br = new BufferedReader(new FileReader("expenses.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); 
                if (data.length == 6) {
                    int id = Integer.parseInt(data[0]);
                    LocalDate date = LocalDate.parse(data[1]); // Parse date
                    String category = data[2];
                    double amount = Double.parseDouble(data[3]);
                    int quantity = Integer.parseInt(data[4]);
                    String description = data[5];

                    // Check if the category matches the user input
                    if (category.toLowerCase().contains(categoryInput)) {
                        
                        Expense filteredExpense = new Expense(date, category, amount, quantity, description);
                        filteredExpense.setId(id);
                        expensesList.add(filteredExpense);
                        // Add the expense to the filtered list
                        //expensesList.add(new Expense(date, category, amount, quantity, description));
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // Handle file reading errors
        }

        // Update the filtered data in the TableView
        filteredData.setAll(expensesList);
    }

    @FXML
    private void takeInput(javafx.scene.input.KeyEvent event) {
        
        String categoryInput = EnterCategoryTextField.getText().toLowerCase();

        // Start filtering as the user types
        loadFilteredData(categoryInput);
    }
    
}
