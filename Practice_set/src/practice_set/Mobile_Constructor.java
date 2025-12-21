package practice_set;

public class Mobile_Constructor {
	
	String brand;

	int price;
	
	Mobile_Constructor(String brand,int price){
		this.brand=brand;
		this.price=price;
	}

	void showDetails() {
		System.out.println("Brand is:"+brand+" Price is:"+price);
	}
 
	public static void main(String[] args) {
		Mobile_Constructor n=new Mobile_Constructor("Samsung", 15000);
		Mobile_Constructor n1=new Mobile_Constructor("Vivo", 20000);
		n.showDetails();
		n1.showDetails();

	}

}
