package group4.loanmanagementsystem;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

/*
 * This program contains all the helper methods that is used by the main program
 * such as date and time, input verifier, and random ID generation
*/
public class Helpers {
    
    /* 
     * This function checks for empty JTextFields in a JPanel and highlights
     * them in red. Returns false when all fields are not empty and true when an
     * empty field exists
     */
    public static boolean checkForEmptyFields(JPanel p) {
        
        ArrayList<JTextField> textFields = new ArrayList<>();
        boolean emptyFieldExists = false;
        
        // Get all JTextField components inside JPanel and store it in an 
        // ArrayList
        for (java.awt.Component c : p.getComponents()) {
            if (c instanceof JTextField jTextField) {
                textFields.add(jTextField);
            }
        }
        
        for (JTextField txt : textFields) {
            // Highlight text field border in red to warn user of an empty field
            if (txt.getText().equals("")) {
                txt.setBorder(new javax.swing.border.LineBorder(
                        new java.awt.Color(255, 102, 102), 1, true));
                emptyFieldExists = true;
            }
            // Reset the border color to black when a text field has content
            else {
                txt.setBorder(null);
            }
        }
        
        return emptyFieldExists;        
    }
    
    public static void clearAllFields(JPanel p) {
        for (java.awt.Component c : p.getComponents()) {
            if (c instanceof JTextField jTextField) {
                jTextField.setText("");
            }
        }
    }
    
    // Returns a formatted string that contains the current date and time.
    public static String getFormattedDateTime(LocalDateTime dateTime) {
        
        /*
         * Pattern for parsing taken from official docs. Read here:
         * https://docs.oracle.com/javase/8/docs/api/java/time/format/DateTimeFormatter.html
         */
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MMMM d u");
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm:ssa");
        
        String sDate = dateTime.format(dateFormat);
        String sTime = dateTime.format(timeFormat);
        
        return sDate + " " + sTime;
        
    }
    
    // Returns a formatted string that contains the current date and time.
    public static String getFormattedDate(LocalDate date) {
        
        /*
         * Pattern for parsing taken from official docs. Read here:
         * https://docs.oracle.com/javase/8/docs/api/java/time/format/DateTimeFormatter.html
         */
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MMMM d u");
        
        String sDate = date.format(dateFormat);
        
        return sDate;
        
    }
    
    /*
     * Parse a formatted date and time string back to LocalDateTime
     */
    public static LocalDateTime parseFormattedDateTime(String formattedDateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d u hh:mm:ssa");
        
        return LocalDateTime.parse(formattedDateTime, formatter);
    }
    
    /*
     * Parse a formatted date string back to LocalDate
     */
    public static LocalDate parseFormattedDate(String formattedDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d u");
        
        return LocalDate.parse(formattedDate, formatter);
    }
    
    // Generate a string of random numbers from 0-9 of specified length
    public static String generateID(int length) {
        
        String id = "";
        Random rand = new Random();
        
        for (int i=0; i<length; i++) {
            // Add 1 random number to string
            id +=  String.valueOf(rand.nextInt(10));
        }
        
        return id;
    }
    
    // JTextField verifier to prevent empty input
    public static class EmptyVerifier extends InputVerifier {
        @Override
        public boolean verify(JComponent input) {
            return "".equals(((JTextField) input).getText());
        }
    }  
    
}

