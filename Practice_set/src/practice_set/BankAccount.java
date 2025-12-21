package practice_set;

public class BankAccount {
	String name;
	int balance;

	public BankAccount(String name, int balance) throws NegativeBalanceException {
		if (balance < 0) {
			throw new NegativeBalanceException("you cannot withdral this amount please put less amount");
		}
		this.name = name;
		this.balance = balance;
	}
	
	public void display() {
        System.out.println("Name: " + name + ", Balance: " + balance);}

	public static void main(String[] args) throws Exception {
		

	}

}
