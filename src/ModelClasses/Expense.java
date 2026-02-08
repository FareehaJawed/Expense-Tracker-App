
package ModelClasses;

import java.time.LocalDate;

public class Expense {
    
    public static int counter=1;
    private  int id=1;
    private LocalDate date;
    private String category;
    private double amount;
    private int quantity;  
    private String description;
      
    public Expense(LocalDate date, String category, double amount, int quantity, String description){
          
        this.id=counter++;
        this.date=date;
        this.category=category;
        this.amount=amount;
        this.quantity=quantity;
        this.description=description;
    }
      
    public int getId() {
        return id;
        
    }
       
    public void setId(int id){
        this.id=id;
           
    }

    public LocalDate getDate() {
      return date;
          
    }

    public void setDate(LocalDate date) {
      this.date = date;
        
    }

    public String getCategory() {
        return category;
        
    }

    public void setCategory(String category) {
        this.category = category;
        
    }

    public double getAmount() {
        return amount;
        
    }

    public void setAmount(double amount) {
        
        if (amount < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
            
        }
        
        this.amount = amount;
    }

    public int getQuantity() {
        return quantity;
        
    }

    public void setQuantity(int quantity) {
        
        if (quantity < 0){
            throw new IllegalArgumentException("Quantity cannot be negative");
            
        }
         
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
        
    }

    public void setDescription(String description) {
        this.description = description;
        
    }
    
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", date=" + date +
                ", category='" + category + '\'' +
                ", amount=" + amount +
                ", quantity=" + quantity +
                ", description='" + description + '\'' +
                '}';
    }
    
}
