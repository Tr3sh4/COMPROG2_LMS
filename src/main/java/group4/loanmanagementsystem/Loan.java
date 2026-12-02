package group4.loanmanagementsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;

/*
 * Loan class contains all the data on the loan principal, payment periods, penalties,
 * balance, and ID of an approved loan
 *
 * File I/O format:
 * Each loan instance delimited by ';'
 * Loan fields delimited by ','
 * Payment periods delimited by '+'
 * 
 * (e.g. 833.33,21350905,May 10 2024,May 10 2024 03:57:32AM,2024-05-10+833.33+875.0+0.0+1,2024-06-10+833.33+875.0+0.0+1 ...)
 * 
 * Loan schedule format:
 * MONTH        INSTALLMENT     PAYMENT     BALANCE     STATUS
 * 2024-04-10   833.33          875.00      0.00        PAID
 * 2024-05-10   833.33          875.00      892.50      OVERDUE
 * 2024-06-10   833.33          875.00      875.00      PENDING
 *
*/
public class Loan {
    final static int NUMOFPAYMENTS = 12;
    final static double INTERESTRATE = 0.05;
    final static double PENALTYRATE = 0.02;
    
    double principal;
    String id;
    LocalDate startDate;
    LocalDateTime lastUpdate;
    
    PaymentPeriod[] paymentPeriods = new PaymentPeriod[12];
    
    // Constructor at init
    public Loan(double principal, String id) {
        this.principal = principal / NUMOFPAYMENTS;
        this.id = id;
        startDate = LocalDate.now();
        lastUpdate = LocalDateTime.now();
        
        LocalDate monthCounter = startDate;
        
        for (int i=0; i<NUMOFPAYMENTS; i++) {
            paymentPeriods[i] = new PaymentPeriod(monthCounter.plusMonths(i), principal);
        }
    }
    
    // Constructor at file import
    public Loan(String[] data) {
        principal = Double.parseDouble(data[0]);
        id = data[1];
        startDate = Helpers.parseFormattedDate(data[2]);
        lastUpdate = Helpers.parseFormattedDateTime(data[3]);
    
        // Load payment periods
        for (int i=0; i<NUMOFPAYMENTS; i++) {
            paymentPeriods[i] = new PaymentPeriod(data[i+4].split("\\+"));
        }
        
        // Update payment status
        if (LocalDateTime.now().isAfter(lastUpdate)) {
            update();
            lastUpdate = LocalDateTime.now();
        }
    }
    
    // Update all payment period status
    public void update() {
        for (var p : paymentPeriods) {
            p.updateStatus();
        }
    }
    
    public double calculateRemainingBalance() {
        double remainingBalance = 0.0;
        
        for (var  p : paymentPeriods) {
            remainingBalance += p.balance;
        }
        
        return remainingBalance;
    }
    
    // Automatic deduction of balance based on amount paid. Overpayment will
    // carry over to the next month's balance
    public void deductBalance(double amount) {
        for (int i=0; i<NUMOFPAYMENTS; i++) {
            if (paymentPeriods[i].balance == 0.0) {
                continue;
            }
            if (amount > paymentPeriods[i].balance) {
                amount -= paymentPeriods[i].balance;
                paymentPeriods[i].balance = 0.0;
            }
            else {
                paymentPeriods[i].balance -= amount;
                break;
            }
        }
        // Update status after deducting balance
        update();
        lastUpdate = LocalDateTime.now();
    }
    
    // Convert all fields to String[]
    public String[] toStringArray() {
        String[] data = {
            String.valueOf(principal),
            id,
            Helpers.getFormattedDate(startDate),
            Helpers.getFormattedDateTime(lastUpdate),
            paymentPeriods[0].toString(),
            paymentPeriods[1].toString(),
            paymentPeriods[2].toString(),
            paymentPeriods[3].toString(),
            paymentPeriods[4].toString(),
            paymentPeriods[5].toString(),
            paymentPeriods[6].toString(),
            paymentPeriods[7].toString(),
            paymentPeriods[8].toString(),
            paymentPeriods[9].toString(),
            paymentPeriods[10].toString(),
            paymentPeriods[11].toString(),
        };
        
        return data;
    }
    
    @Override
    public String toString() {
        return String.join(",", toStringArray());
    }
}