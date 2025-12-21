package exceptionclass;

class InsufficientBalanceException extends Exception {

	public void withdraw(int amount) throws Exception {
		int balance = 5000;
		if (amount <= balance) {
			System.out.println("your can withdraw");
		} else
			throw new Exception(" you can not withdraw");
	}

}

public class CustomException {

	public static void main(String[] args) {
		InsufficientBalanceException q = new InsufficientBalanceException();
		try {
			q.withdraw(6000);
		} catch (Exception w) {
			System.out.println("you withdraw more than in your account");
		}

	}

}
