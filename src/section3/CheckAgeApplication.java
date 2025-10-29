package section3;

import java.util.Scanner;

public class CheckAgeApplication {

	public static void main(String[] args) throws InvalidAgeException {
			
		System.out.println("Enter your age");
		int age = new Scanner(System.in).nextInt();
		if(age >= 18 && age <=35)
		{
			System.out.println("Congratulations...you are eligible");
		}
			else {
			throw new InvalidAgeException("you are not eligible");
		}
		}
}