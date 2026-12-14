package com.strings;

import java.util.Scanner;

public class TestStrings03 {
	static String decodeString(String str) {

		return str;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();// programming
		String str2 = "";
		for (int i = 0; i < str.length(); i++) {
			if (str2.contains(String.valueOf(str.charAt(i)))) {
				continue;
			}
			str2 += str.charAt(i);

		}
		System.out.println(str2);
		sc.close();

	}

}
