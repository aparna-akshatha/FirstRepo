package practiseProgramsForInterviews;

import java.util.Scanner;

public class ReverseAnumber {

	public static void main(String[] args) {
		
		try (Scanner s = new Scanner(System.in)) {
			System.out.println("enter the value for n");
			int n = s.nextInt();
			int rev = 0;
			
			for(int temp=n;temp!=0;temp/=10) {
				int last = temp%10;
				rev = rev*10+last;
			}
System.out.println("The reversed value of "+n+" is : " +rev);
		}
	}
}
