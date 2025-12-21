package question_set;

public class Set_1 {

	public static void main(String[] args) {
		
		//6.Write a Java program to display
		//the multiplication table of 5 using a loop.
		int n=10;
		int m=5;
		for(int a=1;a<=n;a++) {
			int result=m*a;
			System.out.printf("%d X %d =%d%n",m ,a,result);
		}
		System.out.println("================================================");
		

		// 5.Write a Java program to print numbers
		//from 10 down to 1 using a loop.
		
		for(int a=10;a>=1;a--) {
			System.out.print(a+" ");
		}
		System.out.println();
		System.out.println("====================================");

		// 4.Write a Java program to calculate the factorial of a
		// given number (for example, 5) using a loop.

		int sum = 1;

		for (int a = 1; a <= 5; a++) {
			sum = sum * a;
		}
		System.out.println(sum);

		System.out.println("=====================================          ");

		// 3.Write a Java program to print numbers from 1 to 10 using a for loop.
		for (int a = 1; a <= 10; a++) {
			System.out.print(a + " ");
		}
		System.out.println();
		System.out.println("=================================");

		// 2.Write a Java program to find the sum of the first 10 natural numbers using
		// a loop.
		int sum1 = 0;
		for (int a = 1; a <= 10; a++) {
			sum1 = sum1 + a;
		}
		System.out.println(sum1);

		System.out.println("====================================");

//1.Write a Java program to print all even numbers from 1 to 20 using a loop.
		for (int a = 1; a <= 20; a++) {
			if (a % 2 == 0) {
				System.out.print(a + " ");
			}
		}
		System.out.println();
		System.out.println("=======================================");

	}

}
