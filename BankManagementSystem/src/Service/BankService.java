package Service;

import java.util.HashMap;
import Model.Customer;
import Model.SavingsAccount;
import Model.Account;
import Model.CurrentAccount;

public class BankService {
	HashMap<Integer, Customer> customers = new HashMap<Integer, Customer>();
	HashMap <Integer, Account> accounts = new HashMap<Integer, Account>();
	public void createCustomer(int id, String name) {
		Customer customer = new Customer(id, name);
		customers.put(id, customer);
		System.out.println("Customer Created Successfully....");
	}

	public void createAccount(int acc_no, String name, int cust_id, String type, double balance) {
		if(customers.containsKey(cust_id)) {
			if (type.equalsIgnoreCase("Savings")) {
				Account account = new SavingsAccount(acc_no, name, customers.get(cust_id), balance);
				accounts.put(acc_no, account);
				System.out.println("Savings Account Created Succesfully");
			}
			else {
				if (type.equalsIgnoreCase("current")) {
					Account account = new CurrentAccount(acc_no, name, customers.get(cust_id), balance);
					accounts.put(acc_no, account);
					System.out.println("Current Account Created Successfully");
				}
				else {
					System.out.println("Invalid Account Type");
				}
			}
		}
	}

	public void deposit(int acc_no, double amount) {
		if (accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			account.deposit(amount);
			System.out.println("Deposited Successfully..... Current Balance "+  account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number !");
		}
		
	}

	public void withdraw(int acc_no, double amount) {
		if (accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			if (account.withdraw(amount)) {
				System.out.println("Withdraw Successfully....... " + "Current Balance " + account.getBalance());
			}
		}
		else {
			System.out.println("Invalid Account Number !");
		}
		
	}

	public void viewBalance(int acc_no) {
		if (accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			System.out.println( "Current Balance : " + account.getBalance());
		}
		else {
			System.out.println("Invalid Account Number !");
		}
		
	}

	public void viewProfile(int acc_no) {
		if (accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			System.out.println(account);
		}
		else {
			System.out.println("Invalid Account Number !");
		}
		
	}
	
}
