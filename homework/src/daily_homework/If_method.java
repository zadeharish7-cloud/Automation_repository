package daily_homework;

public class If_method {

	public static void main(String[] args) {
		
		// 1. if statement

       // Executes only if the condition is true.
		
		int age = 20;

		if (age >= 18) {
		    System.out.println("You are an adult.");
		    
	 //2. if-else statement

	 //One block runs if condition is true, otherwise the other.

		    int marks = 35;

		    if (marks >= 40) {
		        System.out.println("You passed the exam.");
		    } else {
		        System.out.println("You failed the exam.");
		        
   // 3. if-else-if ladder

   // Multiple conditions, checked one by one.

		        int marks1 = 75;

		        if (marks1 >= 90) {
		            System.out.println("Grade A+");
		        } else if (marks1 >= 75) {
		            System.out.println("Grade A");
		        } else if (marks1 >= 60) {
		            System.out.println("Grade B");
		        } else {
		            System.out.println("Grade C");
		        }
		        
		    }
		}

	}

}
