package arrayss;

public class RemoveDuplicate {

	public static void main(String[] args) {

//		Remove duplicates from a sorted int[] and return new length (in-place).

		int[] numbers = { 1, 1, 2, 2, 3, 3, 4 };
		int newLength = 1; // first element is always unique

		for (int i = 1; i < numbers.length; i++) {
			if (numbers[i] != numbers[newLength - 1]) {
				numbers[newLength] = numbers[i];
				newLength++;
			}
		}

		System.out.println("New length: " + newLength);
	}

}
