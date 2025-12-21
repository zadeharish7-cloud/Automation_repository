package arrayss;

import java.util.HashSet;

public class DuplicateArray {

	public static void main(String[] args) {

//		Find the first duplicate number in an int[] 
//				(return index of first duplicate's second occurrence).

		int[] numbers = { 1, 2, 3, 4, 5, 6, 1, 5 };

//		By using hashset

		HashSet<Integer> set = new HashSet<>();

//		for (int i = 0; i < numbers.length; i++) {
//			if (set.contains(numbers[i])) {
//				System.out.println("First duplicate second occurrence index: " + i);
//				return;
//			}
//			set.add(numbers[i]);
//		}
//
//		System.out.println("No duplicates found");

//        by using loops:
		for (int a = 0; a < numbers.length; a++) {
			for (int b = a + 1; b < numbers.length; b++) {
				if (numbers[a] == numbers[b]) {
					System.out.println("duplicate number index" + b);
					return;
				}
			}
		}
		System.out.println("No duplicates found");


	}
}
