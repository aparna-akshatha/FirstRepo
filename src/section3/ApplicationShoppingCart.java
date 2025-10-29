package section3;

public class ApplicationShoppingCart {

	public static void main(String[] args) {
		ProductApplication laptop = new ProductApplication("Laptop", 3);
		try {
			laptop.buy(1);     // works
		//	laptop.buy(6);     // throws exception
		} catch (OutOfStockException e) {
			System.err.println(e.getMessage());
		}
		System.out.println("Order processed");
	}
}
