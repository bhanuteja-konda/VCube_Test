package com.strings;

import java.util.Arrays;
import java.util.Scanner;

public class TestStrings02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of the Array : ");
		int n = sc.nextInt();
		String[] names = new String[n];
		for (int i = 0; i < n; i++) {
			names[i] = sc.next();
		}
		boolean[] status = new boolean[n];
		for (int i = 0; i < n; i++) {
			String rev = "";
			for (int j = n - 1; j >= 0; j--) {
				rev += names[i].charAt(j);
			}
			if (rev.equals(names[i])) {
				status[i] = true;
			} else {
				status[i] = false;
			}
		}
		System.out.println(Arrays.toString(status));

		sc.close();
	}

}
