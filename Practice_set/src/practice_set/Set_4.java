package practice_set;

public class Set_4 {

	public static void main(String[] args) {
		System.out.println("// Question-1)-for caculating even number;");
// Question-1)-for caculating even number;
		int sum = 0;
		int n = 5;

		for (int a = 1; a < n; a++) {
			sum = sum + 2 * a;

		}
		System.out.println("sum of even number is: ");
		System.out.println(sum);
		System.out.println("Question-2)- for print 10 table in reverse order;");

		// Question-2)- for print 10 table in reverse order;

		int m = 10;

		for (int a = 10; a >= 1; a--) {
			int sum1 = m * a;
			System.out.printf("%d X %d =%d\n", m, a, sum1);
		}
		System.out.println();
		System.out.println("question number 3.find out factorial of 5");

		// question number 3.find out factorial of 5;

		int k = 5;
		int factorial = 1;
		for (int a = 1; a <= k; a++) {
			factorial = factorial * a;
		}
		System.out.println(factorial);

		System.out.println("========================================================");

		// question 4. sum of the 10 table

		System.out.println("question 4. sum of the 10 table");
		System.out.println();

		int sum3 = 0;
		int q = 10;
		int result;
		for (int w = 1; w <= q; w++) {
			result = q * w;
			sum3 = sum3 + result;
			// 10*1=10+0=10
			// 10*2=20=10+20=30

		}
		System.out.println(sum3);

	}

}
