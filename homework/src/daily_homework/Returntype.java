package daily_homework;

public class Returntype {
	
	/*Write a Java program with a class Calculator that has:

An instance method add(int a, int b) → it should return the sum of two numbers.

A static method multiply(int x, int y) → it should return the product of two numbers.

In the main method,

Create an object of Calculator to call the instance method.

Call the static method directly without creating an object.

Print both results.*/
	
	public int  method1(int a, int b) {
		int sum=a+b;
		return sum;
		
	}
	
	public static int method2(int x,int y) {
		int product=x*y;
		return product;
		
	}
	
	public static void main(String[] args) {
		Returntype k=new Returntype();
		k.method1(12, 120);
		System.out.println(k.method1(12, 120));
		
		method2(2,4);
		System.out.println(method2(2,4));
		
	}

}
