package daily_homework;

import java.util.Scanner;

public class Scanner1 {

	public static void main(String[] args) {

		// Question 1. Take input from user and print the table

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int b = sc.nextInt(); // Take input from user
		int n = 10;

		// Use for loop to multiply
		for (int a = 1; a <= n; a++) {
			int result = b * a; // multiply each number

			System.out.println(b + " x " + a + " = " + result); // print in table format
		}

		System.out.println("=========================================================");

		// Question 2. Use of switch statement in Scanner

		// print week days

		System.out.println("Enter a week number");

		int day = sc.nextInt();
		System.out.print("Its ");

		switch (day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("thursday");
			break;
		case 5:
			System.out.println("friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
		default:
			System.out.println("Invalid week number");
		}

	}

}
