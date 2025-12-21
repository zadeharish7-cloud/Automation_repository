package oops;

class parent {

	int a;

	parent() {
		System.out.println("this is parent class");
	}

	void parentmethod() {
		System.out.println("This is parenet method");
	}

}

class child extends parent {

	child() {
		System.out.println("This is subclass/child constructor");
	}

	void method2() {
		System.out.println("this is child method");
	}
}

public class Inheritance {

	public static void main(String[] args) {

		child c = new child();
		c.method2();
		c.parentmethod();

	}

}
