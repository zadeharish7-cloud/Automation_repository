package practice_java;

public class Car extends Vehicle{
	
	public void display() {
		System.out.println("Car is ready to drive.");
	}

	public static void main(String[] args) {
		Car c=new Car();
		c.run();
		c.display();

	}

}
