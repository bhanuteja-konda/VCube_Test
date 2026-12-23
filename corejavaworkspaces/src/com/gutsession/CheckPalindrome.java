package com.gutsession;

import java.util.Scanner;

public class CheckPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();
		boolean res1 = findPalindrome(str);
		if (res1)
			System.out.println("Is Palindrome !!");
		else {
			System.out.println("Not a Palindrome !!");
		}
		boolean res3 = secondOptimalIsPalindrome(str);
		if (res3)
			System.out.println("Is Palindrome !!");
		else {
			System.out.println("Not a Palindrome !!");
		}
		sc.close();

	}

	private static boolean secondOptimalIsPalindrome(String str) {
		boolean ans = false;
		char[] ch = str.toCharArray();
		int n = ch.length;
		for (int i = 0; i <= n / 2; i++) {
			char temp = ch[n - i - 1];
			ch[n - i - 1] = ch[i];
			ch[i] = temp;
		}
		String rev = String.valueOf(ch);
		if (str.equals(rev))
			ans = true;
		return ans;
	}

	private static boolean findPalindrome(String str) {
		boolean ans = false;
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			rev += str.charAt(i);
		}
		if (str.equals(rev))
			ans = true;
		return ans;
	}

}
