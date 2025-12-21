package collection;

import java.util.ArrayList;

public class ArrayList1 {

	public static void main(String[] args) {

//		ArrayList allows duplicate values, allows null values,
//		and it maintains insertion order automatically.

		ArrayList<Character> words = new ArrayList<Character>();

		words.add(null);
		words.add('A');
		words.add('C');
		words.add('C');
		words.add('d');
		words.add('n');
		words.add('b');
		words.add('m');//--> by add words
		System.out.println("After adding values");
		System.out.println(words);
		System.out.println("By changing values");
		words.add(0, 'h');       // --> add values through index
		words.clone();          //--> clone the entire array
		words.contains('A');   //--> give true or false by checking in this value in array
		words.get(1);         //--> getting index value
		words.indexOf('C');  //--> Gives index of C
		words.isEmpty();    //--> Gives boolean value by checking this array is empty or not
		words.remove(2);   //--> remove the index value
		words.set(3, 'q');//--> set the value of index or we can say that update the index
		words.size();    //--> give the size of array
		words.addFirst('z');
		System.out.println(words);
		
		

	}

}
