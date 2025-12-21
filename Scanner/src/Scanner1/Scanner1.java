package Scanner1;

import java.util.Scanner;

public class Scanner1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number of rows:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {  // outer loop for rows
            for (int j = 1; j <= i; j++) {  // inner loop for numbers
                if (j % 2 == 0) {
                    continue; // skip even numbers
                }
                System.out.print(j + " ");
                if (j % 5 == 0) {
                    break; // stop current row if divisible by 5
                }
            }
            System.out.println(); // move to next line after each row
        }

        sc.close();
	}

}
