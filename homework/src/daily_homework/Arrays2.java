package daily_homework;

import java.util.Arrays;

public class Arrays2 {

	public static void main(String[] args) {
		// multidimentional array with declaration
		
		int [] num5= {100,800,800,7800};
		
		for(int a=num5.length-1;a>=0;a--) {
			System.out.println(num5[a]);
			System.out.println(Arrays.toString(num5));
		}
		

		int[][] num = new int[2][3];

		num[0][0] = 11;
		num[0][1] = 12;
		num[0][2] = 13;

		num[1][0] = 14;
		num[1][1] = 15;
		num[1][2] = 16;
		// single value print
		// System.out.println(num[0][0]);

		// By using loop print all values

//		for (int a = 0; a < num.length; a++) {
//			for (int b = 0; b < 3; b++) {
//				System.out.print(num[a][b]+" ");
//			}	System.out.println();
//		}

		// multidimentional array with declaration

//		int [][]num1= {{11,12,13,14},{15,16,17,18},{19,20,21,22},};
//		
//		for(int a=0;a<num1.length;a++) {
//			for(int b=0;b<4;b++) {
//				System.out.print(num1[a][b]+" ");
//			}System.out.println();
//		}

		// create array with multidatatype

//		Object[] arr = {10, "Harish", 3.14, true};
//
//		for (Object obj : arr) {
//		    System.out.println(obj);
//		}

		// use of sorting

		// we can sort the arr by using Arrays.sort();

		int[] num4 = { 100, 500, 200, 600, 400, 1000, 100 };

		Arrays.sort(num4); // sorts the array in ascending order

		System.out.println("Sorted array: " + Arrays.toString(num4));

	}

}
