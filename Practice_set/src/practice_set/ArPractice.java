package practice_set;

import java.util.Scanner;

public class ArPractice {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// System.out.println("Please enter the number");

		int[][] Mat1 = { { 1, 2, 3 }, { 4, 5, 6 } };

		int[][] Mat2 = { { 7, 8, 9 }, { 10, 11, 12 } };

		int[][] result = { { 0, 0, 0 }, { 0, 0, 0 } };

		for (int a = 0; a < Mat1.length; a++) {// for row
			for (int b = 0; b < Mat1[a].length; b++) {
				result[a][b] = Mat1[a][b] + Mat2[a][b];
				System.out.print(result[a][b]+" ");
			}
		}

	}

}
