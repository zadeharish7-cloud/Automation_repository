package practice_set;

public class Employee1 extends Person {
	double salary;
	
	public Employee1() {
		super();
		System.out.println("Employee default constructor");
	}
	
	public Employee1(String name,int age,double salary) {
		super(name,age);
		this.salary=salary;
		System.out.println(" emp Parametrize constructor");
		
	}
	
	public void disply() {
		System.out.println("Emp name:"+name);
		System.out.println("emp age:"+age);
		System.out.println("emp salary:"+salary);
	}

	public static void main(String[] args) {
		Employee1 m=new Employee1();
		Employee1 m1=new Employee1("harish",29,78000);
m1.disply();
	}

}
