package com.bankingApplication;

public class BankingDemoApplication {

	public static void main(String[] args) {
		
		//Upcasting (Runtime polymorphism)
		BankAccount acc1 = new SavingsAccount("Aparna", 10000);
		BankAccount acc2 = new CurrentAccount("Shrihari Bharadwaj S", 9760000);
		
		acc1.deposit(2000);
		acc1.withdraw(200);
		acc1.calculateInterest();
		
		System.out.println("----------------------------");
		
		acc2.deposit(100);
		acc2.withdraw(1000);
		acc2.calculateInterest();
	}
}
