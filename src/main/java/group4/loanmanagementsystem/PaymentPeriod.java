package group4.loanmanagementsystem;

import java.time.LocalDate;

public class PaymentPeriod {
    final int PENDING = 0;
    final int PAID = 1;
    final int OVERDUE = 2;
    
    LocalDate deadline;
    double installment;
    double payment;
    double balance;
    int status;
    
    public void updateStatus() {
        if (LocalDate.now().isAfter(deadline)) {
            if (status == PENDING) {
                status = OVERDUE;
                balance = balance * (1 + Loan.PENALTYRATE);
            }
        }
        if (balance == 0.0) {
            status = PAID;
        }
    }
    
    // Constructor at init
    public PaymentPeriod(LocalDate deadline, double principal) {
        this.deadline = deadline;
        installment = principal/Loan.NUMOFPAYMENTS;
        payment = installment * (1 + Loan.INTERESTRATE);
        balance = payment;
        status = 0;
    }
    
    // Constructor at file import
    public PaymentPeriod(String data[]) {
        deadline = LocalDate.parse(data[0]);
        installment = Double.parseDouble(data[1]);
        payment = Double.parseDouble(data[2]);
        balance = Double.parseDouble(data[3]);
        status = Integer.parseInt(data[4]);
    }
    
    @Override
    public String toString() {
        return String.join("+", toStringArray());
    }
    
    private String[] toStringArray() {
        String[] data = {
            deadline.toString(),
            String.valueOf(installment),
            String.valueOf(payment),
            String.valueOf(balance),
            String.valueOf(status)
        };

        return data;
    }
    
    public String getStatus() {
        return switch (status) {
            case 0 -> "Pending";
            case 1 -> "Paid";
            default -> "Overdue";
        };
    }
}
