package Scanner1;

import java.util.Scanner;

public class Omu {

	public static void main(String[] args) {

//		how to create object

//		classname varible name =new classname();
		Scanner o = new Scanner(System.in); // object create

//		input any number i will give table of that:

		System.out.println("Please enter number");
		int num = o.nextInt(); //

		// we have to use loops

//		2*1=2		
//		2*2=4
//		2*3=6

		int n = 10;

		for (int a = 1; a <= n; a++) {
			int result = num * a;
			System.out.printf("%d X %d =%d\n",num,a,result);

		}

	}

}
