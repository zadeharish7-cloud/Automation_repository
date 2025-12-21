package oops_concept;

public class Child_class extends GParent_class {
	int c=15;
	
	public static void method3() {
		System.out.println("This is child class");
	}

	public static void main(String[] args) {
		Child_class m=new Child_class();
		System.out.println(m.a);

		System.out.println(m.c);
		method();
		method3();
			
	}

}
