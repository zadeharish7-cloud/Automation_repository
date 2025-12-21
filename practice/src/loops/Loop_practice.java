package loops;

public class Loop_practice {

	public static void main(String[] args) {
		// 5*5 Block
		for (int a = 1; a <= 5; a++) {
			for (int b = 1; b <= 5; b++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		System.out.println("----------------------------------------------------------------------------");

		// Right-angled triangle

		for (int a = 1; a <= 4; a++) {

			for (int b = 1; b <= a; b++) {
				System.out.print("* ");
			}
			System.out.println();

		}
		System.out.println("------------------------------------------------------------------------------");

		// Inverted right triangle

		for (int a = 1; a <= 4; a++) {
			for (int b = 4; b >= a; b--) {
				System.out.print("* ");
			}
			System.out.println();

		}

		System.out.println("---------------------------------------------------------------------------------");

		// Half pyramid with numbers
		for (int a = 1; a <= 4; a++) {
			for (int b = 1; b <= a; b++) {
				System.out.print(b + " ");
			}
			System.out.println();
		}

		System.out.println("======================================================================================");

		// Inverted numbers

		int n = 5;

		for (int a = n; a >= 1; a--) {
			for (int b = 1; b <= a; b++) {
				System.out.print(b + " ");
			}
			System.out.println();
		}
		System.out.println("=======================================");

		// 0–1 pattern

		for (int i = 1; i <= 4; i++) { // outer loop (rows)
			for (int j = 1; j <= i; j++) { // inner loop (columns)
				if ((i + j) % 2 == 0) {
					System.out.print("1 ");
				} else {
					System.out.print("0 ");
				}
			}
			System.out.println();
		}
		System.out.println("=======================================");

		// Floyd’s Triangle
		int num = 1;

		for (int a = 1; a <= 4; a++) {
			for (int b = 1; b <= a; b++) {
				System.out.print(num + " ");
				num++;
			}
			System.out.println();
		}

		System.out.println("===========================================");

		int x = 5; // total rows

		for (int i = 1; i <= x; i++) {
			// Print spaces
			for (int space = 1; space <= n - i; space++) {
				System.out.print(" ");
			}

			// Increment part (1 to i)
			for (int j = 1; j <= i; j++) {
				System.out.print(j);
			}

			// Decrement part (i-1 down to 1)
			for (int j = i - 1; j >= 1; j--) {
				System.out.print(j);
			}

			System.out.println(); // next row
		}
		System.out.println("=================================");
		
		//Hollow square
		
		for(int a=1;a<=4;a++) {
			for(int b=5;b>=1;b--) {
				if(a==1||b==1||a==4||b==5) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println("=======================================");
		

	}

}