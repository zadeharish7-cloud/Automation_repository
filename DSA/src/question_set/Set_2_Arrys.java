package question_set;

public class Set_2_Arrys {

	public static void main(String[] args) {

//		Ques 8.Write a Java program to remove duplicate elements from an 
//		integer array.
//
//Example:
//Input → {1, 2, 3, 2, 4, 1, 5}

//		Ques7.Write a Java program to find the second smallest
		// element in an integer array.
//
//Example:
//Input → {5, 9, 2, 11, 7}

		int[] num7 = { 5, 9, 2, 11, 7 };

		int firstsmallest = Integer.MAX_VALUE;
		int SecSmallest = Integer.MAX_VALUE;

		for (int q : num7) {
			if (q < firstsmallest) {
				SecSmallest = firstsmallest;
				firstsmallest = q;
			} else if (q < SecSmallest && q != firstsmallest) {
				SecSmallest = q;
			}
		}
		System.out.println("the sesmallest value is: " + SecSmallest);

		// Question 6 Write a Java program to find the second largest
		// element in an integer array.

//Example:
//Input → {5, 9, 2, 11, 7}

		int[] num6 = { 5, 9, 2, 11, 7 };

		int max4 = 0;
		int max3 = 0;
		for (int z : num6) {
			if (z > max3) {
				max3 = z;
			}
			if (max4 < z) {
				max4 = z;
			}
		}
		System.out.println(max4);

//	Question 5.	Write a Java program to find both the minimum and maximum
		// elements in an array using only one loop.
//
//		Example:
//		Input → {8, 3, 15, 2, 9}
//		Output →
//
//		Minimum number: 2  
//		Maximum number: 15

		int[] num5 = { 8, 3, 15, 2, 9 };
		int min1 = num5[0];
		int max1 = num5[0];

		for (int z : num5) {
			if (z > max1) {
				max1 = z;
			}
			if (z < min1) {
				min1 = z;

			}
		}

		System.out.println("The maximum number is: " + max1);
		System.out.println("The minium number is: " + min1);

//		Question 4:
//			Write a Java program to reverse an 
		// array in-place (store the reversed elements in the same array).
//
//			Example:
//			Input → {1, 2, 3, 4, 5}
//			Output → {5, 4, 3, 2, 1}

		int[] num3 = { 1, 2, 3, 4, 5 };
		int start = 0;
		int end = num3.length - 1;

		for (int x : num3) {
			int t = num3[start];
			num3[start] = num3[end];
			num3[end] = t;
		}
		for (int x : num3) {
			System.out.print(x + " ");
		}
//		Question 3:
//			Write a Java program to reverse an array (without using another array).
//
//			Example:
//			Input → {1, 2, 3, 4, 5}
//			Output → {5, 4, 3, 2, 1}

		int[] num2 = { 1, 2, 3, 4, 5 };

		for (int a = num2.length - 1; a >= 0; a--) {
			System.out.print(num2[a] + " ");
		}

		System.out.println();

//		Q2.Write a Java program to find the sum of all elements in the array.
//
//Example:
//Input → {10, 20, 30, 40}
//Output → Sum of array elements is: 100

		int[] num1 = { 10, 20, 30, 40 };
		int sum = 0;
		for (int a : num1) {
			sum = sum + a;
		}
		System.out.println("The sum of all elements is : " + sum);

//	Q1.Write a Java program to find the maximum element in an integer array.

//Example:
//Input → {5, 2, 9, 1, 7}
//Output → Maximum number is 9

		int[] num = { 5, 2, 9, 1, 7 };
		int max = Integer.MIN_VALUE;

		for (int s : num) {
			if (s > max) {
				max = s;

			}

		}
		System.out.println(" The max value is:  " + max);

	}

}
