package com.praveen.bank.service;

import java.io.*;
import java.util.ArrayList;

import com.praveen.bank.model.Account;
import com.praveen.bank.model.CurrentAccount;
import com.praveen.bank.model.SavingsAccount;

public class BankService {
	public BankService() {
		loadAccountsFromFile();
	}
	private ArrayList<Account> accounts = new ArrayList<>();
	public void addAccount(Account acc) {
		Account isExist = searchAccount(acc.getAccNumber());
		if(isExist!=null) {
			System.out.println("Cant create Account.. Account already exists");
		}
		else {
		accounts.add(acc);
		saveAccountsToFile();
		System.out.println("Account created Successfully");
		}
	}
	public Account searchAccount(int accountNumber) {
		for(Account account:accounts) {
			if(account.getAccNumber() == accountNumber) {
				return account;
			}
		}
		return null;
	}
	public void depositMoney(int accountNumber,int pin,int amount) {
		Account acc = searchAccount(accountNumber);
		if(acc==null) {
			System.out.println("Account Not Found!!");
			return;
		}
		if(!acc.verifyPin(pin)) {
			System.out.println("Incorrect Password.. Try Again");
			return;
		}
		acc.deposit(amount);
		saveAccountsToFile();
		
	}
	public void withdrawMoney(int accountNumber,int pin,int amount) {
		Account acc = searchAccount(accountNumber);
		if(acc==null) {
			System.out.println("Account Not Found!!");
			return;
		}
		if(!acc.verifyPin(pin)) {
			System.out.println("Incorrect Password.. Try Again");
			return;
		}
		acc.withdraw(amount);
		saveAccountsToFile();
		
	}
	public void showAccount() {
		if(accounts.size()==0) {
			System.out.println("No Accounts Found");
			return ;
		}
		for(Account account:accounts) {
			System.out.println(account);
		}
	}
	public void saveAccountsToFile() {
		try {
			FileWriter writer = new FileWriter("accounts.txt");
			for(Account acc:accounts) {
				String accType = acc.getClass().getSimpleName();
				int accNumber = acc.getAccNumber();
				String accHolder = acc.getAccHolderName();
				double accBalance = acc.getBalance();
				int accPin = acc.getPin();
				String line  = accType+
						","+accNumber+
						","+accHolder+
						","+accBalance+
						","+accPin;
				writer.write(line);
				writer.write("\n");
			}
			writer.close();
		} catch (IOException e) {
			System.out.println("Error Saving File");
		}
	}
	public void loadAccountsFromFile() {
		try {
			FileReader file = new FileReader("accounts.txt");
			BufferedReader reader = new BufferedReader(file);
			
			String line;
			while((line=reader.readLine())!=null) {
				String[] parts= line.split(",");
				String accType= parts[0];
				int accNumber = Integer.parseInt(parts[1]);
				String accHolder = parts[2];
				double accBalance = Double.parseDouble(parts[3]);
				int accPin = Integer.parseInt(parts[4]);
				Account acc = null;
				if(accType.equals("SavingsAccount")) {
					acc = new SavingsAccount(accNumber,accHolder,accBalance,accPin);
				}
				else if(accType.equals("CurrentAccount")) {
					acc = new CurrentAccount(accNumber,accHolder,accBalance,accPin);
				}
				else {
					continue;
				}
				accounts.add(acc);
				
			}
			reader.close();
		} catch (IOException e) {
			System.out.println("No Previous Accounts Found");
		}
	}
	public void transferMoney(int senderAccNumber,int receiverAccNumber,int senderPin, int amount) {
		Account acc1 = searchAccount(senderAccNumber);
		Account acc2 = searchAccount(receiverAccNumber);
		if(acc1==null || acc2==null) {
			System.out.println("Transaction Failed");
			return;
		}
		if(senderAccNumber == receiverAccNumber) {
			System.out.println("Can't Transact to Same Account");
			return ;
		}
		if(!acc1.verifyPin(senderPin)) {
			System.out.println("Invalid Pin");
			return ;
		}
		
		if(amount<=0) {
			System.out.println("Invalid amount");
			return;
		}
		if(acc1.getBalance()<amount) {
			System.out.println("Transaction Failed: Not Having Enough Money");
			return ;
		}
		acc1.withdraw(amount);
		acc2.deposit(amount);
		System.out.println("Transaction Successfull");
		saveAccountsToFile();
	}
	public void DeleteAccount(int accountNum,int Pin) {
		Account acc = searchAccount(accountNum);
		if(acc==null) {
			System.out.println("Account Not Exist");
			return ;
		}
		if(!acc.verifyPin(Pin)) {
			System.out.println("Incorrect Pin! ENter Correct Pin to Delete Your Account");
			return ;
		}
		accounts.remove(acc);
		saveAccountsToFile();
		System.out.println("Account Deleted Successfully..");
				
	}

}
