package daily_homework;

public class Constructor {
//	Constructor
//	-->constructor in Java is a special method used to initialize
//	an object when it is created.
	
	// we do not need to call constructor when we create object for constructor
//	
//	Types of Constructors:
//
//	1.	Default Constructor – Provided automatically by Java (if you don’t write one).
//
//		2.User define Constructor – You write it yourself without parameters.
//
//	3.	Parameterized Constructor – Takes parameters to set custom values.

//	2.User-define Constructor-->
//	
//	Syntax-->
//	
//	public classname() {
//		//block of code
//	}

	public Constructor() {
		System.out.println("I am Harish");
	}

	public void method() {
		System.out.println("This is instance method");
	}

//	3. parameterized constructor

	public Constructor(int a, float x) {
		System.out.println("Yes i am harish");
		System.out.println(a);
		System.out.println(x);
	}

	public static void method2() {
		System.out.println("This is static method");
	}

	public static void main(String[] args) {
		Constructor n = new Constructor(1, 45.5f);
		n.method();
		method2();
	}

}
