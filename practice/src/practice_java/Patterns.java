package practice_java;

public class Patterns {

	public static void main(String[] args) {

		int n = 5;

		// Upper Loop;

		for (int a = 1; a <= n; a++) {

			// for print spaces:
			for (int b = a; b < n; b++) {
				System.out.print(" ");

			}

			// for incresing values:

			for (int c = 1; c <= a; c++) {
				System.out.print(c);

			}

			// for decresing values:

			for (int d = a - 1; d >= 1; d--) {
				System.out.print(d);
			}
			System.out.println();
		}

		// for Lower loop

		for (int a = n - 1; a >= 1; a--) {
			// for spaces:

			for (int b = n; b > a; b--) {
				System.out.print(" ");
			}

			// for Incresing values:

			for (int c = 1; c <= a; c++) {
				System.out.print(c);
			}
			// for decresing values:

			for (int d = a - 1; d >= 1; d--) {
				System.out.print(d);
			}

			System.out.println();

		}

	}
}
