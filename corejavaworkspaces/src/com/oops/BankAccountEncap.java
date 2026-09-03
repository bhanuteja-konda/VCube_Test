package com.oops;

import java.util.Scanner;

public class BankAccountEncap {
	private long accNum;
	private String accName;
	private double bal = 5000;

	public long getaccNum() {
		return accNum;
	}

	public void setaccNum(long accNum) {
		this.accNum = accNum;
	}

	public String getaccName() {
		return accName;
	}

	public void getaccName(String accName) {
		this.accName = accName;
	}

	public double getbal() {
		return bal;
	}

	public void setbal(double bal) {
		this.bal = bal;
	}

	public double deposit(double amount) {
		bal = bal + amount;
		return bal;
	}

	public void withdraw(double amount) {
		if (amount > bal) {
			System.out.println("Withdraw amount is greater than the current balance !");
		}
		if (amount < 0) {
			System.out.println("Enter a Valid amount !!");
		}
		bal = bal - amount;
	}

}

class BankAccount2 {
	void main() {
		System.out.println("Welcome to My Bank !!!");
		BankAccountEncap b = new BankAccountEncap();
		b.setaccNum(9573921099L);
		b.getaccName("Bhanu Teja Konda");
		b.setbal(15000.00);
		System.out.println("Current Balance : " + b.getbal());
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Amount : ");
		int amount = sc.nextInt();
		System.out.println("Enter 1 to WithDraw : ");
		System.out.println("Enter 2 to Deposit : ");
		int n = sc.nextInt();
		if (n == 1) {
			b.withdraw(amount);
			System.out.println("New Balance : " + b.getbal());
		} else {
			b.deposit(amount);
			System.out.println("New Balance : " + b.getbal());
		}
		sc.close();
	}
}
