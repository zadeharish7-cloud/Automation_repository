package collection;

import java.util.HashMap;

public class HashMap1 {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap<>();
		hm.put(7, "Har");
		hm.put(1, "Harish");
		hm.put(2, "Om");
		hm.put(9, null);
		hm.put(3, "Vidya");
		hm.put(7, "Harish");
		hm.put(null, null);
		hm.put(null, "Zade");
		hm.put(null, null);
		hm.put(null, "New");
		hm.put(4, null);
		hm.put(6, null);
		hm.put(5, "Om");
		
          hm.clone();
          hm.containsKey(7);
          hm.containsValue(null);
          hm.entrySet();
          hm.equals(4);
//          hm.notify();
//          hm.forEach(null);
          hm.get(hm);
          hm.getClass();
          hm.getOrDefault(1, null);
          hm.hashCode();
          hm.isEmpty();
          hm.keySet();
          hm.remove(4);
          hm.remove(1, null);
          hm.replace(null, null);
          hm.replace(5, "Om", "omya");
          hm.size();
          hm.values();  
          System.out.println( hm.size());
		System.out.println(hm);  // Random order

	}

}
