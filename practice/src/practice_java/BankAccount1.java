package practice_java;

public class BankAccount1 {

	private int accountNumber;
	private String accountHolderName;
	private int balance;

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public void deposit(double amount) {
		balance = (int) (balance + amount);
	}

	public void withdraw(double amount) {
		balance = (int) (balance - amount);
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
		System.out.println(balance);
	}

	public static void main(String[] args) {
		BankAccount1 a = new BankAccount1();
		a.setAccountHolderName("harish zade");
		a.setAccountNumber(12);
		a.setBalance(12000);
		a.deposit(15000);
		a.withdraw(4000);
		System.out.println(a.getAccountHolderName());
		System.out.println(a.getAccountNumber());
		System.out.println(a.getBalance());

	}

}
