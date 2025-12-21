package Scanner1;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Hey hello Welcome to my world");
		System.out.println("what do you want to do we can do anything for you");
		System.out.println(
				"Press + for addition,Press - for substraction, Press * for multiplication,Press / for divistion");
		char input = sc.next().charAt(0);

		System.out.println("Thanks for giving input" + "we will do " + input);
		System.out.println("Please provide me 1st values");
		int number1 = sc.nextInt();
		System.out.println("Please provide me 2nd values");
		int number2 = sc.nextInt();

		if (input == '+') {
			int sum = number1 + number2;
			System.out.println("The addition of both number is " + sum);
		}
		if (input == '-') {
			int division = number1 - number2;
			System.out.println("The division of both number is " + division);
		}
		if (input == '*') {
			int multiplication = number1 * number2;
			System.out.println("The multiplication of both number is " + multiplication);

		}
		if (input == '/') {
			int division = number1 / number2;
			System.out.println("The division of both number is " + division);
		}
sc.close();
	}

}
