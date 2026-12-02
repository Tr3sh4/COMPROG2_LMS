package group4.loanmanagementsystem;

import java.time.LocalDateTime;

/*
 * Transaction class contains all the data on the date and time, amount, and IDs 
 * of transactions made by the user
*/
public class Transaction {
    LocalDateTime dateAndTime;
    String loanID;
    double amount;
    String refID;
    
    // Constructor at file import
    public Transaction(String[] data) {
        dateAndTime = LocalDateTime.parse(data[0]);
        loanID = data[1];
        amount = Double.parseDouble(data[2]);
        refID = data[3];
    }
    
    // Constructor at init
    public Transaction(String loanID, double amount) {
        dateAndTime =  LocalDateTime.now();
        this.loanID = loanID;
        this.amount = amount;
        refID = Helpers.generateID(12);
    }
    
    private String[] toStringArray() {
        String[] data = {
            dateAndTime.toString(),
            loanID,
            String.valueOf(amount),
            refID,
        };
        return data;
    }
    
    @Override
    public String toString() {
        return String.join(",", toStringArray());
    }
}
