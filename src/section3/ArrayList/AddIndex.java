package section3.ArrayList;

import java.util.ArrayList;

public class AddIndex {

	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		ArrayList a2  = new ArrayList();
		a2.add(60);
		a2.add(80);
		System.out.println(a1);
		System.out.println(a2);
		a1.add(1,90);
		a1.addAll(a2);
		System.out.println(a1);
	}
}
