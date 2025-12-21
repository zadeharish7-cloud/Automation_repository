package collection;

import java.util.HashSet;

public class HashSet1 {

	public static void main(String[] args) {
		HashSet<Integer> Numbers = new HashSet<Integer>();

//		Rules:
//			it does not execute the duplicate value
//			it accept the null value
//			it does not follow the insertion order

//		These are the main methods you will use:
//			add()
//			remove()
//			contains()
//			isEmpty()
//			size()
//			clear()
//			iterator()
//			Note:
//			Set does NOT support get(index) because it has no index.

		Numbers.add(null);
		Numbers.add(2);
		Numbers.add(5);
		Numbers.add(7);
		for (int i = 1; i <= 10; i++) {
			Numbers.add(i);

		}
		System.out.println(Numbers);
		System.out.println(Numbers.size());
		Numbers.remove(45);
		Numbers.clone();
		Numbers.contains(4);
		Numbers.equals(5);

		Numbers.isEmpty();
		System.out.println(Numbers);
		Numbers.clear();
	}

}
