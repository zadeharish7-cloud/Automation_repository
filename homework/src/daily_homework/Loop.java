package daily_homework;

public class Loop {
	
	public static void main(String[] args) {
		
		System.out.println("Prime numbers between 1 and 50 are:");

        // Outer loop → check each number from 2 to 50
        for (int i = 2; i <= 50; i++) {
            boolean isPrime = true; // assume number is prime

            // Inner loop → check if i is divisible by any number from 2 to i-1
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false; // divisible → not prime
                    break;           // no need to check further
                }
            }

            // If number is prime, print it
            if (isPrime) {
                System.out.print(i + " ");
		
		
            }
        }
	}

}
