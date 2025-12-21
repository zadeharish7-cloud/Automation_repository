package practice_java;

class Calculator{

	void add(int a, int b) {
		int sum=a+b;
		System.out.println(sum);
	}
	
	void add(double a,double b) {
		double sub=a-b;
		System.out.println(sub);
	}
	void add(int a, int b, int c) {
		int sum=a+b+c;
		System.out.println(sum);
	}
}



public class Overloading {

	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add(12, 1);
		c.add(12, 4, 8);
		c.add(40, 10);

	}

}
