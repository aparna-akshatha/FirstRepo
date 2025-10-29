package section3;

import java.lang.reflect.Method;

public class GetClass {

	public static void main(String[] args) {
		String s = "java";
		Class c = s.getClass();
		System.out.println(c.getName());
		Method m[] = c.getMethods();
		for(Method me:m)
			System.out.println(me);
	}
}
