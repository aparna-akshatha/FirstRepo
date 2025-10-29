package section3;

public class ProductApplication {

	private String name;
	private int stock;

	public ProductApplication(String name, int stock) {
		this.name = name;
		this.stock = stock;
	}

	public void buy(int quantity) throws OutOfStockException {
		if (quantity > stock) {
			throw new OutOfStockException("Sorry, " + name + " is out of stock!");
		} else {
			stock -= quantity;
			System.out.println("Purchase successful! Remaining stock: " + stock);
		}
	}
}
