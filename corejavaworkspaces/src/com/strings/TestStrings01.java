package com.strings;

import java.util.Scanner;

public class TestStrings01 {
	static String reverse(String str) {
		String s2 = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			s2 = s2 + str.charAt(i);
		}
		return s2;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String s1 = sc.nextLine();
		String rev = reverse(s1);
		System.out.println(rev);
		if (rev.equals(s1))
			System.out.println("It is Palindrome !!");
		else
			System.out.println("Not a Palindrome!!");
		sc.close();
	}

}
