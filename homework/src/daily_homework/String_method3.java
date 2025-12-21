package daily_homework;

public class String_method3 {

	public static void main(String[] args) {
		
		// Homework:1---->
		
		//how to find our repeated characters in the string with using multiple methods

		String s = "software testing";

        System.out.println("Length of string: " + s.length());
        System.out.println("First index of 't': " + s.indexOf('t'));
        System.out.println("Last index of 't': " + s.lastIndexOf('t'));

        System.out.println("First index of 's': " + s.indexOf('s'));
        System.out.println("Last index of 's': " + s.lastIndexOf('s'));
        
        
        String m = "tatat";
        char c1 = m.charAt(0); // 't'
        char c2 = m.charAt(1); // 'a'
        char c3 = m.charAt(2); // 't'
        char c4 = m.charAt(3); // 'a'
        char c5 = m.charAt(4); // 't'

        // Manually print positions of 't'
        System.out.println("t at index 0");
        System.out.println("t at index 2");
        System.out.println("t at index 4");
        
       // Homework:2---->
        
        // how to remove space of starting or end with different methods:
        
        //If there are spaces at start/end, they will appear inside the brackets.
     
        String c = "       Indian Cricket   ";
        String result = c.trim();
        System.out.println("[" + result + "]"); // If you see no spaces inside [ ], spaces are removed 
        
        
        
	}

}
