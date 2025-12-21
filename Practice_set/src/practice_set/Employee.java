package practice_set;

public class Employee {
	
	String name;
	int id;
	double salary;
	
	public Employee(String name,int id,double salary) {
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	
	public void incrementSalary(double amount) {
		salary=salary+amount;
//		System.out.println("The now increment salary is:"+salary);
	}
	
	public void display() {
		System.out.println("The emp name is:"+name);
		System.out.println("The emp id is:"+id);
		System.out.println("The emp salary is:"+salary);

		
	}

	public static void main(String[] args) {
		Employee m=new Employee("Harish Zade",1234,80000);
		Employee m1=new Employee("Bhairav Zade",2345,80000);
		m.display();
		m1.incrementSalary(10000);
		m1.display();
	}

}
