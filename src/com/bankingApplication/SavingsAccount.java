package com.bankingApplication;

//Inheritance and polymorphism
public class SavingsAccount extends BankAccount{
	private double interestRate = 0.05;

	public SavingsAccount(String accountHolderName, double balance) {
		super(accountHolderName, balance);
		}
	
// Runtime Polymorphism (method overriding)
	@Override
	public void calculateInterest() {
		double interest = getBalance() * interestRate;
		System.out.println("Savings Account Interest:" +interest);
	}
}
