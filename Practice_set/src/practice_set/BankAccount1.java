package practice_set;

public class BankAccount1 {

    int accountNumber;
    String accountHolder;
    double balance;

    public BankAccount1(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Total balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Withdrawal: " + amount);
            System.out.println("Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Remaining Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount1 m = new BankAccount1(123, "Harish", 10000);
        m.withdraw(16000);
        m.display();
    }
}
