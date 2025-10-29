package com.bankingApplication;

//Abstraction
abstract class BankAccount {
		private String accountHolderName;
		private double balance;

//Constructor
public BankAccount(String accountHolderName, double balance) {
	this.accountHolderName = accountHolderName;
	this.balance =balance;
}

//Encapsulation (private fields +getters/setters)
public String getAccountHolderName() {
	return accountHolderName;
}

public double getBalance() {
	return balance;
}

//User-defined Methods
public void deposit(double amount) {
	balance += amount;
	System.out.println(amount+ " deposited. New balance:" +balance);
}

public void withdraw(double amount) {
	if(balance >=amount) {
		balance -= amount;
		System.out.println(amount+ " Withdrawn. New balance:" +balance);
	}	else {
		System.out.println("Insufficient balance!");
	}
	}
//Abstract method (to be implemented differently by subclasses)
public abstract void calculateInterest();
}

