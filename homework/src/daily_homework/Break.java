package daily_homework;

public class Break {

	public static void main(String[] args) {

//	Write a program that prints numbers from 1 to 10,
//	but stops the loop when the number becomes 5.
		// 1. for loop

		for (int a = 1; a <= 10; a++) {
			System.out.print(a + " ");
			if (a == 5) {
				break;
			}
		}
		System.out.println();
		System.out.println("====================================");
		// 2. while loop

		int a = 1;
		while (a <= 10) {
			System.out.print(a + " ");
			if (a == 5) {
				break;
			}
			a++;

		}
		System.out.println();
		System.out.println("===============================");

		// 3. do while loop;

		int b = 1;

		do {
			System.out.print(b + " ");
			if (b == 5) {
				break;
			}
			b++;
		} while (b <= 10);

		System.out.println();
		System.out.println("===================================");

		// 4. switch statement

		int c = 3;

		switch (c) {
		case 1:
			System.out.println(c);
			break;
		case 2:
			System.out.println(c);
			break;
		case 3:
			System.out.println(c);
			break;
		case 4:
			System.out.println(c);
			break;
		case 5:
			System.out.println(c);
			break;
		case 6:
			System.out.println(c);
			break;
		case 7:
			System.out.println(c);
			break;
		case 8:
			System.out.println(c);
			break;
		case 9:
			System.out.println(c);
			break;
		case 10:
			System.out.println(c);
			break;
		default:
			System.out.println("invalid");
		}
		
		System.out.println("====================================");
		
	}
}