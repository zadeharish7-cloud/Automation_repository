package practice_set;

public class Vehicle {
	String brand;
	int year;
	
	public Vehicle(String brand,int year) {
		this.brand=brand;
		this.year=year;
	}
	
	public void display() {
		System.out.println("the brand name is:"+brand);
		System.out.println("the brand year is:"+year);
	}

	public static void main(String[] args) {
		

	}

}
