package arrayss;

public class Rotate {

	public static void main(String[] args) {

		int[] revers = { 1, 2, 3, 4, 5, 6 };

		int left = 0;
		int right = revers.length - 1;

		while (left < right) {
			int temp = revers[left];
			revers[left] = revers[right];
			revers[right] = temp;
			left++;
			right--;
		}
System.out.print("{");
		for (int r : revers) {
System.out.print(r+",");
		}
		System.out.print("}");

	}

}
