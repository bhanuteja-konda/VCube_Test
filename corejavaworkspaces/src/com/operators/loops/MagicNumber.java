package com.operators.loops;

import java.util.Scanner;

public class MagicNumber {
	static boolean magicOrNot(int n) {
		boolean status = false;
		int r = 0;
		int sum = 0;
		// 1729
		while (n > 9) {
			sum = 0;
			while (n > 0) {
				r = n % 10;
				sum += r;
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
		boolean status = magicOrNot(n);
		if (status) {
			System.out.println("It is a Magic Number !!");
		} else {
			System.out.println("It is not a Magic Number !");
		}
		sc.close();
	}

}
