package group4.loanmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/*
 * This program contains the main method, event handling and status tracking 
 * for all users as the program runs
*/
public class Main extends Window implements MouseListener, ItemListener {
    
    ArrayList<Admin> admins = new ArrayList();
    ArrayList<Client> clients = new ArrayList();
    Object currentUser;         // Refers to the current user in the program
    int userMode = User.ADMIN;
    Client selectedClient;
    Application selectedApp;
    Loan selectedLoan;
    JPanel activePage;          // Refers to the current displayed page in the program
    
    public Main() {
        
        loadAllClients(clients);
        loadAllAdmins(admins);
        
        initWindow();           // Initialize components
        
        windowPanel.setDividerSize(150);
        windowPanel.setPreferredSize(new Dimension(640, 480));
        
        add(loginPagePanel);    // Start the program in the login page
        
        pack();
    }
    
    // This function is called to instantiate the menu whether on admin or client
    // mode when login is successful
    private void initMenu() {
        
        menuSidePanel.removeAll();
        menuSidePanel.add(programNameLabel);
        
        if (userMode == User.ADMIN) {
            menuSidePanel.add(applicationPageToggleButton);
            menuSidePanel.add(searchPageToggleButton);
            activePage = applicationAdminPagePanel;
        }
        if (userMode == User.CLIENT) {
            menuSidePanel.add(applicationPageToggleButton);
            menuSidePanel.add(statusPageToggleButton);
            menuSidePanel.add(paymentPageToggleButton);
            menuSidePanel.add(repaymentPageToggleButton);
            menuSidePanel.add(reportPageToggleButton);
            activePage = applicationClientPagePanel;
        }
        menuSidePanel.add(aboutPageToggleButton);
        menuSidePanel.add(logoutButton);
        remove(loginPagePanel);         // Remove login window
        add(windowPanel);               // Add menu window
        
        updateMenu();
    }
    
    // This function is called to update the menu panel to the current
    // active page
    private void updateMenu() {
        
        windowPanel.removeAll();
        
        windowPanel.setLeftComponent(menuSidePanel);
        windowPanel.setRightComponent(activePage);
        windowPanel.setDividerLocation(150);
        
        revalidate();
        repaint(); 
    }
    
    // Load all admin data stored in ./src/main/user_data/admins/
    private void loadAllAdmins(ArrayList<Admin> adminList) {
        
        String adminDataDirectory = System.getProperty("user.dir") + "/src/main/user_data/admins/";
        File dir = new File(adminDataDirectory);
        File[] directoryListing = dir.listFiles();
        
        if (directoryListing != null) {
            for (File dataFile : directoryListing) {
                try {
                    java.io.BufferedReader f = new java.io.BufferedReader(new 
                        java.io.FileReader(dataFile));
                    
                    adminList.add(new Admin(f.readLine().split(";")));
                }
                catch (java.io.FileNotFoundException e) {

                }
                catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    // Load all client data stored in ./src/main/user_data/clients/
    private void loadAllClients(ArrayList<Client> clientList) {
        String clientDataDirectory = System.getProperty("user.dir") + "/src/main/user_data/clients/";
        File dir = new File(clientDataDirectory);
        File[] directoryListing = dir.listFiles();
        
        if (directoryListing != null) {
            for (File dataFile : directoryListing) {
                ArrayList<String> buffer = new ArrayList();
                
                try {
                    java.io.BufferedReader f = new java.io.BufferedReader(new 
                        java.io.FileReader(dataFile));
                    String line;
                    
                    // Read file until EOF
                    while ((line=f.readLine()) != null) {
                        buffer.add(line);
                    }
                    
                    // Load client personal information
                    Client importedClient = new Client(buffer.get(0).split(";"));
                    
                    // Check if user has existing applications, loans, or transactions
                    // and loads them accordingly
                    if (!(buffer.get(1).isEmpty())) {
                        importedClient.loadApplicationsFromFile();
                    }
                    if (!(buffer.get(2).isEmpty())) {
                        importedClient.loadLoansFromFile();
                    }
                    if (!(buffer.get(3).isEmpty())) {
                        importedClient.loadTransactionsFromFile();
                    }
                    clientList.add(importedClient);
                }
                catch (java.io.FileNotFoundException e) {
                    e.printStackTrace();
                }
                catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}
    
    @Override
    public void mouseExited(MouseEvent e) {}

    /*
     * 
     * EVENT HANDLING
     * 
    */
    @Override
    public void mouseClicked(MouseEvent e) {
        /*
         * Login user
        */
        if (e.getSource() == loginButton) {
            String usernameInput = usernameField.getText();
            String passwordInput = new String(passwordField.getPassword());

            Helpers.clearAllFields(loginContentPanel);

            for (Admin user : admins) {
                if (user.username.equals(usernameInput) && user.password.equals(passwordInput)) {
                    currentUser = user;
                    userMode = User.ADMIN;
                    JOptionPane.showMessageDialog(null, "Login successful");
                    initMenu();
                    return;
                }
            }

            for (Client user : clients) {
                if (user.username.equals(usernameInput) && user.password.equals(passwordInput)) {
                    currentUser = user;
                    userMode = User.CLIENT;
                    JOptionPane.showMessageDialog(null, "Login successful");
                    initMenu();
                    return;
                }
            }

            JOptionPane.showMessageDialog(null, "Incorrect username or password");
        }
        
        /*
         * User registration page
         */
        if (e.getSource() == registerButton) {
            String[] option = {"Admin", "Client"};
            int confirmation = JOptionPane.showOptionDialog(null, 
                "I'm registering an account as:", "Register",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, option, null);
                    
            if (confirmation == 0) {
                userMode = User.ADMIN;
            }
            else if (confirmation == 1) {
                userMode = User.CLIENT;
            }

            loginPagePanel.remove(loginContentPanel);
            loginPagePanel.add(registerContentPanel);

            revalidate();
            repaint();
        }
        if (e.getSource() == backToLoginButton) {
            Helpers.clearAllFields(registerContentPanel);
            loginPagePanel.remove(registerContentPanel);
            loginPagePanel.add(loginContentPanel);

            revalidate();
            repaint();
        }
        
        /*
         * Register user (admin or client)
        */
        if (e.getSource() == registerSubmitButton) {

            // Cancel account creation if any field is empty
            if (Helpers.checkForEmptyFields(registerContentPanel)) {
                return;
            }

            /*
             * Checks if both password fields are the same. If not, the program
             * notifies the user about the error and does not proceed with account
             * creation
             */
            String pass1 = new String(regPasswordField.getPassword());
            String pass2 = new String(confirmPassField.getPassword());
            if (pass1.equals(pass2) == false) {
                JOptionPane.showMessageDialog(null, "Passwords do not match");
                return;
            }
            
            String newAccountNumber = Helpers.generateID(6);
            boolean isUnique = true;
            
            // Check for duplicate ID
            do {
                newAccountNumber = Helpers.generateID(6);
                
                for (Admin a : admins) {
                    if (newAccountNumber.equals(a.accountNumber)) {
                        isUnique = false;
                    }
                }
                
                for (Client c : clients) {
                    if (newAccountNumber.equals(c.accountNumber)) {
                        isUnique = false;
                    }
                }
            } while (isUnique == false);

            String[] data = {regUsernameField.getText(), pass1, newAccountNumber, 
                firstNameField.getText(), middleNameField.getText(),
                lastNameField.getText(), String.format("%s %s %s",
                        firstNameField.getText(), middleNameField.getText(), 
                        lastNameField.getText()),
                emailField.getText(), contactNumField.getText()
                };

            JLabel msg = new JLabel(String.format(
                """
                <html>
                  <p>Please confirm your details:</p>
                  <p>Username: %s</p>
                  <p>Password: %s</p>
                  <p>First name: %s</p>
                  <p>Middle name: %s</p>
                  <p>Last name: %s</p>
                  <p>Email: %s</p>
                  <p>Contact Number: %s</p>
                  <p>Account Number: %s</p>
                </html>
                """,
                data[0], data[1].replaceAll(".", "*"), data[3], data[4], data[5], data[7], data[8], data[2]
            ));

            int confirmation = JOptionPane.showConfirmDialog(null, msg, "Register", 
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null);

            if (confirmation == 0) {
                if (userMode == User.ADMIN) {
                    Admin newAdmin = new Admin(data);
                    admins.add(newAdmin);
                    Admin.saveAllAdmins(admins);
                }
                else {
                    Client newClient = new Client(data);
                    clients.add(newClient);
                    Client.saveAllClients(clients);
                }  

                JOptionPane.showMessageDialog(null, "Account successfully created");

                Helpers.clearAllFields(registerContentPanel);
                loginPagePanel.remove(registerContentPanel);
                loginPagePanel.add(loginContentPanel);

                revalidate();
                repaint();
            }
        }
        
        // Submit application
        if (e.getSource() == submitApplicationButton) {
            
            // Cancel application if any field is empty
            if (Helpers.checkForEmptyFields(formPanel) == true) {
                return;
            }
            
            // Cancel application if a document is missing
            if ((checkBox1.isSelected() == false) || (checkBox2.isSelected() == false) || 
                    (checkBox3.isSelected() == false)) {
                JOptionPane.showMessageDialog(null, 
                    "Please submit all necessary documents", 
                    "Lacking documents", JOptionPane.PLAIN_MESSAGE, null);
                return;
            }
            
            String[] applicationData = new String[10];  // Create a String array with 9 elements
            applicationData[0] = unitNumberField.getText();
            applicationData[1] = streetAddressField.getText();
            applicationData[2] = cityField.getText(); 
            applicationData[3] = stateProvinceField.getText();
            applicationData[4] = postalCodeField.getText();
            applicationData[5] = loanableAmountField.getText();
            applicationData[6] = bankField.getText();
            applicationData[7] = bankAccountNumberField.getText();
            applicationData[8] = "0";                   // Status
            applicationData[9] = Helpers.generateID(8);

            Application newApp = new Application(applicationData);
            ((Client)currentUser).applications.add(newApp);
            ((Client)currentUser).saveData();
            
            JOptionPane.showMessageDialog(null, 
                    "Application Successful: Your application ID is " + newApp.id, 
                    "Success", JOptionPane.PLAIN_MESSAGE, null);
            
            // Clear all text fields upon successful submission
            Helpers.clearAllFields(formPanel);
            
            // Untick all checkboxes
            checkBox1.setSelected(false);
            checkBox2.setSelected(false);
            checkBox3.setSelected(false);
        }
        
        /*
         * Logout current user
         */
        if (e.getSource() == logoutButton) {
            int confirmation = JOptionPane.showConfirmDialog(null, "Confirm logout?", "Logout", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null);
        
            // Logout confirmed
            if (confirmation == 0) {
                currentUser = null;

                // Go back to login page
                remove(windowPanel);
                add(loginPagePanel);
                
                // Clear all loaded users in the program
                clients = new ArrayList();
                admins = new ArrayList();
                
                // Load all users back into the program
                loadAllClients(clients);
                loadAllAdmins(admins);

                revalidate();
                repaint();
            }
        }
        
        /* 
         * Display user details based on account number
         */
        if (e.getSource() == searchUserButton) {
            
            selectedClient = null;
            
            // Cancel search if search field is empty
            if (Helpers.checkForEmptyFields(searchPagePadding)) {
                return;
            }
            
            for (Client c : clients) {
                if (searchUserField.getText().equals(c.accountNumber)) {
                    selectedClient = c;
                }
            }
            
            // User not found
            if (selectedClient == null) {
                JOptionPane.showMessageDialog(null, "User not found");
            }
            
            JLabel msg = new JLabel(String.format(
                """
                <html>
                  <p>Username: %s</p>
                  <p>Account Number: %s</p>
                  <p>First name: %s</p>
                  <p>Middle name: %s</p>
                  <p>Last name: %s</p>
                  <p>Email: %s</p>
                  <p>Contact Number: %s</p>
                </html>
                """,
                selectedClient.username, selectedClient.accountNumber, selectedClient.firstName, 
                selectedClient.middleName, selectedClient.lastName, selectedClient.email, 
                selectedClient.contactNumber
            ));

            JOptionPane.showMessageDialog(null, msg, "User details", JOptionPane.PLAIN_MESSAGE, null);
        }
        
        /*
         * Display application status
         */
        if (e.getSource() == statusPageButton) {
            selectedApp = null;
            
            // Search through all applications of the current client in the system
            for (Application app : ((Client)currentUser).applications) {
                if (statusPageField.getText().equals(app.id)) {
                    selectedApp = app;
                    if (selectedApp.status == Application.APPROVED) {
                        JOptionPane.showMessageDialog(null, 
                                "Application approved. Your loan ID is: " + selectedApp.id);
                    }
                    else if (selectedApp.status == Application.DENIED) {
                        JOptionPane.showMessageDialog(null, "Application denied");
                    }
                    else if (selectedApp.status == Application.PENDING) {
                        JOptionPane.showMessageDialog(null, "Application still pending approval");
                    }
                }
            }
            
            // Not found
            if (selectedApp == null) {
                JOptionPane.showMessageDialog(null, "Application not found");
            }
        }
        
        /*
         * Search loan application for approval
         */
        if (e.getSource() == searchApplicationButton) {
            
            selectedApp = null;
            selectedClient = null;
            
            // Search through all clients
            for (Client c : clients) {
                for (Application app : c.applications) {
                    if (searchApplicationField.getText().equals(app.id)) {    
                        selectedApp = app;
                        selectedClient = c;
                    }
                }
            }
            
            if (selectedApp == null) {
                JOptionPane.showMessageDialog(null, "Application not found");
                return;
            }
            else if (selectedApp.status == Application.APPROVED) {
                JOptionPane.showMessageDialog(null, "Application already approved");
                return;
            }
            else if (selectedApp.status == Application.DENIED) {
                JOptionPane.showMessageDialog(null, "Application already denied");
                return;
            }
            
            JLabel msg = new JLabel(String.format(
                """
                <html>
                  <p>Name: %s</p>
                  <p>Account Number: %s</p>
                  <p>Application ID: %s</p>
                  <p>Contact Information</p>
                  <p>Email: %s</p>
                  <p>Contact number: %s</p>
                  <p>Address: %s</p>
                  <p>Loan Information</p>
                  <p>Loanable Amount: %.2f</p>
                  <p>Bank: %s</p>
                  <p>Bank Account Number: %s</p>
                  <p>Documents</p>
                  <p>Valid ID</p>
                  <p>Valid ID of Guardian</p>
                  <p>Proof of Enrollment</p>
                </html>
                """,
                selectedClient.name, selectedClient.accountNumber, selectedApp.id, 
                selectedClient.email, selectedClient.contactNumber, selectedApp.unitNumber 
                        + " " + selectedApp.streetAddress 
                        + " " + selectedApp.city 
                        + " " + selectedApp.stateProvince
                        + " " + selectedApp.postalCode, Double.parseDouble(selectedApp.loanableAmount), 
                selectedApp.bank, selectedApp.bankAccountNumber));

            String[] option = {"Approve", "Reject"};
            
            int confirmation = JOptionPane.showOptionDialog(null, 
                msg, "Application Approval",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, option, null);

            // Automatically create a loan instance upon approval of application.
            // Application and Loan share the same ID
            if (confirmation == 0) {
                selectedApp.status = Application.APPROVED;
                Loan newLoan = new Loan(Double.parseDouble(selectedApp.loanableAmount), selectedApp.id);
                selectedClient.loans.add(newLoan);
                // Save client data to .txt file
                selectedClient.saveData();
                JOptionPane.showMessageDialog(null, "Loan approved");
            }
            else if (confirmation == 1) {
                selectedApp.status = Application.DENIED;
                JOptionPane.showMessageDialog(null, "Loan denied");
            }
            
            // Update all client data
            Client.saveAllClients(clients);
        }
        
        /*
         * Payment page button. Recalculates and updates loan balance, and
         * generates a receipt.
         */
        if (e.getSource() == paymentButton) {
            selectedLoan = null;
            
            // Cancel payment if any field is empty
            if (Helpers.checkForEmptyFields(paymentPagePaddingPanel)) {
                return;
            }
            
            // Convert string to double
            double amountToPay = Double.parseDouble(amountField.getText());
            
            // Cancel payment if amount is negative
            if (amountToPay < 0) {
                JOptionPane.showMessageDialog(null, "Enter a valid transaction amount");
                return;
            }
            
            // Search for loan
            for (Loan l : ((Client)currentUser).loans) {
                System.out.println(loanIDField.getText() + "\t" + l.id);
                if (loanIDField.getText().equals(l.id)) {    
                    selectedLoan = l;
                }
            }
            
            // Not found
            if (selectedLoan == null) {
                JOptionPane.showMessageDialog(null, "Loan not found");
                return;
            }
            
            // Recalculate balance
            selectedLoan.deductBalance(amountToPay);
            
            // Create new receipt
            Transaction newTrans = new Transaction(loanIDField.getText(), Double.parseDouble(amountField.getText()));
            ((Client)currentUser).transactions.add(newTrans);
            
            String msg = String.format(
                    """
                    Payment successful. 
                    Here is your receipt:
                    Date and Time: %s
                    Loan ID: %s
                    Amount: %.2f
                    Reference Number: %s
                    """, 
                    Helpers.getFormattedDateTime(newTrans.dateAndTime), 
                    newTrans.loanID, newTrans.amount, newTrans.refID);
            JOptionPane.showMessageDialog(null, msg);
            
            // Save user data to .txt file
            ((Client)currentUser).saveData();
        }
        
        /*
         * Repayment button. Updates and displays loan schedule and penalties
        */
        if (e.getSource() == repaymentButton) {
            selectedLoan = null;
            
            // Search for loan
            for (Loan l : ((Client)currentUser).loans) {
                if (repaymentField.getText().equals(l.id)) {    
                    selectedLoan = l;
                }
            }
            
            if (selectedLoan == null) {
                JOptionPane.showMessageDialog(null, "Loan not found");
                return;
            }
            
            // Update loan for overdue payments and apply penalties
            selectedLoan.update();
            
            String msg = String.format(
                """
                MONTH       INSTALLMENT     PAYMENT     BALANCE     STATUS
                """);
            
            for (var p : selectedLoan.paymentPeriods) {
                msg += String.format("%s            %.2f            %.2f        %.2f            %s\n",
                    p.deadline.toString(), p.installment,
                    p.payment, p.balance, p.getStatus());
            }
            
            JOptionPane.showMessageDialog(null, msg);
        }
        
        /* 
         * Report button. Displays transaction history
         */
        if (e.getSource() == reportButton) {
            String msg = String.format(
                """
                DATE AND TIME           LOAN ID             AMOUNT     REFERENCE NUMBER
                """);
            int counter = 0;
            for (var t : ((Client) currentUser).transactions) {
                if (counter == 20) {
                    break;
                }
                msg += String.format("%s    %s            %.2f        %s\n",
                    Helpers.getFormattedDateTime(t.dateAndTime), t.loanID, t.amount, t.refID);
                counter++;
            }
            JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    /*
     * Event handling on menu display page
    */
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == applicationPageToggleButton) {
            if (userMode == User.ADMIN) {
                activePage = applicationAdminPagePanel;
            }
            else if (userMode == User.CLIENT) {
                activePage = applicationClientPagePanel;
            }
            updateMenu();
        }
        if (e.getSource() == paymentPageToggleButton) {
            activePage = paymentPagePanel;
            updateMenu();
        }
        if (e.getSource() == statusPageToggleButton) {
            activePage = statusPagePanel;
            updateMenu();
        }
        if (e.getSource() == searchPageToggleButton) {
            activePage = searchPagePanel;
            updateMenu();
        }
        if (e.getSource() == repaymentPageToggleButton) {
            activePage = repaymentPagePanel;
            updateMenu();
        }
        if (e.getSource() == reportPageToggleButton) {
            activePage = reportPagePanel;
            updateMenu();
        }
        if (e.getSource() == aboutPageToggleButton) {
            activePage = aboutPagePanel;
            updateMenu();
        }
    }
    
    public static void main(String[] args) {
        new Main().setVisible(true);
    }
}