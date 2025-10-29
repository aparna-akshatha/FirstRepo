package section3.ArrayList;

import java.util.TreeSet;

public class Shop {

	public static void main(String[] args) {
		
		UserSortingByPriceOnAsc ascPrice = new UserSortingByPriceOnAsc();
		TreeSet<Shoe> t = new TreeSet(ascPrice);
		
		t.add(new Shoe(11, "puma",5000, "running"));
		t.add(new Shoe(1, "nike",12000, "sports"));
		t.add(new Shoe(45, "bata",500, "casuals"));
		t.add(new Shoe(12, "adiddas",9000, "floaters"));
		t.add(new Shoe(2, "sketchers",8000, "sports"));
	
		for(Shoe s:t)
			System.out.println(s);
	}
}
