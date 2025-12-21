package daily_homework;

public class Arrayss {

	public static void main(String[] args) {

		// declaration of arrays with memory allocation

		String[] Subject = new String[5];

		Subject[0] = "Math";
		Subject[1] = "English";
		Subject[2] = "Marathi";
		Subject[3] = "Hindi";
		Subject[4] = "Science";

		// for printing all values use of for each loop;

//		for(String Sub:Subject) {
//			System.out.println(Sub);
//		}

		// for printing all values use of for loop

//		for(int a=0;a<Subject.length;a++) {
//			System.out.println(Subject[a]);
//		}

		// 2. declaration of arrays without memory allocation

		// String[] City = { "mumbai", "wardha", "Nagpur", "Pune" };
		// print in both ways:
//		for (int a = 0; a < City.length; a++) {
//			System.out.print(City[a]+" ");
//		}

//		for (String c : City) {
//			System.out.print(c + " ");
//		}

		// 2.Multidimentional arrays:

		// by both ways

		// 1. With memory declaration;

		String[][] City = new String[2][3];

		City[0][0] = "Wardha";
		City[0][1] = "Nagpur";
		City[0][2] = "Mumbai";

		City[1][0] = "Pune";
		City[1][1] = "Amravati";
		City[1][2] = "Yavatmal";

// print in both ways;

		// 1. For each loop

//		for (String[] c : City) {
//			for (String d : c) {
//				System.out.print(d + " ");
//			}
//			System.out.println();
//		}

//		2. for loop
//
		for (int a = 0; a < 2; a++) {
			for (int b = 0; b < 3; b++) {
				System.out.print(City[a][b] + " ");
			}
			System.out.println();
		}

	}

}
