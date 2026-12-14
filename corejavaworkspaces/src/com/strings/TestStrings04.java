package com.strings;

import java.util.Scanner;

public class TestStrings04 {
	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.nextLine();

		String[] words = str.split(" ");// java

		for (String word : words) {
			char ch = (char) (word.charAt(0) - 32);
			word = word.replace(word.charAt(0), ch);
			System.out.print(word + " ");
		}

		sc.close();
	}
}
