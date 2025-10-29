package com.bankingApplication;

//Inheritance and polymorphism
public class CurrentAccount extends BankAccount {
	private double interestRate = 0.02;
	
	public CurrentAccount(String accountHolderName, double balance) {
		super(accountHolderName, balance);
		System.out.println("Name: "+accountHolderName+" Balance: "+balance);
		}

	// Runtime Polymorphism (method overriding)
	@Override
	public void calculateInterest() {
		double interest = getBalance() * interestRate;
		System.out.println("Current Account Interest:" +interest);
	}
}

