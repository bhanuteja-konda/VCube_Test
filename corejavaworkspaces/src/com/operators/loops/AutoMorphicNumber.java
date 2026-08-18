package com.operators.loops;

import java.util.Scanner;

public class AutoMorphicNumber {
	static boolean isAutoOrNot(int n) {
		boolean status = false;
		int count = 0;
		int target = n;
		while (n > 0) {
			count++;
			n = n / 10;
		}
		int temp = (n * n) % Math.powExact(10, count);
		if (temp == target) {
			status = true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		boolean status = isAutoOrNot(n);
		if (status) {
			System.out.println("It is an AutoMorphic Number");
		} else {
			System.out.println("Not an Automorphic Number ");
		}
		sc.close();
	}

}
