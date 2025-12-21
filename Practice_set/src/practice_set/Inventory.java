package practice_set;

import java.util.ArrayList;

public class Inventory {

	ArrayList<Product> products = new ArrayList<>();

	// Add product
	public void addProduct(Product p) {
		products.add(p);
	}

	// Sell product
	public void sellProduct(int productId, int sellQty) throws ProductNotFoundException, InsufficientStockException {

		Product found = null;

		// Search product by id
		for (Product p : products) {
			if (p.id == productId) {
				found = p;
				break;
			}
		}

		// Not found
		if (found == null) {
			throw new ProductNotFoundException("Product ID " + productId + " not found!");
		}

		// Insufficient stock
		if (sellQty > found.qty) {
			throw new InsufficientStockException("Not enough stock! Available: " + found.qty);
		}

		// Success
		found.qty -= sellQty;
		System.out.println("Sold " + sellQty + " of " + found.name + " successfully!");
	}

	public static void main(String[] args) {

	}

}
