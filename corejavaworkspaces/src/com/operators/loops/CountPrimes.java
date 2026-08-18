package com.operators.loops;

import java.util.Scanner;

public class CountPrimes {
	static boolean isPrimes(int n) {
		boolean res = true;
		for (int j = 2; j < n; j++) {
			for (int i = 2; i < j; i++) {
				if (j % i == 0) {
					res = false;
				}
			}
		}

		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range till which we need to count the numbers : ");
		int n = sc.nextInt();
		boolean res = isPrimes(n);
		int count = 2;
		for (int i = 2; i < n; i++) {
			if (res) {
				System.out.print(i);
			}
		}
		sc.close();
	}

}
