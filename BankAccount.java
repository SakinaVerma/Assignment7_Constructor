package constructorassignments;

public class BankAccount {

    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited Amount: " + amount);
        System.out.println("Updated Balance: " + balance);
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance in Account!");
        }
        System.out.println("Updated Balance: " + balance);
    }

    public static void main(String[] args) {

       
        BankAccount account = new BankAccount("A000CC123", 1000);

        account.deposit(500);     
        account.withdraw(200);    
        account.withdraw(1500);  
        account.deposit(300);    
    }
}
