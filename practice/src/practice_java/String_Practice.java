package practice_java;

public class String_Practice {
	
	public static void main(String[] args) {
		
		// how to find out the index of repetative word below i found out the idex of a;
		
		String name="Harishsanjayzade";  
		char a='a';
		
		int first=name.indexOf(a);
		System.out.println("first index of a is:"+first);
		
		int second=name.indexOf(a,first+1);
		System.out.println("second index of a is:"+second);
		
		int third=name.indexOf(a,second+1);
		System.out.println("Third index of a is:"+third);
		
		int forth=name.indexOf(a,third+1);
		System.out.println("forth index of a is:"+forth);
		
		
		String trim="     Harish Zade         ";
				//System.out.println(trim.trim());
				// how we know the trim happened or spaces removed
				//1.way--->
				
				System.out.println("Total length before trim:"+trim.length());
				System.out.println("Total length after trim:"+trim.trim().length());
				
				//2.way--->
				System.out.println(trim.trim());
				System.out.println("["+trim.trim()+"]");
				
				
				
				
				
		
	}
	

}
