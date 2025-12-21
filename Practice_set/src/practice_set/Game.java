package practice_set;

public class Game {

	public static void main(String[] args) {

		// print 1 to 10 digit numeber
		// break
		// condtion

		// continue form 2
//
//		for (int a = 1; a <= 10; a++) {
//			if (a == 2) {
//				continue;
//			}
//			System.out.println(a);
//
//		}

//		int b = 0;
//
//		while (b < 20) {
//			b++;
//			if (b == 16) {
//				continue;
//			}
//			System.out.print(b+" ");
//			

		// }

		int b = 0;

		do {
			b++;
			if(b==16) {
				continue;
			}
			System.out.print(b + " ");
		} while (b < 20);

	}
}