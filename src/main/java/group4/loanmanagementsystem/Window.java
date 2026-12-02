package group4.loanmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/*
 * This program contains all the Swing components and customizations. This class
 * is inherited by Main.java to initialize the GUI
*/
public class Window extends JFrame implements MouseListener, ItemListener {
    
    // Constants
    final Font TITLEFONT = new Font("Segoe UI", 1, 14);
    final CardLayout PAGECARDLAYOUT = new CardLayout(20, 20);
    final Color BACKGROUNDCOLOR = new Color(204, 204, 204);
    final Dimension PAGEDIMENSION = new Dimension(510, 480);
    final Dimension SEARCHFIELDDIM = new Dimension(200, 30);

    // Menu Side Bar Components
    JPanel menuSidePanel = new JPanel();
    JLabel programNameLabel = new JLabel();
    JToggleButton applicationPageToggleButton = new JToggleButton();
    JToggleButton paymentPageToggleButton = new JToggleButton();
    JToggleButton repaymentPageToggleButton = new JToggleButton();
    JToggleButton searchPageToggleButton = new JToggleButton();
    JToggleButton statusPageToggleButton = new JToggleButton();
    JToggleButton reportPageToggleButton = new JToggleButton();
    JToggleButton aboutPageToggleButton = new JToggleButton();
    ButtonGroup menuButtonGroup = new ButtonGroup();

    // Page JPanels
    JPanel loginPagePanel = new JPanelBackground();
    JPanel aboutPagePanel = new JPanelBackground();
    JPanel applicationAdminPagePanel = new JPanelBackground();
    JPanel applicationClientPagePanel = new JPanelBackground();
    JPanel repaymentPagePanel = new JPanelBackground();
    JPanel paymentPagePanel = new JPanelBackground();
    JPanel statusPagePanel = new JPanelBackground();
    JPanel searchPagePanel = new JPanelBackground();
    JPanel reportPagePanel = new JPanelBackground();
    
    // Login Page Components
    JLabel companyNameLabel = new JLabel();
    JButton loginButton = new JButton();
    JPanel loginContentPanel = new JPanel();
    JLabel loginUsernameLabel = new JLabel();
    JButton logoutButton = new JButton();
    JTextField middleNameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JLabel passwordLabel = new JLabel();
    JLabel regConfirmPassLabel = new JLabel();
    JLabel regContactNumLabel = new JLabel();
    JLabel regEmailLabel = new JLabel();
    JLabel regFirstNameLabel = new JLabel();
    JLabel regLastNameLabel = new JLabel();
    JLabel regMiddleNameLabel = new JLabel();
    JPasswordField regPasswordField = new JPasswordField();
    JLabel regPasswordLabel = new JLabel();
    JTextField regUsernameField = new JTextField();
    JLabel regUsernameLabel = new JLabel();
    JButton registerButton = new JButton();
    JPanel registerContentPanel = new JPanel();
    JButton registerSubmitButton = new JButton();
    JLabel registrationLabel = new JLabel();
    JPasswordField confirmPassField = new JPasswordField();
    JButton backToLoginButton = new JButton();
    JTextField usernameField = new JTextField();
    JTextField contactNumField = new JTextField();
    JTextField emailField = new JTextField();
    JTextField firstNameField = new JTextField();
    JTextField lastNameField = new JTextField();
    
    // Client Application Page Component
    JPanel applicationClientContentPanel = new JPanel();
    JLabel applyForALoanLabel = new JLabel();
    JLabel contactInformationLabel = new JLabel();
    JLabel loanInformationLabel = new JLabel();
    JLabel unitNumberLabel = new JLabel();
    JLabel streetAddressLabel = new JLabel();
    JLabel cityLabel = new JLabel();
    JLabel stateProvinceLabel = new JLabel();
    JLabel postalCodeLabel = new JLabel();
    JLabel loanableAmountLabel = new JLabel();
    JLabel bankLabel = new JLabel();
    JLabel bankAccountNumberLabel = new JLabel();
    JTextField unitNumberField = new JTextField();
    JTextField streetAddressField = new JTextField();
    JTextField cityField = new JTextField();
    JTextField stateProvinceField = new JTextField();
    JTextField postalCodeField = new JTextField();
    JTextField loanableAmountField = new JTextField();
    JTextField bankField = new JTextField();
    JTextField bankAccountNumberField = new JTextField();
    JButton submitApplicationButton = new JButton();
    JLabel documentLabel = new JLabel();
    JCheckBox checkBox1 = new JCheckBox();
    JCheckBox checkBox3 = new JCheckBox();
    JCheckBox checkBox2 = new JCheckBox();
    
    JPanel formPanel = new JPanel();
    
    // Admin Application Page Components
    JPanel applicationAdminPagePadding = new JPanel();
    JTextField searchApplicationField = new JTextField();
    JButton searchApplicationButton = new JButton();
    
    // Search Page Components
    JPanel searchPagePadding = new JPanel();
    JButton searchUserButton = new JButton();
    JTextField searchUserField = new JTextField();
    
    // Payment Page Components
    JPanel paymentPagePaddingPanel = new JPanel();
    JButton paymentButton = new JButton();
    JLabel payLoanLabel = new JLabel();
    JLabel loanIDLabel = new JLabel();
    JLabel amountLabel = new JLabel();
    JTextField loanIDField = new JTextField();
    JTextField amountField = new JTextField();

    // Repayment Page Components
    JPanel repaymentPagePadding = new JPanel();
    JTextField repaymentField = new JTextField();
    JButton repaymentButton = new JButton();
    
    // Report Page Components
    JButton reportButton = new JButton();
    JPanel reportPagePadding = new JPanel();
    
    // Status Page Components
    JPanel statusPagePadding = new JPanel();
    JTextField statusPageField = new JTextField();
    JButton statusPageButton = new JButton();
    
    // About Page Components
    JPanel aboutPagePadding = new JPanel();
    JLabel aboutLabel = new JLabel();
    
    JSplitPane windowPanel = new JSplitPane();      // Main window JPanel
    
    private void initLoginPage() {
        Dimension fieldSize = new Dimension(150, 24);
        Dimension labelSize = new Dimension(150, 16);
        
        loginPagePanel.setPreferredSize(new Dimension(640, 480));
        loginPagePanel.setLayout(new CardLayout(150, 60));

        companyNameLabel.setFont(new Font("Segoe UI", 1, 28)); 
        companyNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        companyNameLabel.setText(String.format("<html><body style=\"text-align:center;\">"
            + "%s</body></html>", "LearnLend"));
        companyNameLabel.setPreferredSize(new Dimension(200, 150));

        loginUsernameLabel.setText("Username");
        loginUsernameLabel.setPreferredSize(labelSize);
        
        usernameField.setPreferredSize(fieldSize);

        passwordLabel.setText("Password");
        passwordLabel.setPreferredSize(labelSize);

        passwordField.setPreferredSize(fieldSize);

        loginButton.setBackground(Color.WHITE);
        loginButton.setText("Login");
        loginButton.addMouseListener(this);

        registerButton.setBackground(Color.WHITE);
        registerButton.setText("Register");
        registerButton.addMouseListener(this);
        
        loginContentPanel.setBackground(Color.WHITE);
        loginContentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        loginContentPanel.add(companyNameLabel);
        loginContentPanel.add(loginUsernameLabel);
        loginContentPanel.add(usernameField);
        loginContentPanel.add(passwordLabel);
        loginContentPanel.add(passwordField);
        loginContentPanel.add(loginButton);
        loginContentPanel.add(registerButton);

        backToLoginButton.setBackground(Color.WHITE);
        backToLoginButton.setText("<- Back to login page");
        backToLoginButton.addMouseListener(this);
       
        registrationLabel.setText("Register an account");
        registrationLabel.setHorizontalAlignment(SwingConstants.CENTER);
        registrationLabel.setPreferredSize(new Dimension(200, 16));
       
        regFirstNameLabel.setText("First name");
        regFirstNameLabel.setPreferredSize(labelSize);

        firstNameField.setPreferredSize(fieldSize);
        
        regMiddleNameLabel.setText("Middle name");
        regMiddleNameLabel.setPreferredSize(labelSize);
        
        middleNameField.setPreferredSize(fieldSize);
        
        regLastNameLabel.setText("Last name");
        regLastNameLabel.setPreferredSize(labelSize);
        
        lastNameField.setPreferredSize(fieldSize);
        
        regEmailLabel.setText("Email address");
        regEmailLabel.setPreferredSize(labelSize);
        
        emailField.setPreferredSize(fieldSize);
        
        regContactNumLabel.setText("Contact Number");
        regContactNumLabel.setPreferredSize(labelSize);

        contactNumField.setPreferredSize(fieldSize);
        
        regUsernameLabel.setText("Username");
        regUsernameLabel.setPreferredSize(labelSize);
        
        regUsernameField.setPreferredSize(fieldSize);
        
        regPasswordLabel.setText("Password");
        regPasswordLabel.setPreferredSize(labelSize);
        
        regPasswordField.setPreferredSize(fieldSize);
        
        regConfirmPassLabel.setText("Confirm password");
        regConfirmPassLabel.setPreferredSize(labelSize);
        
        confirmPassField.setPreferredSize(fieldSize);

        registerSubmitButton.setBackground(Color.WHITE);
        registerSubmitButton.setText("Submit");
        registerSubmitButton.addMouseListener(this);
        
        registerContentPanel.setBackground(Color.WHITE);
        registerContentPanel.setPreferredSize(new Dimension(200, 330));
        registerContentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        registerContentPanel.add(backToLoginButton);
        registerContentPanel.add(registrationLabel);
        registerContentPanel.add(regFirstNameLabel);
        registerContentPanel.add(firstNameField);
        registerContentPanel.add(regMiddleNameLabel);
        registerContentPanel.add(middleNameField);
        registerContentPanel.add(regLastNameLabel);
        registerContentPanel.add(lastNameField);
        registerContentPanel.add(regEmailLabel);
        registerContentPanel.add(emailField);
        registerContentPanel.add(regContactNumLabel);
        registerContentPanel.add(contactNumField);
        registerContentPanel.add(regUsernameLabel);
        registerContentPanel.add(regUsernameField);
        registerContentPanel.add(regPasswordLabel);
        registerContentPanel.add(regPasswordField);
        registerContentPanel.add(regConfirmPassLabel);
        registerContentPanel.add(confirmPassField);
        registerContentPanel.add(registerSubmitButton);
        
        loginPagePanel.add(loginContentPanel);
    }
    
    private void initMenuSideBar() {
        Dimension sideBarItemSize = new Dimension(new Dimension(110, 45));
        
        logoutButton.setBackground(Color.BLUE);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setText("Logout");
        logoutButton.setPreferredSize(sideBarItemSize);
        logoutButton.addMouseListener(this);

        menuSidePanel.setBackground(Color.BLUE);
        menuSidePanel.setPreferredSize(new Dimension(150, 480));

        programNameLabel.setFont(new Font("Segoe UI Black", 1, 18));
        programNameLabel.setForeground(Color.WHITE);
        programNameLabel.setHorizontalAlignment(SwingConstants.TRAILING);
        programNameLabel.setText("LearnLend");
        programNameLabel.setPreferredSize(sideBarItemSize);

        applicationPageToggleButton.setBackground(Color.BLUE);
        applicationPageToggleButton.setForeground(Color.WHITE);
        applicationPageToggleButton.setText("Application");
        applicationPageToggleButton.setPreferredSize(sideBarItemSize);
        applicationPageToggleButton.addItemListener(this);

        paymentPageToggleButton.setBackground(Color.BLUE);
        paymentPageToggleButton.setForeground(Color.WHITE);
        paymentPageToggleButton.setText("Payment");
        paymentPageToggleButton.setPreferredSize(sideBarItemSize);
        paymentPageToggleButton.addItemListener(this);

        repaymentPageToggleButton.setBackground(Color.BLUE); 
        repaymentPageToggleButton.setForeground(Color.WHITE);
        repaymentPageToggleButton.setText("Repayment");
        repaymentPageToggleButton.setPreferredSize(sideBarItemSize);
        repaymentPageToggleButton.addItemListener(this);

        searchPageToggleButton.setBackground(Color.BLUE);
        searchPageToggleButton.setForeground(Color.WHITE);
        searchPageToggleButton.setText("Search");
        searchPageToggleButton.setPreferredSize(sideBarItemSize);
        searchPageToggleButton.addItemListener(this);
        
        statusPageToggleButton.setBackground(Color.BLUE);
        statusPageToggleButton.setForeground(Color.WHITE);
        statusPageToggleButton.setText("Status");
        statusPageToggleButton.setPreferredSize(sideBarItemSize);
        statusPageToggleButton.addItemListener(this);

        repaymentPageToggleButton.setBackground(Color.BLUE);
        repaymentPageToggleButton.setForeground(Color.WHITE);
        repaymentPageToggleButton.setText("Repayment");
        repaymentPageToggleButton.setPreferredSize(sideBarItemSize);
        repaymentPageToggleButton.addItemListener(this);
        
        reportPageToggleButton.setBackground(Color.BLUE);
        reportPageToggleButton.setForeground(Color.WHITE);
        reportPageToggleButton.setText("Report");
        reportPageToggleButton.setPreferredSize(sideBarItemSize);
        reportPageToggleButton.addItemListener(this);
        
        aboutPageToggleButton.setBackground(Color.BLUE);
        aboutPageToggleButton.setForeground(Color.WHITE);
        aboutPageToggleButton.setText("About");
        aboutPageToggleButton.setPreferredSize(sideBarItemSize);
        aboutPageToggleButton.addItemListener(this);
        
        menuButtonGroup.add(applicationPageToggleButton);
        menuButtonGroup.add(paymentPageToggleButton);
        menuButtonGroup.add(searchPageToggleButton);
        menuButtonGroup.add(statusPageToggleButton);
        menuButtonGroup.add(repaymentPageToggleButton);
        menuButtonGroup.add(reportPageToggleButton);
        menuButtonGroup.add(aboutPageToggleButton);
        applicationPageToggleButton.setSelected(true);
   
    }
    
    private void initApplicationAdminPage() {
        applicationAdminPagePanel.setPreferredSize(PAGEDIMENSION);
        applicationAdminPagePanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        applicationAdminPagePadding.setOpaque(false);
                
        searchApplicationField.setPreferredSize(SEARCHFIELDDIM);
        
        searchApplicationButton.setBackground(Color.LIGHT_GRAY);
        searchApplicationButton.setFont(TITLEFONT);
        searchApplicationButton.setForeground(Color.WHITE);
        searchApplicationButton.setText("Search Application ID");
        searchApplicationButton.addMouseListener(this);

        applicationAdminPagePadding.add(searchApplicationField);
        applicationAdminPagePadding.add(searchApplicationButton);

        applicationAdminPagePanel.add(applicationAdminPagePadding);
    }
    
    private void initApplicationClientPage() {
        Dimension textFieldDim = new Dimension(180, 16);
        Dimension titleLabelDim = new Dimension(440, 24);
        Dimension labelDim = new Dimension(150, 16);
        
        applicationClientPagePanel.setPreferredSize(PAGEDIMENSION);
        applicationClientPagePanel.setLayout(PAGECARDLAYOUT);

        applicationClientContentPanel.setBackground(Color.WHITE);
        applicationClientContentPanel.setPreferredSize(new Dimension(0, 0));
        applicationClientContentPanel.setLayout(new FlowLayout(FlowLayout.LEADING));

        applyForALoanLabel.setFont(TITLEFONT); 
        applyForALoanLabel.setForeground(Color.BLACK);
        applyForALoanLabel.setText("Apply for a loan");

        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(450, 330));
        formPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        contactInformationLabel.setFont(TITLEFONT); 
        contactInformationLabel.setForeground(Color.BLACK);
        contactInformationLabel.setText("Contact Information");
        contactInformationLabel.setPreferredSize(titleLabelDim);

        unitNumberLabel.setText("Unit number");
        unitNumberLabel.setPreferredSize(labelDim);

        unitNumberField.setPreferredSize(textFieldDim);

        streetAddressLabel.setText("Street Address");
        streetAddressLabel.setPreferredSize(labelDim);

        streetAddressField.setPreferredSize(textFieldDim);

        cityLabel.setText("City");
        cityLabel.setPreferredSize(labelDim);

        cityField.setPreferredSize(textFieldDim);

        stateProvinceLabel.setText("State/Province");
        stateProvinceLabel.setPreferredSize(labelDim);

        stateProvinceField.setPreferredSize(textFieldDim);
        
        postalCodeLabel.setText("Postal Code");
        postalCodeLabel.setPreferredSize(labelDim);

        postalCodeField.setPreferredSize(textFieldDim);

        loanInformationLabel.setFont(TITLEFONT); 
        loanInformationLabel.setText("Loan Information");
        loanInformationLabel.setPreferredSize(titleLabelDim);

        loanableAmountLabel.setText("Loanable Amount");
        loanableAmountLabel.setPreferredSize(labelDim);

        loanableAmountField.setPreferredSize(textFieldDim);

        bankLabel.setText("Bank");
        bankLabel.setPreferredSize(labelDim);

        bankField.setPreferredSize(textFieldDim);

        bankAccountNumberLabel.setText("Bank Account Number");
        bankAccountNumberLabel.setPreferredSize(labelDim);
        
        bankAccountNumberField.setPreferredSize(textFieldDim);
        
        documentLabel.setText("Documents");
        documentLabel.setFont(TITLEFONT);
        documentLabel.setPreferredSize(new Dimension(300, 16));
    
        checkBox1.setText("Valid ID");
        checkBox1.setPreferredSize(labelDim);
        checkBox1.setBackground(Color.WHITE);
        
        checkBox2.setText("Proof of Enrollment");
        checkBox2.setPreferredSize(labelDim);
        checkBox2.setBackground(Color.WHITE);
        
        checkBox3.setText("Valid ID of Guardian");
        checkBox3.setPreferredSize(labelDim);
        checkBox3.setBackground(Color.WHITE);

        formPanel.add(contactInformationLabel);
        formPanel.add(unitNumberLabel);
        formPanel.add(unitNumberField);
        formPanel.add(streetAddressLabel);
        formPanel.add(streetAddressField);
        formPanel.add(cityLabel);
        formPanel.add(cityField);
        formPanel.add(stateProvinceLabel);
        formPanel.add(stateProvinceField);
        formPanel.add(postalCodeLabel);
        formPanel.add(postalCodeField);
        formPanel.add(loanInformationLabel);
        formPanel.add(loanableAmountLabel);
        formPanel.add(loanableAmountField);
        formPanel.add(bankLabel);
        formPanel.add(bankField);
        formPanel.add(bankAccountNumberLabel);
        formPanel.add(bankAccountNumberField);
        formPanel.add(documentLabel);
        formPanel.add(checkBox1);
        formPanel.add(checkBox2);
        formPanel.add(checkBox3);

        submitApplicationButton.setBackground(BACKGROUNDCOLOR);
        submitApplicationButton.setForeground(Color.WHITE);
        submitApplicationButton.setText("Submit My Application");
        submitApplicationButton.addMouseListener(this);
        
        applicationClientContentPanel.add(applyForALoanLabel);
        applicationClientContentPanel.add(formPanel);
        applicationClientContentPanel.add(submitApplicationButton);
        applicationClientPagePanel.add(applicationClientContentPanel);
    }
    
    private void initPaymentPage() {
        paymentPagePanel.setPreferredSize(PAGEDIMENSION);
        paymentPagePanel.setLayout(new CardLayout(80, 150));

        paymentPagePaddingPanel.setBackground(Color.WHITE);
        paymentPagePaddingPanel.setPreferredSize(new Dimension(0, 0));
        paymentPagePaddingPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        payLoanLabel.setFont(new Font("Segoe UI", 1, 14)); 
        payLoanLabel.setHorizontalAlignment(SwingConstants.CENTER);
        payLoanLabel.setText("Pay Loan");
        payLoanLabel.setPreferredSize(new Dimension(200, 24));
        paymentPagePaddingPanel.add(payLoanLabel);

        loanIDLabel.setText("Loan ID");
        loanIDLabel.setPreferredSize(new Dimension(150, 16));
        paymentPagePaddingPanel.add(loanIDLabel);

        loanIDField.setPreferredSize(new Dimension(100, 20));
        paymentPagePaddingPanel.add(loanIDField);

        amountLabel.setText("Amount");
        amountLabel.setPreferredSize(new Dimension(150, 16));
        paymentPagePaddingPanel.add(amountLabel);

        amountField.setPreferredSize(new Dimension(100, 20));
        paymentPagePaddingPanel.add(amountField);
      
        paymentButton.setText("Submit");
        paymentButton.addMouseListener(this);
        paymentPagePaddingPanel.add(paymentButton);

        paymentPagePanel.add(paymentPagePaddingPanel);
    }
    
    private void initStatusPage() {
        statusPagePanel.setPreferredSize(PAGEDIMENSION);
        
        statusPagePadding.setOpaque(false);
        
        statusPageField.setPreferredSize(SEARCHFIELDDIM);
        
        statusPageButton.setBackground(Color.LIGHT_GRAY);
        statusPageButton.setFont(TITLEFONT);
        statusPageButton.setForeground(Color.WHITE);
        statusPageButton.setText("View Status");
        statusPageButton.addMouseListener(this);
        
        statusPagePadding.add(statusPageField);
        statusPagePadding.add(statusPageButton);

        statusPagePanel.add(statusPagePadding);
    }
    
    private void initSearchPage() {
        searchPagePanel.setPreferredSize(PAGEDIMENSION);
        searchPagePanel.setLayout(PAGECARDLAYOUT);

        searchPagePadding.setOpaque(false);
        
        searchUserField.setPreferredSize(SEARCHFIELDDIM);
        
        searchUserButton.setBackground(Color.LIGHT_GRAY);
        searchUserButton.setFont(TITLEFONT);
        searchUserButton.setForeground(Color.WHITE);
        searchUserButton.setText("View");
        searchUserButton.addMouseListener(this);
        
        searchPagePadding.add(searchUserField);
        searchPagePadding.add(searchUserButton);

        searchPagePanel.add(searchPagePadding);
    }
    
    private void initRepaymentPage() {
        repaymentPagePanel.setPreferredSize(PAGEDIMENSION);
        repaymentPagePanel.setLayout(new CardLayout());

        repaymentPagePadding.setOpaque(false);
        
        repaymentField.setPreferredSize(SEARCHFIELDDIM);
        
        repaymentButton.setBackground(Color.LIGHT_GRAY);
        repaymentButton.setFont(TITLEFONT);
        repaymentButton.setForeground(Color.WHITE);
        repaymentButton.setText("Search Loan ID");
        repaymentButton.addMouseListener(this);
        
        repaymentPagePadding.add(repaymentField);
        repaymentPagePadding.add(repaymentButton);

        repaymentPagePanel.add(repaymentPagePadding);
    }
    
    private void initReportPage() {
        reportPagePanel.setPreferredSize(PAGEDIMENSION);
        reportPagePanel.setLayout(new CardLayout());

        reportPagePadding.setOpaque(false);
        
        reportButton.setBackground(Color.LIGHT_GRAY);
        reportButton.setFont(TITLEFONT);
        reportButton.setForeground(Color.WHITE);
        reportButton.setText("Generate Report");
        reportButton.addMouseListener(this);

        reportPagePadding.add(reportButton);

        reportPagePanel.add(reportPagePadding);
    }
    
    private void initAboutPage() {
        aboutPagePanel.setPreferredSize(PAGEDIMENSION);
        aboutPagePanel.setLayout(new CardLayout(50, 50));
        
        aboutLabel.setText("""
            <html>
              <body style="text-align:justify">
              <h2>About</h2>
              <h3><b>Description of Program</b></h3>
                <p>
                <i>The Loaning Management System: LearnLend is a lending platform for<br>
                   students who need financial support for their academic needs. It is a<br>
                   program that ensures their loaning experience will be a lot faster<br>
                   and easier. The programmers used Java as the programming language<br>
                   and Netbeans Version 21 for the IDE (Integrated Development<br>
                   Environment). The loaning system has features like registration for<br>
                   admin and client, loan application and etc. processing among others <br>
                   which enable transparency in dealing with financial obligations by<br> 
                   students while at the same time providing real-world exposure to <br>
                   IT/CS beginners.
                </i>
                </p>
              <h3><b>Developers</b></h3>
                <p>Renz Ken Flores</p>
                <p>Geri Louise Hernia</p>
                <p>Trisha Mae Navarro</p>
                <p>Ace Daniel Panesa</p></body>
            </html>""");
        aboutLabel.setFont(new Font("Segoe UI", 1, 10));

        aboutPagePadding.add(aboutLabel);
        aboutPagePanel.add(aboutPagePadding);
    }
    
    public void initWindow() {
        initLoginPage();
        initMenuSideBar();
        initApplicationAdminPage();
        initApplicationClientPage();
        initPaymentPage();
        initSearchPage();
        initStatusPage();
        initRepaymentPage();
        initReportPage();
        initAboutPage();
        
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("LearnLend");
        setResizable(true);
        setPreferredSize(new Dimension(640, 480));
    }
    
    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}
    
    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mouseClicked(MouseEvent e) {}
    
    @Override
    public void itemStateChanged(ItemEvent e) {}
}

// Custom JPanel with jpg as its background
class JPanelBackground extends JPanel {

    private java.awt.Image backgroundImage;

    public JPanelBackground() {
        try {
            backgroundImage = javax.imageio.ImageIO.read(new java.io.File(System.getProperty("user.dir") + 
                    "/src/main/images/background.jpg"));
        }
        catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    public JPanelBackground(java.awt.Color c) {
        setBackground(c);
    }

    @Override
    public void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);

        // Draw the background image.
        g.drawImage(backgroundImage, 0, 0, this);
    }
  
}