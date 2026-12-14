package com.strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class TestStrings06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Integer[] arr = { 1, 2, 3, 9, 8, 7 };
		Arrays.sort(arr, Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));
		// to remove duplicates
		HashSet<Integer> set = new HashSet<>();
		for (int n : arr) {
			set.add(n);
		}
		System.out.println(set);
		String s = "Bhanu";
		String ns = new StringBuilder(s).reverse().toString();
		System.out.println(ns);

		char[] ch = s.toCharArray();

		String res = String.valueOf('a');
		System.out.println(res);
		Arrays.sort(ch);
		System.out.println(Arrays.toString(ch));
		sc.close();
	}

}
