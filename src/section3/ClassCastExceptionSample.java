package section3;

public class ClassCastExceptionSample {

	public static void main(String[] args) {
		Object o = new Object();
		try {
			ClassCastExceptionSample cces = (ClassCastExceptionSample)o;
		} catch (ClassCastException e) {
			System.out.println(e.getMessage());  //cannot be cast to class section3.ClassCastExceptionSample
		}
	}

}
