package com.arrays;

import java.util.Scanner;

public class TestArrays05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String  : ");
		String str = sc.next();
		int left = 0;
		int right = str.length() - 1;
		boolean status = true;
		while (left < right) {
			if (str.charAt(right) == str.charAt(left)) {
				left++;
				right--;
			} else {
				status = false;
			}
		}
		if (status) {
			System.out.println("Is Palindrome !!");
		} else {
			System.out.println("Not a Palindrome !!");
		}
		sc.close();
	}

}
