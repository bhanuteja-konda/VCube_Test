package com.strings;

import java.util.Scanner;

public class TestStrings07 {
	static boolean findDigits(String str) {
		boolean status = false;
		for (int i = 0; i < str.length(); i++) {
			int num = str.charAt(i) - '0';
			if (num >= 0 && num <= 9) {
				status = true;
			} else {
				status = false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();
		boolean res = findDigits(str);
		System.out.println(res);
		sc.close();
	}

}
