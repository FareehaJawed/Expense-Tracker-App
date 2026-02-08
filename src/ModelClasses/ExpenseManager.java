
package ModelClasses;

import java.util.*;

public class ExpenseManager {
    
    private List<Expense> expenses;  //List to store expenses
    
    public ExpenseManager() {
        
        this.expenses = loadExpenses();  //object create hotay hi expenses load hojaye ge
    }
    
    private List<Expense> loadExpenses() {
         
        return ExpenseFileManager.loadExpensesFromFile();  //file say load karay ga
        
    }
     
    public void addExpense(Expense expense) {
        
        expenses.add(expense);
        
        ExpenseFileManager.appendExpenseToFile(expense);  // file me add kar dega
    } 
    
    public List<Expense> getAllExpenses() {
          
        return expenses;
    }
      
    private Expense getExpenseById(int id) {
        
        for (Expense expense : expenses) {
        
            if (expense.getId() == id) {
            
             return expense;  
            }
        }
            return null;  
    }  
    
    public boolean deleteExpense(int id) {
        
        Expense expenseToRemove = getExpenseById(id);
        
        if (expenseToRemove != null) {
            
            expenses.remove(expenseToRemove);
            
            reSaveExpenses();  // Re-save all expenses after deletion
            
            return true;
        }
        
        return false;
    }
    
    private void reSaveExpenses() {
         
        ExpenseFileManager.saveExpensesToFile(expenses);
        
    }
     
    public double getTotalExpenses() {
        
     double total = 0.0;
    
        for (Expense expense : expenses) {
        
            total += expense.getAmount();
        }
        
        return total;
    }
    
    public List<Expense> getExpensesByCategory(String category) {
        
     List<Expense> filteredExpenses = new ArrayList<>(); //nayi array list sirf filtered category kay liye
     
            for (Expense expense : expenses) {
             
                if (expense.getCategory().equalsIgnoreCase(category)) {
                    
                     filteredExpenses.add(expense);
                }
            }
            
        return filteredExpenses;
    }

 
}
