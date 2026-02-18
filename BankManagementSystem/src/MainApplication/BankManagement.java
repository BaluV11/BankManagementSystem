package MainApplication;
import java.util.*;

import Service.BankService;

public class BankManagement {
	public static void main(String[] args) {
		BankService bankService = new BankService();
		Scanner sc = new Scanner(System.in);
		int service;
		do {
		System.out.println("Enter the Service \n"
				+ "1.Create Customer\n"
				 +"2.Create Account\n"
				+"3.Deposit Amount\n"
				 +"4.Withdraw Amount\n"
				+"5.View Balance\n"
				 +"6.View Account\n"
				+"7.Exit\n"
				 +"==============================\n");
		
		service = sc.nextInt();
		switch(service) {
		case 1 -> {
			System.out.println("Enter Customer Id : ");
			int id = sc.nextInt();
			System.out.println("Enter Name : ");
			String name = sc.next();
			bankService.createCustomer(id, name);
		}
		case 2 -> {
			System.out.println("Enter Account Number : ");
			int acc_no = sc.nextInt();
			System.out.println("Enter Name : ");
			String name = sc.next();
			System.out.println("Enter Customer Id : ");
			int cust_id = sc.nextInt();
			System.out.println("Enter AccountType : ");
			String type = sc.next();
			System.out.println("Enter Balance : ");
			double balance = sc.nextDouble();
			bankService.createAccount(acc_no, name, cust_id, type, balance);
		}
		case 3 -> {
			System.out.println("Enter Account Number : ");
			int acc_no = sc.nextInt();
			System.out.println("Enter Amount to deposit : ");
			double amount = sc.nextDouble();
			bankService.deposit(acc_no, amount);
		}
		case 4 -> {
			System.out.println("Enter Account Number");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to deposit");
			double amount = sc.nextDouble();
			bankService.withdraw(acc_no, amount);
		}
		case 5 ->{
			System.out.println("Enter Account Number");
			int acc_no = sc.nextInt();
			bankService.viewBalance(acc_no);
		}
		case 6 ->{
			System.out.println("Enter Account Number");
			int acc_no = sc.nextInt();
			bankService.viewProfile(acc_no);
		}
		case 7 -> {
			System.out.println("Thank You for visiting us.....\n Byeee.....");
		}
		default -> {
			System.out.println("Invalid Service !");
		}
		}
		}
		while(service!=7);
	}
}
