public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;


    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber== null ||!phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (pin ==null || !pin.matches("\\d{4}")){
            throw new IllegalArgumentException("Pin must be 4 digits.");

        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;

    }
    public boolean deposit(double amount) {
        if (amount<=0){
        System.out.print("Deposit failed: amount must be greater than 0.");
        return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }
public boolean withdraw(double amount,String pin) {
        if (!this.pin.equals(pin)){
            System.out.print("Withdraw failed: pin does not match with pin.");
            return false;
        }
        if (amount<=0){
            System.out.print("Withdraw failed: amount must be greater than 0.");
            return false;

        }
        if (amount>balance){
            System.out.print("Withdraw failed: amount exceeds balance of wallet.");
            return false;
        }
        if (withdrawnToday+amount>DAILY_LIMIT){
            System.out.print("Withdraw failed: amount exceeds balance of wallet.");
            return false;

        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;

    }
    public boolean transfer(MoMoWallet to,double amount,String pin) {
        if (to == null) {
            System.out.print("Transfer failed: amount must be greater than 0.");
            return false;

        }
        if(this.pin.equals(pin)){
            System.out.print("Transfer failed: pin does not match with pin.");
            return false;

        }
        if (amount<=0){
            System.out.print("Transfer failed: amount must be greater than 0.");
            return false;

        }
        if (amount>balance){
            System.out.print("Transfer failed: amount exceeds balance of wallet.");
            return false;
        }
        if(withdrawnToday+amount>DAILY_LIMIT){
            System.out.print("Transfer failed: amount exceeds balance of wallet.");
            return false;

        }
        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;

        to.balance += amount;
        to.transactionCount ++;
        return true;

    }
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)){
            System.out.print("Change failed: pin does not match with pin.");
            return false;

        }
        if (newPin==null || !newPin.matches("\\d{4}")){
            System.out.print("Change failed: pin must be 4 digits .");
            return false;

        }
        this.pin = newPin;
        return true;

    }
    public String getOwnerName() {
        return ownerName;
    }
    public String getPhoneNumber() {
        return phoneNumber;

    }
    public double getBalance() {
        return balance;
    }
    public int getTransactionCount() {
        return transactionCount;
    }
    public String getMaskedPhone(){
        return phoneNumber.substring(0,3)+"****"+phoneNumber.substring(7);

    }
    @Override
    public String toString() {
        return ownerName+" (" +getMaskedPhone()+")| Balance: "+ balance
                +"| Withdrawn Today: "+ withdrawnToday +"| Transaction Count: "+ transactionCount;
    }
}