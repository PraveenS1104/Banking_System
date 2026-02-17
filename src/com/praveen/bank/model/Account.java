package com.praveen.bank.model;

public abstract class Account {
	private int accountNumber;
	private String accountHolderName;
	protected double balance;
	protected int pin;
	
	public Account(int accountNumber, String accountHolderName,double balance,int pin){
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.pin=pin;
		}
	
	public double getBalance() {
		return balance;
	}
	public int getAccNumber() {
		return accountNumber;
	}
	public String getAccHolderName() {
		return accountHolderName;
	}
	public int getPin() {
		return pin;
	}
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Deposited Successfully New Balance: "+getBalance());
		}
	}
	public abstract void withdraw(double amount);
	
	public boolean verifyPin(int pin) {
		return this.pin== pin;
	}
	@Override
	public String toString() {
		return "Account Number: "+accountNumber+
				" Account Holder Name: "+accountHolderName+
				" Balance:"+balance ;
	}
}
