package practice_set;

public class Car_method_class {
	String model;
	
	public void start() {
		System.out.println("car started:"+model);
	}

	public static void main(String[] args) {
		Car_method_class q=new Car_method_class();
		q.model="Swift-desire";
		q.start();

	}

}
