package com.strings;

import java.util.Scanner;

public class TestStrings05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();
		String s1 = "";
		String s2 = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (Character.isDigit(ch)) {
				s2 = s2 + ch;
			} else {
				s1 = s1 + ch;
			}
		}
		str = s1 + s2;
		System.out.println(str);
		sc.close();

	}

}
