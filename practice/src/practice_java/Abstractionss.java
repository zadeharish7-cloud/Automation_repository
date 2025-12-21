package practice_java;

abstract class Vehiclell {
	abstract void start();

	void stop() {
		System.out.println("Vehical stopp");
	}
}

class Carrr extends Vehiclell {
	void start() {
		System.out.println("Car started with a key.");
	}
}

public class Abstractionss {

	public static void main(String[] args) {
		Carrr c = new Carrr();
		c.start();
		c.stop();

	}
}
