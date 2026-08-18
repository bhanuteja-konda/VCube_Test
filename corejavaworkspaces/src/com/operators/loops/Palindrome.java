package com.operators.loops;

import java.util.Scanner;

public class Palindrome {
	static boolean checkPalindrome(int n) {
		boolean status = false;
		int rev = 0;
		int r = n;
		while (n > 0) {//
			int rem = n % 10;
			n = n / 10;
			rev = (rev * 10) + rem;

		}
		if (rev == r) {
			status = true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		boolean ans = checkPalindrome(n);
		if (ans) {
			System.out.println("It is a Palindrome number !!");
		} else {
			System.out.println("It is not a Palindrome number !!");
		}
		sc.close();
	}

}
