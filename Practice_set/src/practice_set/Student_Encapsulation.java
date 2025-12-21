package practice_set;

public class Student_Encapsulation {
	
	private String name;
	private int age;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public static void main(String[] args) {
		Student_Encapsulation m=new Student_Encapsulation();
		m.setAge(20);
		m.setName("Harish");
		System.out.println(m.getAge());
		System.out.println(m.getName());

	}

}
