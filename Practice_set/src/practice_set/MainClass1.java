package practice_set;

public class MainClass1 {

	public static void main(String[] args) {

		Inventory store = new Inventory();

		// Add products
		store.addProduct(new Product(1, "Mobile", 15000, 10));
		store.addProduct(new Product(2, "Laptop", 55000, 5));
		store.addProduct(new Product(3, "Headphones", 1500, 20));

		System.out.println("------ Successful Sale ------");
		try {
			store.sellProduct(1, 2); // Success
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		System.out.println("\n------ Insufficient Stock ------");
		try {
			store.sellProduct(2, 10); // Should throw InsufficientStockException
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		System.out.println("\n------ Product Not Found ------");
		try {
			store.sellProduct(99, 1); // Should throw ProductNotFoundException
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
