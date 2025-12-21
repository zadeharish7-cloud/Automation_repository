package practice_java;

public class Switch {
	
	
	public static void main(String[] args) {
		
		/*Write a Java program that takes a number from the user and prints:

			"Positive" if the number is greater than 0

			"Negative" if the number is less than 0

			"Zero" if the number is exactly 0

			Use if-else statements (not just separate ifs).*/
		
		
		int number = 1; // Change this value to test different numbers

        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*Write a Java program that takes a character
		 *  input from the user (A, B, C, D) and prints the grade:

		A → Excellent

		B → Good

		C → Average

		D → Poor

		Any other character → “Invalid grade”*/
		
		
		String grades="A";
		
		switch(grades) {
		case "A":System.out.println("Excellent"); break;
		case "B":System.out.println("Good");break;
		case "C":System.out.println("Good");break;
		case "D":System.out.println("Good");break;
        default:System.out.println("Invalid grade");
		
		
		
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//Write a Java program that takes an integer 
		//input from the user (1 to 7) and
		//prints the corresponding day of the week.
		
		// syntax of switch statement
		
		int week_name=7;
		
		switch(week_name) {
		case 1:System.out.println("This week day is Monday");
		break;
		case 2:System.out.println("This week day is Tuesday");
		break;
        case 3:System.out.println("This week day is wednesday");
        break;
	    case 4:System.out.println("This week day is thursday");
	    break;
	    case 5:System.out.println("This week day is friday");
	    break;
        case 6:System.out.println("This week day is saturday");
        break;
        case 7:System.out.println("This week day is Sunday");
        break;
		default :System.out.println("invalid week_number");
		
		}
		
		
	}

}
