package practice_set;

public class MainClass {

	public static void main(String[] args) {
		try {
            BankAccount a1 = new BankAccount("Harish", 5000);
            a1.display();
        } catch (NegativeBalanceException e) {
            System.out.println(e.getMessage());
        }

        try {
            BankAccount a2 = new BankAccount("Rohan", -2000);
            a2.display();
        } catch (NegativeBalanceException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

	}

}
