
package Controllers;

import ModelClasses.Expense;
import ModelClasses.ExpenseManager;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Callback;

public class ViewExpensesController implements Initializable, ControllerWithExpenseManager {

    @FXML
    private Button CalulateTotalButton;
    @FXML
    private TextField TotalTextField;
    @FXML
    private Button GoBackButton;
    @FXML
    private TableView<Expense> expenseTable;
    @FXML
    private TableColumn<Expense, Integer> idColumn;
    @FXML
    private TableColumn<Expense, LocalDate> dateColumn;
    @FXML
    private TableColumn<Expense, String> categoryColumn;
    @FXML
    private TableColumn<Expense, Double> amountColumn;
    @FXML
    private TableColumn<Expense, Integer> quantityColumn;
    @FXML
    private TableColumn<Expense, String> descriptionColumn;
    
    private ObservableList<Expense> expenses;
     
    private ExpenseManager expenseManager= new ExpenseManager();
    
    public ViewExpensesController() {
        // Default constructor 
    }
      
     public void setExpenseManager(ExpenseManager expenseManager) {
        
        this.expenseManager = expenseManager;
        System.out.println("Expense manager initialized");
        
        if(this.expenseManager!=null){
            System.out.println("true");
        }
    }
      
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        if(expenseManager==null){
            System.out.println("ExpenseManager is null");
        }    
        // Set up the table columns without using Properties
        idColumn.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        dateColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDate()));
        categoryColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategory()));
        amountColumn.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getAmount()).asObject());
        quantityColumn.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getQuantity()).asObject());
        descriptionColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescription()));

        // Format the date column
        dateColumn.setCellFactory(new Callback<TableColumn<Expense, LocalDate>, TableCell<Expense, LocalDate>>() {
        @Override
        public TableCell<Expense, LocalDate> call(TableColumn<Expense, LocalDate> param) {
            
            return new TableCell<Expense, LocalDate>() {
                @Override
                protected void updateItem(LocalDate item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        // Format the date as "yyyy-MM-dd" or any format you prefer
                        setText(item.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                    }
                }
            };
        }
    });

    // Load data into the table
    expenses = FXCollections.observableArrayList(expenseManager.getAllExpenses());
    expenseTable.setItems(expenses);
    }    
    
  
    @FXML
    private void calculateTotal(ActionEvent event) {
        
        // Get the total expenses from the ExpenseManager
        double total = expenseManager.getTotalExpenses();  

        // Display the total in the TextField
        TotalTextField.setText(String.valueOf(total));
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
            
        }catch (IOException e) {
            
            e.printStackTrace();
        }
    }
}

    

