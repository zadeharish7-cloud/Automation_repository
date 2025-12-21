package oops_concept;

public class GParent_class {
	int a=5;//---this is varible
	
	public static void method() {
		System.out.println("this is Gpapa method");
	} //--------this is method

	public static void main(String[] args) {
		GParent_class q=new GParent_class();
		System.out.println(q.a);
		method();

	}

}
