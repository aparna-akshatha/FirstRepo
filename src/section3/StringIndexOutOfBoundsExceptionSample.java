package section3;

public class StringIndexOutOfBoundsExceptionSample {

	public static void main(String[] args) {
		try {
			String s = "I LOVE MY COUNTRY";
			System.out.println(s.length());
			System.out.println(s.charAt(10));
			System.out.println(s.charAt(41));
		}catch(StringIndexOutOfBoundsException e)
		{
			System.out.println(e.getMessage());
		}
	}
}
