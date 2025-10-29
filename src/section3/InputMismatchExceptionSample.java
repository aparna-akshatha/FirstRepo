package section3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputMismatchExceptionSample {

	public static void main(String[] args) {
		try {
			Scanner s = new Scanner(System.in);
			System.out.println("enter a number");
			int n =s.nextInt();
			System.out.println(n%2==0?n+ "is even": n+ "is odd");
			}catch(InputMismatchException e) {
				System.out.println(e.getMessage());
			}
	}
}
