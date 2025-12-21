package daily_homework;

public class Nested_loop {
	
	public class RectangleNumbers {
	    public static void main(String[] args) {
	        for (int i = 1; i <= 5; i++) {        // outer loop → rows
	            for (int j = 1; j <= 7; j++) {    // inner loop → columns
	                System.out.print(j+" ");
	            }
	            System.out.println(); // move to next line after each row
	        }
	    }
	}


}
