package exceptionclass;

public class Exception1 {

	public void method() throws Exception {
		int a = 10;
		int b = 0;
		int c = a / b;
		System.out.println("The value of c is: " + c);
	}

	public void method2() throws Exception {
		int arr[] = { 1, 2, 3 };
		System.out.println(arr[0]);
		System.out.println(arr[4]);

	}

	public static void main(String[] args) throws Exception {
		Exception1 m = new Exception1();
		try {
			m.method();
		} catch (ArithmeticException q) {
			System.out.println("you divide with zero it cannot be happen");
		} catch (Exception q) {
			System.out.println("Other exception");
		}
		try {
			m.method2();
		} catch (ArrayIndexOutOfBoundsException q) {
			System.out.println("incorrect index");
		} catch (Exception q) {
			System.out.println("Other exception");
		}
	}
}