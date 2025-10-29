package section3.ArrayList;

import java.util.ArrayList;

public class AddMethod {

	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(87);
		a.add(165);
		System.out.println(a);
		ArrayList a1 = new ArrayList();
		a1.add(17);
		a1.add(188);
		System.out.println(a1);
		a.add(a1);
		System.out.println(a);
	}
}
