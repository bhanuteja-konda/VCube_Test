package com.oops;

import java.util.Scanner;

public class ShoppingCart {

	private int itemsCount = 0;
	private double totalAmount = 0;

	public int getCartItems() {
		return itemsCount;
	}

	public void setCartItems(int itemsCount) {
		this.itemsCount = itemsCount;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	void addItem(int item, double amount) {
		itemsCount += item;
		totalAmount += amount;
	}

	void removeItem(int item, double amount) {
		itemsCount -= item;
		totalAmount -= amount;
	}

	void getTotal() {
		System.out.println("The total number of items in the cart : " + itemsCount);
		System.out.println("The total amount in the cart : " + totalAmount);

	}

}

class Carts {
	void main() {
		Scanner sc = new Scanner(System.in);
		ShoppingCart s = new ShoppingCart();
		String fun = "";
		String op = "";
		String ans = "";
		System.out.println("Welcome to the Shopping !!");
		System.out.println("Enter start to be in the cart !!");
		System.out.println("Enter end to get out of the cart !!");
		fun = sc.next();
		if (fun.equals("start")) {
			do {
				System.out.println("Enter add to add item");
				System.out.println("Enter remove to remove item");
				op = sc.next();
				if (op.equals("add")) {
					System.out.println("Enter the item and amount !");
					s.addItem(sc.nextInt(), sc.nextDouble());
					s.getTotal();
				} else if (op.equals("remove")) {
					System.out.println("Enter the item and amount !");
					s.removeItem(sc.nextInt(), sc.nextDouble());
					s.getTotal();
				} else {
					System.out.println("InCorrect Details entered !!");
				}
				System.out.println("Still do you want to continue ? ");
				System.out.println("Enter y for yes and n for no");
				ans = sc.next();
			} while (!ans.equals("n"));
		} else if (fun.equals("end")) {
			System.out.println("Thanks for coming to the Shopping !!");
		} else {
			System.out.println("Incorrect name entered !!");
		}
		sc.close();
	}

}
