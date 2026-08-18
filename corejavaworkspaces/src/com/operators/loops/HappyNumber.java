package com.operators.loops;

import java.util.Scanner;

public class HappyNumber {
	static boolean happyOrNot(int n) {
		boolean status = false;
		int sum = 0;
		int rem = 0;
		if (n == 1 || n == 7) {
			status = true;
		}
		while (n > 9) {
			sum = 0;
			while (n > 0) {
				rem = n % 10;
				sum += (rem * rem);
				n = n / 10;
			}
			n = sum;
		}
		if (sum == 1) {
			status = true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		boolean status = happyOrNot(n);
		if (status) {
			System.out.println("It is a Happy Number !!");
		} else {
			System.out.println("Not a Happy Number !!");
		}
		sc.close();
	}

}
