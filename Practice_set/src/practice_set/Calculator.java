package practice_set;

public class Calculator {

	void divide(int a, int b) throws Exception {
		if (b == 0) {
            throw new ArithmeticException("You cannot divide by zero");
        }
        System.out.println("Result: " + (a / b));
    }

	public static void main(String[] args) throws Exception {
		Calculator x=new Calculator();
		try {
            x.divide(12,0);
        } catch (ArithmeticException e) {
            System.out.println("This is an Arithmetic Exception: " + e.getMessage());
        }
    }
}