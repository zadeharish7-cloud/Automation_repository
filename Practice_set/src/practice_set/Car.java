package practice_set;

public class Car extends Vehicle {
	int numberOfDoors;

	public Car(String brand, int year, int numberOfdoors) {
		super(brand, year);
		this.numberOfDoors = numberOfDoors;
	}

	public void display() {
		super.display();
		System.out.println("the number of door is:" + numberOfDoors);
	}

	public static void main(String[] args) {
		Car m = new Car("honda",2025,4);
		m.display();

	}

}
