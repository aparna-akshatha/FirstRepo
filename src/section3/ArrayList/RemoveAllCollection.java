package section3.ArrayList;

import java.util.ArrayList;

public class RemoveAllCollection {

	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add("foundation");
		a.add("Eyeliner");
		a.add("lipstick");
		a.add("Kajal");
		a.add("Mascara");
		System.out.println(a);
		a.remove("lipstick");
		System.out.println(a);
		
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(40);
		System.out.println(a1);
		Object obj =10;
		a1.remove(obj); //removing object
		System.out.println(a1);
		a1.remove(2);    //removing object based on index
		System.out.println(a1);
		
		ArrayList a2 = new ArrayList();
		a2.add(55);
		a2.add(78);
		a2.add(58);
		ArrayList a3 = new ArrayList();
		a3.add(65);
		a3.add(55);
		System.out.println(a2);
		System.out.println(a3);
	//	a2.removeAll(a3);
	//	System.out.println(a2);
		a2.retainAll(a3);
		System.out.println(a2);
		a3.clear();
		System.out.println(a3);
	}
}
