package section3;

public class WhenFinallyNotExecute {

	public static void main(String[] args) {
		try {
			System.out.println(10/0);
		}catch(Exception e) {
			System.out.println(e.getMessage());
			System.exit(0);
		}finally {
			System.out.println("from finally");
		}
	}
}
