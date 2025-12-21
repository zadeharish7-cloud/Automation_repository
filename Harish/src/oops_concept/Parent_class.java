package oops_concept;

public class Parent_class extends GParent_class {

	int b = 5;// ---this is varible

	public static void method1() {
		System.out.println("this is papa method");
	} // --------this is method

	public static void main(String[] args) {
		Parent_class q = new Parent_class();
		System.out.println(q.a);
		method();
		method1();
		System.out.println(q.b);

	}

}