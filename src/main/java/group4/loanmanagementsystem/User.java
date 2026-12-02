package group4.loanmanagementsystem;

/*
 * Abstract User class containing the basic attributes and methods of the program's
 * users. Inherited by Admin and Client
*/
public abstract class User {
    
    static int ADMIN = 0;
    static int CLIENT = 1;
    
    String username;
    String password;
    String accountNumber;
    
    String name;
    String firstName;
    String middleName;
    String lastName;
    
    String email;
    String contactNumber;

    public abstract String getAccountTypeInWords();
    public abstract String getFormattedPassword();
}    
