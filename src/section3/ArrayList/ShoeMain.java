package section3.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class ShoeMain {

	public static void main(String[] args) {
		ArrayList<Shoe> a1 = new ArrayList();

		a1.add(new Shoe(1, "puma", 2000, "sports"));
		a1.add(new Shoe(2, "nike", 5000, "running"));
		a1.add(new Shoe(3, "bata", 8000, "casual"));
		a1.add(new Shoe(4, "addidas", 10000, "sports"));

		Iterator<Shoe> i = a1.iterator();

		while (i.hasNext()) {
			Shoe s = i.next();
			System.out.println(s.sid + " " + s.name + " " + s.price + " " + s.type);
		}
	}
}
