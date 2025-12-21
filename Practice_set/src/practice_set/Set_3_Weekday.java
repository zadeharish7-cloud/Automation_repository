package practice_set;

import java.util.Scanner;

public class Set_3_Weekday {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please provide me week number");
		int Week_number = sc.nextInt();

		switch (Week_number) {
		case 1: {
			System.out.println("Monday");
			break;
		}
		case 2: {
			System.out.println("Tuesday");
			break;
		}
		case 3: {
			System.out.println("Wednesday");
			break;
		}
		case 4: {
			System.out.println("thursday");
			break;
		}
		case 5: {
			System.out.println("Friday");
			break;
		}
		case 6: {
			System.out.println("saturday");
			break;
		}
		case 7: {
			System.out.println("sunday");
			break;
		}
		default: {
			System.out.println("Invalid Week number");

		}
		}

		// find out website

		// .com----> commersial website
		// .org----> orgnazation website
		// .in-----> indian website

		System.out.println("Please provide me initial so that we can find out the website name");

		String website = sc.next();
		String com = "com";
		String org = "org";
		String in = "in";

		if (website.endsWith(com)) {
			System.out.println("commersial website");
		} else if (website.endsWith(org)) {
			System.out.println("Orgnazation website");
		} else if (website.endsWith(in)) {
			System.out.println("Indian website");
		}

		else {
			System.out.println("invalid Initial");
		}

	}

}
