package practice_set;

public class Animal {
  class Animal1{
	  
	  public void sound() {
		  System.out.println("Animal makes sound");
	  }
  }
  
  class Dog extends Animal1 {
	  public void sound() {
		  System.out.println("Dogs barks");
	  }
	  
	 public void display() {
		 super.sound();
	
	 }
	  
  }
	public static void main(String[] args) {
		Animal m=new Animal();
		
		

	}

}
