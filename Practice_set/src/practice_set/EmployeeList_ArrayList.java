package practice_set;

import java.util.ArrayList;

public class EmployeeList_ArrayList {

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();
		names.add("harish");
		names.add("Om");
		names.add("Bhairav");
		names.add("Deep");
		names.add("Mayur");
		names.remove(2);
		names.set(0, "Harish Zade");
	names.add("Bhairav");
		
//	by print values in normal loop
		for(int a=0;a<names.size();a++) {
			System.out.println(names.get(a));
		}
		System.out.println("============================");
		
//		by print values in for each loop
		
		for(String a:names) {
			System.out.println(a);
		}
		
	}

}
