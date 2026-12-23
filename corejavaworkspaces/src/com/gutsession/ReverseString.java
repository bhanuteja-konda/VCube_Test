package com.gutsession;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();
		String res1 = bruteRev(str);
		System.out.println("Reverse Number is : " + res1);
		String res2 = optimalRev(str);
		System.out.println("Optimal Rev String is : " + res2);
		String res3 = secondOptimalRev(str);
		System.out.println("Optimal Rev String is : " + res3);
		sc.close();
	}

	private static String secondOptimalRev(String str) {

		char[] ch = str.toCharArray();
		int n = ch.length;
		for (int i = 0; i <= n / 2; i++) {
			char temp = ch[n - i - 1];
			ch[n - i - 1] = ch[i];
			ch[i] = temp;
		}
		String rev = String.valueOf(ch);
		return rev;
	}

	private static String optimalRev(String str) {
		StringBuilder st = new StringBuilder(str);
		String rev = st.reverse().toString();
		return rev;
	}

	private static String bruteRev(String str) {
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			rev += str.charAt(i);
		}
		return rev;
	}

}
