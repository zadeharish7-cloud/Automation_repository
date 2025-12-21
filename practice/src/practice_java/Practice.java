package practice_java;

import java.util.Scanner;

public class Practice{
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Please provide me Marathi Subject Marks");
        
		float Marathi_marks=sc.nextFloat();
      if(Marathi_marks<=100 && Marathi_marks>=0) {
    	  
    	  System.out.println("Provided marks are correct");
      } else {
    	  System.out.println("Please provide me correct marks");
    	
      }
        
		System.out.println("Please provide me Hindi Subject Marks");
		
		float Hindi_marks=sc.nextFloat();
		
		System.out.println("Please provide me English Subject Marks");
		 
		float English_marks=sc.nextFloat();
		
		System.out.println("Please provide me Science Subject Marks");
		
		float Science_marks=sc.nextFloat();
		
		System.out.println("Please provide me Math Subject Marks");
		
		float math_marks=sc.nextFloat();
		
		float sum=(Marathi_marks+Hindi_marks+English_marks+Science_marks+ math_marks);
		
		float Percentage=(sum/5);
		
		System.out.println("The percentage of all subjects"+Percentage+"%");
		
        sc.close();

		
		
	}

	
	
	
}

