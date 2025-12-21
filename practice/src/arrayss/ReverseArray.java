package arrayss;

public class ReverseArray {

	public static void main(String[] args) {
//		Write a method to reverse an int[] in-place

		int[] numbers = { 1, 2, 3, 4, 5, 6 };

		int left = 0;
		int right = numbers.length - 1;
		// reverse array condition
		while (left < right) {
			int temp = numbers[left];
			numbers[left] = numbers[right];
			numbers[right] = temp;

			left++;
			right--;
		}

//		print reverse array:-->
		for (int a : numbers) {
			System.out.print(a + " ");
		}
		
		System.out.println();
		
		// in currlybraces--->
		System.out.print("{");
		for (int b = 0; b < numbers.length; b++) {
			System.out.print(numbers[b]);
			if (b < numbers.length-1) {
				System.out.print(",");
			}
		}
		System.out.print("}");

	}

}
