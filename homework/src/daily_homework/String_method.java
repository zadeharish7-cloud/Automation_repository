package daily_homework;

public class String_method {

	public static void main(String[] args) {
		
		// String have 8 method------->
		
		// 1). length
		
		// Lenth is use for the count the characters and it return the count of the characters.
		
		// Example-->
		
		String a="Hi Guys";
		System.out.println(a.length()); // The length of above words is 7.
		
		System.out.println("----------------------------------------------------------------------------------------------------");
		//-------------------------------------------------------------------------------------------------------------------------------
		
		// 2. charAt(int Index)
		
		// Return the Characters at the given position and
		// Index start from the 0;
		
		// Example-->
		
		String b="Hello Friends";
		System.out.println(b.charAt(6)); // The F word is at the six position.
		
		System.out.println("----------------------------------------------------------------------------------------------------");
		//-------------------------------------------------------------------------------------------------------------------------------
		
		//3. indexof (string str)--->
		
		// return positions of first occurance of substring 
		
		// Scans from left and gives index
		
		String c="Welcome";
		System.out.println(c.indexOf("ome"));
		
		System.out.println("----------------------------------------------------------------------------------------------------");
		//-------------------------------------------------------------------------------------------------------------------------------
		
		// 4. replace----->
		
		// replace all occurrences of one characters with another
		
		// create a new string with replace characters
		 
		String d="banana";
		System.out.println(d.replace('b', 'k'));
		
		System.out.println("----------------------------------------------------------------------------------------------------");
		//-------------------------------------------------------------------------------------------------------------------------------
		
		// 5. ToUppercase and ToLowercase
		
		// Converts all characters to Upper or lower case."
		
		//  Makes a copy of the string with changed letters
		
		String e="java";
		System.out.println(e.toUpperCase());
		System.out.println(e.toLowerCase());
		
		// --------6.substring---->
		
		// Exacts part of the string from begin index to -1.
		
		String f="Testing";
		System.out.println(f.substring(0,4));
		
		//-----------7.equals--------->
		// it compare the varible value or we can say that it compare the two string value by content
		// its case sensitive
		
		String g="Harish";
		String h="Harish";
		System.out.println(g.equals(h));
		
		//-------equalsIgnoreCase-------->
		//- compare two strting and ignoring case
		
		String i="Zade";
		String j="Harish";
		
		System.out.println(i.equalsIgnoreCase(i));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
