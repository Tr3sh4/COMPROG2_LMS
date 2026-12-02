package group4.loanmanagementsystem;

import java.io.*;
import java.io.FileWriter;
import java.util.ArrayList;

/*
 * The Client class contains all the client's personal data, loan applications, 
 * loans, and transactions
*/
public class Client extends User {
    
    ArrayList<Application> applications = new ArrayList();
    ArrayList<Loan> loans = new ArrayList();
    ArrayList<Transaction> transactions = new ArrayList();
    
    // Constructor on file import when user has no loans
    public Client(String[] data) {
        username = data[0];
        password = data[1];
        accountNumber = data[2];
        firstName = data[3];
        middleName = data[4];
        lastName = data[5];
        name = data[6];
        email = data[7];
        contactNumber = data[8];
    }
    
    // Constructor on file import when user has loans
    public Client(String[] data, String[] applications, String[] loans, String[] transactions) {
        username = data[0];
        password = data[1];
        accountNumber = data[2];
        firstName = data[3];
        middleName = data[4];
        lastName = data[5];
        name = data[6];
        email = data[7];
        contactNumber = data[8];
        loadApplications(applications);
        loadLoans(loans);
        loadTransactions(transactions);
    }
    
    public static void saveAllClients(ArrayList<Client> clients) {
        for (Client c : clients) {
            c.saveData();
        }
    }

    public void saveData() {
        try {
            FileWriter f = new FileWriter(String.format(
                "./src/main/user_data/clients/%s.txt", accountNumber));
            
            f.write(String.join(";", toStringArray()) + "\n");  // Write client data

            f.write(applicationsToString() + "\n");             // Write application data

            f.write(loansToString() + "\n");                    // Write loan data
            
            f.write(transactionsToString() + "\n");             // Write transaction data

            f.close();
        }
        catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    /*
     * Load only client's application data
     */
    public void loadApplicationsFromFile() {
        String[] applicationsString;
        
        try {
            BufferedReader f = new BufferedReader(new FileReader(new File(
                    String.format("./src/main/user_data/clients/%s.txt", accountNumber))));
            f.readLine();
            
            applicationsString = f.readLine().split(";");
            
            for (String s : applicationsString) {
                applications.add(new Application(s.split(",")));
            }

            f.close();
        }
        catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    /*
     * Load only client's loan data
     */
    public void loadLoansFromFile() {
        String[] loansString;
        
        try {
            BufferedReader f = new BufferedReader(new FileReader(new File(
                    String.format("./src/main/user_data/clients/%s.txt", accountNumber))));
            f.readLine();
            f.readLine();
            
            loansString = f.readLine().split(";");
            
            for (String s : loansString) {
                loans.add(new Loan(s.split(",")));
            }

            f.close();
        }
        catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    /*
     * Load only client's transaction data
     */
    public void loadTransactionsFromFile() {
        String[] transactionsString;
        
        try {
            BufferedReader f = new BufferedReader(new FileReader(new File(
                    String.format("./src/main/user_data/clients/%s.txt", accountNumber))));
            f.readLine();
            f.readLine();
            f.readLine();
            
            transactionsString = f.readLine().split(";");
            
            for (String s : transactionsString) {
                transactions.add(new Transaction(s.split(",")));
            }

            f.close();
        }
        catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    // Create Application instances from a String array of data
    private void loadApplications(String[] apps) {
        for (String s : apps) {
            applications.add(new Application(s.split(",")));
        }
    }
    
    // Create Loan instances from a String array of data
    private void loadLoans(String[] loans) {
        for (String s : loans) {
            this.loans.add(new Loan(s.split(",")));
        }
    }
    
    // Create Transaction instances from a String array of data
    private void loadTransactions(String[] transactions) {
        for (String s : transactions) {
            this.transactions.add(new Transaction(s.split(",")));
        }
    }
    
    private String applicationsToString() {
        String buffer = "";
        
        for (Application app : applications) {
            buffer += app.toString() + ";";
        }
        
        return buffer;
    }
    
    private String loansToString() {
        String buffer = "";
        
        for (Loan loan : loans) {
            buffer += loan.toString() + ";";
        }
        
        return buffer;
    }
    
    private String transactionsToString() {
        String buffer = "";
        
        for (Transaction t : transactions) {
            buffer += t.toString() + ";";
        }
        
        return buffer;
    }
    
    public String[] toStringArray() {
        return new String[] {
            username,
            password,
            accountNumber,
            firstName,
            middleName,
            lastName,
            name,
            email,
            contactNumber
        };
    }
    
    @Override
    public String getAccountTypeInWords() {
        return "Client";
    }
    
    @Override
    public String getFormattedPassword() {
        return password.replaceAll(".", "*");
    }
}
