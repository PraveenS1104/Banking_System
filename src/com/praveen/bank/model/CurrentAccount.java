package com.praveen.bank.model;

public class CurrentAccount extends Account {
	public CurrentAccount(int accountNumber, String accountHolderName,double balance,int pin) {
		super(accountNumber,accountHolderName,balance,pin);
	}

	@Override
	public void withdraw(double amount) {
		if((balance-amount)<-5000) {
			System.out.println("Insufficient Balance");
		}
		else {
			balance = balance -amount;
			System.out.println("Successfully Withdrawed  New Balance: "+balance);
		}
		
	}
}
