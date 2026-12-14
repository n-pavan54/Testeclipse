package com.javafundamentals;

public class BankAccount {
	long accountNumber;
	String accountHolderName;
	double balance;

	BankAccount(long accountNo, String accountHN, double bal) {
		this.accountNumber = accountNo;
		this.accountHolderName = accountHN;
		this.balance = bal;
	}

	void deposit(double d) {
		balance += d;
		System.out.println("the amount " + d + " is deposited successfully!!");
	}

	void withdraw(double w) {
		if (w > 0 && w <= balance) {
			balance -= w;
			System.out.println("the amount " + w + " withdrawn sucessfully!!");
		} else {
			System.out.println("insufficient funds!!");
		}
	}

	void checkBalance() {
		System.out.println("The Avalilable Balance is:" + balance);
	}

	void display() {
		System.out.println("The Account number is :" + accountNumber);
		System.out.println("The name of account holder is: " + accountHolderName);
		System.out.println("The Account balance " + balance + " fetched Sucessfully!!");

	}

	public static void main(String[] args) {
		BankAccount b = new BankAccount(2017960123L, "Nerella Pavan", 100000.00);
		BankAccount b1 = new BankAccount(2020960123L, "Gajji Abhi", 120000.00);
		b.deposit(10000.00);
		b.withdraw(120000.00);
		b.checkBalance();
		b.display();
		System.out.println("---------------------------------------------------------------");
		b1.deposit(20000.00);
		b1.withdraw(100000.00);
		b1.checkBalance();
		b1.display();
	}

}
