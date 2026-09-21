package com.exception;

import java.util.Scanner;

public class ATM {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Amount : ");
		String amount = sc.next();
		try {
			double damount = Integer.parseInt(amount);
			System.out.println(damount);

		} catch (NumberFormatException e) {
			System.out.println("Number Format Exception !!");
		}
		int[] arr = { 250, 300, 52, 64, 25 };
		try {
			System.out.println("Enter the Transaction number : ");
			int transnum = sc.nextInt();
			System.out.println(arr[transnum]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(" Array Index Out Of Bounds Exception !!");
		}
		System.out.println("Enter the name of the Account Holder : ");
		String sname = null;
		try {
			System.out.println(sname.length());
		} catch (NullPointerException e) {
			System.out.println("Null Pointer Exception !!");
		}

		sc.close();
	}

}
