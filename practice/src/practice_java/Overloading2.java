package practice_java;

class Animall {
	void sound() {
		System.out.println("Animal makes a sound");
	}
}

class Dogg extends Animall {
	void sound() {
		System.out.println("Dog barks");
	}
}

public class Overloading2 {
	
public static void main(String[] args) {
	
	Animall a=new Animall();
	a.sound();
	Dogg g=new Dogg();
	g.sound();
}

}
