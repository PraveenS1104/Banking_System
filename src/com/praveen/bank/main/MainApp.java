package com.praveen.bank.main;
import java.util.*;
import com.praveen.bank.model.Account;
import com.praveen.bank.model.CurrentAccount;
import com.praveen.bank.model.SavingsAccount;
import com.praveen.bank.service.BankService;
public class MainApp {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		BankService service = new BankService();
		
		while(true) {
			System.out.println("\n --- Banking System ---");
			System.out.println("1.Create Savings Account ");
			System.out.println("2.Create Current Account");
			System.out.println("3. Deposit Money");
			System.out.println("4. Withdraw Money");
			System.out.println("5. Show All Accounts");
			System.out.println("6. Transfer Money");
			System.out.println("7. Delete Account");
			System.out.println("8. Exit");
			System.out.print("Enter Ur Choice: ");
			int choice = scan.nextInt();
			scan.nextLine();
			switch(choice) {
			case 1: 
				System.out.print("Enter the Account_Num: ");
				int sacc_no = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Account_Holder_Name: ");
				String sname = scan.nextLine();
				System.out.print("Enter the Balance: ");
				int sbalance = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Pin: ");
				int spin = scan.nextInt();
				scan.nextLine();
				
				Account s_acc = new SavingsAccount(sacc_no,sname,sbalance,spin);
				service.addAccount(s_acc);
				break;
			case 2: 
				System.out.print("Enter the Account_Num: ");
				int cacc_no = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Account_Holder_Name: ");
				String cname = scan.nextLine();
				System.out.print("Enter the Balance: ");
				int cbalance = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Pin: ");
				int cpin = scan.nextInt();
				scan.nextLine();
				
				Account c_acc = new CurrentAccount(cacc_no,cname,cbalance,cpin);
				service.addAccount(c_acc);
				break;
			case 3:
				System.out.print("Enter the Account_Num: ");
				int D_accountNumber = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Pin: ");
				int D_Pin = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Amount: ");
				int D_amount = scan.nextInt();
				scan.nextLine();
				
				service.depositMoney(D_accountNumber, D_Pin, D_amount);
				break;
			case 4:
				System.out.print("Enter the Account_Num: ");
				int W_accountNumber = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Pin: ");
				int W_Pin = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Amount: ");
				int W_amount = scan.nextInt();
				scan.nextLine();
				
				service.withdrawMoney(W_accountNumber, W_Pin, W_amount);
				break;
			case 5:
				System.out.println("List Of Accounts");
				service.showAccount();
				break;
			case 6:
				System.out.print("Enter the Sender Acc_No: ");
				int senderAcc = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Receiver Acc_No: ");
				int receiverAcc = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Pin: ");
				int pin = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Amount: ");
				int amount = scan.nextInt();
				scan.nextLine();
				service.transferMoney(senderAcc, receiverAcc,pin, amount);
				break;
			case 7:
				System.out.print("Enter the Account_Num: ");
				int accountNumber = scan.nextInt();
				scan.nextLine();
				System.out.print("Enter the Pin: ");
				int Pin = scan.nextInt();
				scan.nextLine();
				service.DeleteAccount(accountNumber, Pin);
				break;
			case 8:
				System.out.println("Thankyou !! Exiting..");
				System.exit(0);
			default:
				System.out.println("Invalid Choice");
			}
		}
	}

}
