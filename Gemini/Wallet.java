public class Wallet{
    //Static Variable
    private static int totalWalletsCreated = 0;
    private static int nextWalletId = 5000;

    //Instance Variable
    private int walletId;
    private String ownerName;
    private double balance;
    private boolean isLocked;
    private int transactionCount;

    //Constructor
    public Wallet(String ownerName){
        this.balance = 0.0;
        this.isLocked = false;
        this.transactionCount = 0;

        this.walletId = nextWalletId;
        nextWalletId++;
        totalWalletsCreated++;
        }
    //Constructor 2
    public Wallet(String ownerName, double initialDeposit){
        this(ownerName);

        if (initialDeposit > 0){
            this.balance = initialDeposit;
        }
    }
    void toggleLock(){
       isLocked = !isLocked;
    }
    void deposit(double amount){
        if( !isLocked && amount > 0){
            balance = amount + balance;
           transactionCount++;
        }
    }
    void withdraw(double amount){
        if (!isLocked && balance >= amount) {
            balance = balance - amount;
            transactionCount++;
        }
    }
    static void getTotalWalletsCreated(){
        System.out.println(totalWalletsCreated);
    }

}
