package exceptionclass;

public class nestedtry {

	public static void main(String[] args) {

		try {
			int a = 10;
			int b = 1;
			int c = a / b;
			System.out.println(c);

			try {
				int[] arr = { 5, 5, 8, 6, 8 };
				System.out.println(arr[6]);
			} catch (Exception e) {
				System.out.println("this is an exception");
			}
		} catch (ArithmeticException q) {
			System.out.println("this is arthmatical exception");
		}
	}

}
