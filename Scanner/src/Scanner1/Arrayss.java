package Scanner1;

public class Arrayss {

	public static void main(String[] args) {

		int[] marks = new int[5]; // ---we declare the memory it will store the 5 value

		marks[0] = 100;
		marks[1] = 100;
		marks[2] = 90;
		marks[3] = 10;
		marks[4] = 1;
		
		System.out.println(marks);

		// int[] numbers = { 10, 20, 30, 40, 50 };

		// System.out.println(numbers[2]);

		for (int a = 0; a < marks.length; a++) {
			System.out.println(marks[a]);
		}

	}

}
