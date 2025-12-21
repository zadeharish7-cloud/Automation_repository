package practice_java;

public class BabyDog extends Dog {
	
//	→ Method: weeps() → prints "Baby dog is weeping..."
	public void weeps() {
		System.out.println("Baby dog is weeping...");
	}
	
	public static void main(String[] args) {
		BabyDog b=new BabyDog();
		b.eat();
		b.bark();
		b.weeps();
	}

}
