package group4.loanmanagementsystem;

import java.io.FileWriter;
import java.util.ArrayList;

public class Admin extends User {

    public static void saveAllAdmins(ArrayList<Admin> admins) {
        
        for (Admin a : admins) {
            String[] data = {a.username, a.password, a.accountNumber, a.firstName, 
                a.middleName, a.lastName, a.name, a.email, a.contactNumber};
            
            try {
                FileWriter f = new FileWriter(String.format(
                    "./src/main/user_data/admins/%s.txt", a.accountNumber));
                f.write(String.join(";", data) + "\n"); 
                f.close();
            }
            catch (java.io.IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public Admin(String[] data) {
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
    
    @Override
    public String getAccountTypeInWords() {
        return "Admin";
    }
    
    @Override
    public String getFormattedPassword() {
        return password.replaceAll(".", "*");
    }
}
