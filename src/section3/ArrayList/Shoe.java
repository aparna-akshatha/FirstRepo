package section3.ArrayList;

public class Shoe {
	int sid;
	String name;
	double price;
	String type;

	public Shoe(int sid, String name, double price, String type) {

		this.sid = sid;
		this.name = name;
		this.price = price;
		this.type = type;

	}

	@Override
	public String toString() {
		return "sid=" + sid + ", name=" + name + ", price=" + price + ", type=" + type + "\n";
	}

}
