package com.gutsession;

import java.util.Scanner;

public class StringPrac03 {
	static String findDuplicates(String str) {
		str = str.toLowerCase();
		String duplicate = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (str.indexOf(ch) != str.lastIndexOf(ch)) {
				duplicate += ch;
			}
			if (duplicate.indexOf(ch) == -1) {
				duplicate += ch;
			}
		}

		return duplicate;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();
		String dup = findDuplicates(str);
		for (int i = 0; i < dup.length(); i++) {
			System.out.println(dup.charAt(i));
		}
		sc.close();
	}

}
