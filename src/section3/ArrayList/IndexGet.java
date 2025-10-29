package section3.ArrayList;

import java.util.ArrayList;

public class IndexGet {

	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(91);
		a.add(106);
		a.add(103);
		a.add(196);
		System.out.println(a);
		System.out.println(a.indexOf(10));
		System.out.println(a.indexOf(91));
		System.out.println(a.indexOf(106));
		System.out.println(a.indexOf(1));
		for(int i=0; i<a.size();i++)
		{
			Integer ele = (Integer)a.get(i);
			if(ele%2==0)
				System.out.println(ele);
		}
	}
}
