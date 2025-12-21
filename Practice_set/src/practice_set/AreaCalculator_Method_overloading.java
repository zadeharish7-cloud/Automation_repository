package practice_set;

public class AreaCalculator_Method_overloading {
	void area(int side) {
		int Area = side * side;
		System.out.println("Area of Square is:" + Area);
	}

	void area(int length, int width) {
		int Area = length * width;
		System.out.println("Area of rectangle is:" + Area);
	}

	void area(double radius) {
		double area = 3.14 * (radius * radius);
		System.out.println("The area of circle is:" + area);
	}

	public static void main(String[] args) {
		AreaCalculator_Method_overloading a=new AreaCalculator_Method_overloading();
		a.area(5);
	    a.area(6, 5);
	    a.area(5.1);
	}

}
