package section3;

import java.util.Scanner;

public class OTPApplication {

	public static void main(String[] args) {
		int otp = (int)(Math.random()*9999);
		System.out.println("your otp is:" +otp);
		int userOtp = new Scanner(System.in).nextInt();
		if(userOtp == otp)
		{
			System.out.println("OTP validation success");
		}
		else 
		try{
			throw new InvalidOTPException("invalid OTP");
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
