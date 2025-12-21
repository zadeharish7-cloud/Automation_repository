package practice_java;

public class Circle implements Shape {

	public static void main(String[] args) {
		Circle c = new Circle();
		c.calculateArea();
		c.display();

	}

	float formulaofcircle;
	float r = 2.5f;

	public void calculateArea() {
		formulaofcircle = (3.14f * (r * r));
	}

	public void display() {
		System.out.println("The area of circle is: "+formulaofcircle);
	}

}
