package practice_set;

public class Student {
	
	String name;
	int age;
	String course;
	
	public Student(String name,int age,String course) {
		this.name=name;
		this.age=age;
		this.course=course;
	}

	public void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(course);
	}
	
	public static void main(String[] args) {
		Student m=new Student("harish",25,"java");
		m.display();
	}

}
