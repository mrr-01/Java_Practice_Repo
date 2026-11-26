public class BankAccount{
    private int accountNumber;
    private String accountHolder;
    private double balance;
   private  boolean isActive;

    public BankAccount(int accountNumber, String accountHolder){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0.0;
        this.isActive = true;
    }
    public BankAccount(int accountNumber, String accountHolder, double initialDeposit){

    }
}
