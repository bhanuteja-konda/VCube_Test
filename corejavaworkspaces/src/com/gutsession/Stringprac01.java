package com.gutsession;

import java.util.Scanner;

public class Stringprac01 {
	static String binAdd(String s1, String s2) {
		int ans = Integer.parseInt(s1, 2) + Integer.parseInt(s2, 2);
		String res = Integer.toBinaryString(ans);
		return res;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String 1 : ");
		String str1 = sc.next();
		System.out.println("Enter the String 2 : ");
		String str2 = sc.next();
		String res = binAdd(str1, str2);
		System.out.println(res);
		sc.close();

	}

}
