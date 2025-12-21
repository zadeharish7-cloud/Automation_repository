package daily_homework;

public class String_method2 {

	public static void main(String[] args) {

	// String Methods
		
	//--6.Contains--->
		
	// it check the given value is present or not in given string-->
		
		String a="Harish";
		System.out.println("The contains string answer is:"+a.contains("harish"));
		
		
		//7. trim---->
		
		// trim is use for the remove the spaces of begining and ending of string
		
		String b="     Harish Zade    ";
		System.out.println("The trim string answer is:"+b.trim());
		
		
		//8.equals() 
		// it is use compare the string values and it shows the output in boolean
		
		String c="Harish";
	System.out.println("The equals string answer is:"+c.equals("Zade"));
	
		//9.equalsIgnoreCase()
	String d="Zade";
	System.out.println("The equalsIgnoreCase string answer is:"+d.equalsIgnoreCase("zade"));

	//10.startsWith() / endsWith()

	// It shows the output in boolean
	// it check the given value we provided is at start/ end of string
	 
	String e="I love my India";
	System.out.println("The answer of string startwith is:"+e.startsWith("M"));
	System.out.println("The answer of string endsWith is:"+e.endsWith("India"));

	// 11.compareTo()
	
	// It compare the two string
	// and it outwill be in the boolean
	
	String f="Harish";
	String g="Zade";
	
	System.out.println(f.compareTo(g));
	
	// 12. isEmpty()
	
	// Check where string is empty or not and output will show in boolean.
	
	String j="";
	System.out.println(j.isEmpty());
	
	//13.concat() → joins strings

String first = "Harish ";
String last = "Zade";
System.out.println(first.concat(last)); // Harish Zade
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	}

}
