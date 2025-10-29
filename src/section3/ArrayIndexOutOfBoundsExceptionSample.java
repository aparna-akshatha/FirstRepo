package section3;

public class ArrayIndexOutOfBoundsExceptionSample {

	public static void main(String[] args) {
		try {
			int a[] = {1,4,2,5};
			System.out.println(a[1]);
			System.out.println(a[3]);
			System.out.println(a[9]);
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
