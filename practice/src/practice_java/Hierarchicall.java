package practice_java;

class shape {
	void draw() {
		System.out.println("Drawing a shape...");
	}
}

class ll extends shape {
	void area() {
		System.out.println("Area of circle = πr²");
	}
}

class Rectangle extends shape {
	void area() {
		System.out.println("Area of rectangle = length × breadth");
	}
}

public class Hierarchicall {

	public static void main(String[] args) {
		
		ll c=new ll();
		c.draw();
		c.area();
		Rectangle r = new Rectangle();
		
		r.draw();
		r.area();

	}

}
