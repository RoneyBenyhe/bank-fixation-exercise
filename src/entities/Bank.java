package entities;

public class Bank {
    private String holderName;
    private int numberAccount;
    private double depositValue;

    public static final double WITHDRAWAL_FEE = 5.0 ;

    public Bank(){
    }

    public Bank(String holderName, int numberAccount, double depositValue) {
        this.holderName = holderName;
        this.numberAccount = numberAccount;
        deposit(depositValue);
    }

    public Bank(String holderName, int numberAccount) {
        this.holderName = holderName;
        this.numberAccount = numberAccount;
    }

    public String toString() {
        return String.format("Account %d, Holder: %s, Balance: $ %.2f",
                numberAccount, holderName, depositValue);
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public int getNumberAccount() {
        return numberAccount;
    }

    public double getDepositValue() {
        return depositValue;
    }

    public void deposit(double amount){
        this.depositValue += amount;
    }
    
    public void withdraw(double amount){
        this.depositValue -= amount + WITHDRAWAL_FEE;
    }

}
