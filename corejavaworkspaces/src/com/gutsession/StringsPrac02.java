package com.gutsession;

import java.util.Scanner;

public class StringsPrac02 {
	static void findDuplicates(String str) {
		String str1 = "";
		for (int i = 0; i < str.length(); i++) {
			String comp = String.valueOf(str.charAt(i));
			if (str1.contains(comp)) {
				continue;
			} else if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(i))) {
				str1 += str.charAt(i);
				System.out.println(str.charAt(i));
			}
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.next();
		findDuplicates(str);

		sc.close();
	}

}
