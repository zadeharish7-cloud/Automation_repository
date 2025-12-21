package daily_homework;

public class Continue_statement {

	public static void main(String[] args) {
		// Use continue in all loops

		// 1 for loop:

		// Write a Java program that prints numbers from 1 to 15,
		// but skips all numbers divisible by 3 or 5 using the continue statement.

		for (int a = 1; a <= 15; a++) {

			if (a % 3 == 0 || a % 5 == 0) {
				continue;
			}
			System.out.print(a + " ");

		}
		System.out.println();
		System.out.println("===========================================================");
		// for while loop

		// Question 2 (while loop):

//			Write a program that prints numbers from 1 to 10,
//			but skips printing any number that ends with digit 7 (like 7, 17, 27…).
//			Use a while loop with continue.

		int b = 0;
		while (b < 10) {
			b++;
			if (b % 10 == 7) {
				continue;
			}
			System.out.print(b + " ");
		}
		System.out.println();
		System.out.println("====================================================");

//		Question 3 (do-while loop):
//
//			Write a program that prints numbers from 1 to 10,
//			but does not print any number between 4 and 6 (i.e., skip 4, 5, and 6)
//			using a do-while loop and continue.

		int c = 0;

		do {
			c++;
			if (c >= 4 && c <= 6) {
				continue;
			}
			System.out.print(c + " ");
		} while (c < 10);

		System.out.println();
		System.out.println("=============================================================");

//		Question 4 (for loop):
//
//			Write a program to print only prime numbers between 1 and 20,
//			and use continue inside the loop to skip non-prime numbers.

		for (int d = 2; d <= 20; d++) {
			int count = 0;
			for (int e = 1; e <= d; e++) {
				if (d % e == 0) {
					count++;
				}
			}

			if (count > 2) {
				continue;
			}
			System.out.print(d + " ");

		}
		System.out.println();
		System.out.println("=================================================");

//		Q5.Write a program that counts from 1 to 10,
//		but if the number is even, skip the rest of that iteration
//		and print “Odd number” for odd values only.

			int i = 1;

			while (i <= 10) {
				// If number is even, skip printing
				if (i % 2 == 0) {
					i++; // increment before continue
					continue; // skip this iteration
				}

				// Print only odd numbers
				System.out.println("Odd number: " + i);
				i++; // increment counter
			}

		}

	}
