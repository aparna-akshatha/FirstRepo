package section3;

import java.util.Scanner;

public class AadharApplication {

	public static void main(String[] args) {
		
		System.out.println("Enter your Aadhar number");
		long aan = new Scanner(System.in).nextLong();
		long temp = aan;
		int count = 0;
		while(temp!=0)
		{	count++;
			temp/=10;
		}try {
		throw new InvalidAadharNumberException(count==12?aan+ " is valid aadhar number":aan+ " is not valid Aadhar number");
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
}
