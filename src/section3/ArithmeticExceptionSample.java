package section3;

import java.util.Scanner;

public class ArithmeticExceptionSample {

	public static void main(String[] args) {
		System.out.println("Main Start");
		Scanner s = new Scanner(System.in);
		System.out.println("Enter two numbers");
		int a=s.nextInt(),b=s.nextInt();
		try {
			System.out.println(a/b);
		}catch(ArithmeticException e) {
//			System.out.println("cant / by zero");
//			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		System.out.println("Main end");
	}
}
