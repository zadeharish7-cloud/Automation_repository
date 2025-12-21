package Scanner1;

import java.util.Scanner;

public class Scanner2 {

	public static void main(String[] args) {
//		Write a Java program using Scanner and switch that:
//
//			Takes two numbers and an operator (+, -, *, /) from the user.
//
//			Performs the calculation based on the operator.
//
//			Displays an error message if the operator 
		// is invalid or division by zero occurs.
//
//	

		Scanner sc = new Scanner(System.in);

		System.out.println("Please provide first number");
		int num1 = sc.nextInt();

		System.out.println("Please provide me second number");
		int num2 = sc.nextInt();

		System.out.println("Please let me know what you want addition, substraction,multiplication, division");

		System.out.println("Please enter + for add,- for sub,* for mul and / for div");
	char operator=sc.next().charAt(0);
	
	
	
	switch(operator){
		case '+':System.out.println(num1+num2);break;
		case '-': System.out.println(num1-num2);break;
		case '*': System.out.println(num1*num2);break;
		default:System.out.println("invalid oprator");break;
	}
	
	
	
	
	
	
	}

}
