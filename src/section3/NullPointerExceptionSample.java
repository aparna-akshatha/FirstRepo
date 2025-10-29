package section3;

public class NullPointerExceptionSample {

	public static void main(String[] args) {
		String s = null;
		try {
			System.out.println(s.length());
		}catch(NullPointerException e) {
			System.out.println(e.getMessage()); //Cannot invoke "String.length()" because "s" is null
		}
}
}
