package practice_java;

public class ThisKeyword {

	String s = "Harish";
	int a = 1;
	float f = 1.2f;

	// Instance Method-->
	public void method1() {
		System.out.println("This is instance method");
	}

	public static void method2() {

		System.out.println("This is static method");
	}

	// we can use this-keyword for calling the constructor

//  1.user-define 

	public ThisKeyword() {
		this.method1();
		this.method2();
		// block of code
		System.out.println(" this is userdefine constructor");
	}

	// 2.parameterize

	public ThisKeyword(int a) {
		// block of code
		System.out.println("This is int");
	}

	public ThisKeyword(float a) {
		// block of code
		System.out.println("This is float");
	}

	public ThisKeyword(long a) {
		// block of code
		System.out.println("This is long");
	}

	public ThisKeyword(char a) {
		// block of code
		System.out.println("This is char");
	}

	public ThisKeyword(String a) {
		// block of code
		System.out.println("This is string");
	}

	public ThisKeyword(boolean a) {
		// block of code
		System.out.println("This is boolean");
	}

	public ThisKeyword(double a) {
		// block of code
		System.out.println("This is double ");

	}

	public static void main(String[] args) {

		ThisKeyword a = new ThisKeyword();
	}

}
