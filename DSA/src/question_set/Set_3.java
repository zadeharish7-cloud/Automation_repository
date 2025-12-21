package question_set;

public class Set_3 {

	public static void main(String[] args) {
		
//		Write a Java program that:
//
//			Prints all numbers from 1 to 50
//
//			But —
//
//			For multiples of 3, print "Fizz" instead of the number
//
//			For multiples of 5, print "Buzz"
//
//			For multiples of both 3 and 5, print "FizzBuzz"
		
		
		for(int a=1;a<=50;a++) {
			if(a%3==0) {
				System.out.println("Fizz");
			}else if(a%5==0){
				System.out.println("Buzz");
				
			}else if(a%3==0&&a%5==0) {
				System.out.println("FizzBuzz");
			} else {
				System.out.println(a);

			}
		
		}
		
	}
}