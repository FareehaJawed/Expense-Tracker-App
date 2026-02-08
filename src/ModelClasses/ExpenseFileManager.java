
package ModelClasses;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class ExpenseFileManager {
    
    private static final String FILE_PATH = "expenses.csv";  // File path for storing expenses

    // Method to save all expenses to a file
    public static void saveExpensesToFile(List<Expense> expenses) {
        
        FileUtil.createFileIfNotExists(); //file create ho pehly agar nahi hai tou
          
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            
            for (Expense expense : expenses) {
                writer.write(expense.getId() + "," +
                             expense.getDate() + "," +
                             expense.getCategory() + "," +
                             expense.getAmount() + "," +
                             expense.getQuantity() + "," +
                             expense.getDescription());
                writer.newLine();  // next line par move kar jao for next expense
            }
        } catch (IOException e) {
            
            System.out.println("Error saving expenses to file: " + e.getMessage());

        }
    }

    // Method to load expenses from a file
    public static List<Expense> loadExpensesFromFile() {
       
       FileUtil.createFileIfNotExists();
         
       List<Expense> expenses = new ArrayList<>();
       
       //BufferedReader ka object create kr kay file read karwaye
       try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
           
           //ye variable single line hold krny k liye hai
            String line;
            while ((line = reader.readLine()) != null) { //reader say line read krwa kr String variable me hold krwa di
                
                try {
                   
                  String[] data = line.split(",");  //String class ka split method line ko comma ki base pr split kar kay array of substring bna rha
                  
                  //array say data lay kar save krwa rhy variables me
                  //parse methods convert String to dedicated datatype 
                  int id = Integer.parseInt(data[0]);  
                  LocalDate date = LocalDate.parse(data[1]);
                  String category = data[2];
                  double amount = Double.parseDouble(data[3]);
                  int quantity = Integer.parseInt(data[4]);
                  String description = data[5];
                  
                  //expense ka obj bana kr ArrayList me save krwa do
                  Expense newExpense = new Expense(date, category, amount, quantity, description);
                  newExpense.setId(id);
                  expenses.add(newExpense);
                 
                } catch (Exception e) {
                    
                    System.out.println("Skipping invalid line: " + line);
                }
            }
            
        } catch (IOException e) {
            
             System.out.println("Error loading expenses from file: " + e.getMessage());
             
            }
       
            return expenses;
    }


    // Method to append a single expense to the file
    public static void appendExpenseToFile(Expense expense) {
        
        FileUtil.createFileIfNotExists();
        
        //BufferedWriter ka object bana kar file me save krwao 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(expense.getId() + "," +
                         expense.getDate() + "," +
                         expense.getCategory() + "," +
                         expense.getAmount() + "," +
                         expense.getQuantity() + "," +
                         expense.getDescription());
            writer.newLine();
        } catch (IOException e) {
            
           System.out.println("Error appending expense to file: " + e.getMessage());

        }
    }
    
}
