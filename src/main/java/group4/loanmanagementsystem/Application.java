package group4.loanmanagementsystem;

public class Application {
    public static int PENDING = 0;
    public static int APPROVED = 1;
    public static int DENIED = 2;
    
    String unitNumber;
    String streetAddress;
    String city;
    String stateProvince ;
    String postalCode;
    String loanableAmount;
    String bank;
    String bankAccountNumber;
    int status;
    String id;
    
    public Application(String[] data) {
        unitNumber = data[0];
        streetAddress = data[1];
        city = data[2];
        stateProvince = data[3];
        postalCode = data[4];
        loanableAmount = data[5];
        bank = data[6];
        bankAccountNumber = data[7];
        status = Integer.parseInt(data[8]);
        id = data[9];
    }

    public String[] toStringArray() {
        return new String[] {
                unitNumber,
                streetAddress,
                city,
                stateProvince,
                postalCode,
                loanableAmount,
                bank,
                bankAccountNumber,
                String.valueOf(status), // Convert status to String
                id
        };
    }
    
    @Override
    public String toString() {
        return String.join(",", toStringArray());
    }
}
