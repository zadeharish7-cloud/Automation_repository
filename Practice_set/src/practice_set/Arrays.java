package practice_set;

public class Arrays {

	public static void method1() {

		// create an array of 5 float and sum if it

		float[] num = { 10, 20, 30, 40, 50 };

		float sum = 0;

		for (float a = 0; a < num.length; a++) {
			sum = sum + num[0];
		}
		System.out.println(sum);

	}

}
