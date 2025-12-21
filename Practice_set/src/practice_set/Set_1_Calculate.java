package practice_set;

import java.util.Scanner;

public class Set_1_Calculate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// 40% for passing and 33 in each subject
		int m1;
		int m2;
		int m3;
		System.out.println("Enter marks of English");
		m1 = sc.nextInt();
		System.out.println("Enter marks of Math");
		m2 = sc.nextInt();

		System.out.println("Enter marks of Marathi");
		m3 = sc.nextInt();
		
		int sum=m1+m2+m3;
		float Per=sum/3;
		
		if(Per>=40 && m1>=33 && m2>=33 && m3>=33) {
			System.out.println(" you are pass");
			
		}else {
			System.out.println("you are fail");
		}
		
	}

}
