package practice_set;

import java.util.Scanner;

public class Calculator1 {

	public static void add(int a, int b) {
		int sum = a + b;
		System.out.println("sum of both number is:" + sum);
	}

	public void multiplication(int a, int b) {
		int mul = a * b;
		System.out.println("The multiplication of both number is:" + mul);
	}

	static String owner = "Harish";
	int version = 1;

	public static void main(String[] args) {
		Scanner q=new Scanner(System.in);
		add(2,8);
		System.out.println(owner);
		Calculator1 m=new Calculator1();
		m.multiplication(45, 2);
		System.out.println(m.version);
	}

}
