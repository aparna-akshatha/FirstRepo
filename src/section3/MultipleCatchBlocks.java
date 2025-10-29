package section3;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		try {
			System.out.println(10/0);
		}catch(ClassCastException e) {
			System.out.println("from CCE blcok");
		}catch(NullPointerException e) {
			System.out.println("from NPE block");
		}catch(Exception e) {
			System.out.println("from Exception block");
		}
	}
}
