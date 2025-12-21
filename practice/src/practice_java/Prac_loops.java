package practice_java;

public class Prac_loops {

	public static void main(String[] args) {

		int n = 4; // number of rows for upper half
		for (int a = 1; a <= n; a++) {
			// for print *
			for (int b = 1; b <= a; b++) {
				System.out.print("*");
			}
			// for space
			for (int b = 1; b <= 2 * (n - a); b++) {
				System.out.print(" ");
			}
			// for again print *
			for (int b = 1; b <= a; b++) {
				System.out.print("*");
			}
			System.out.println();
		}

		// for lower half
		for (int a = n - 1; a >= 1; a--) {
			for (int b = 1; b <= n - a; b++) {
				System.out.print("*");
			}
			// for spaces
			for (int b = 1; b <= 2 * (n - a); b++) {
				System.out.print(" ");
			}
			for (int b = 1; b <= a; b++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}