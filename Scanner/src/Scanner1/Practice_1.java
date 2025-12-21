package Scanner1;

import java.util.Scanner;

public class Practice_1 {

	String name;
	double Salary;
	String designation;

	public Practice_1(String name, double Salary, String designation) {
		this.name = name;
		this.Salary = Salary;
		this.designation = designation;
	}

	public void displayDetails() {
		System.out.println("The emp name is: " + name);
		System.out.println("The emp salary is: " + Salary);
		System.out.println("The designation is: " + designation);

	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter the emp name");
		String name=sc.nextLine();
		System.out.println("Please enter emp salary");
		double Salary=sc.nextDouble();
		sc.nextLine();
		System.out.println("Please enter desg");
		String designation=sc.nextLine();
		
		// call constructor
		Practice_1 q=new Practice_1(name,Salary,designation);
		q.displayDetails();
	}

}
