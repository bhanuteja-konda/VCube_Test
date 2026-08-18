package com.operators.loops;

import java.util.Scanner;

public class PrintnthFibonacciNum {
	static void fibNum(int n) {
//		System.out.print(0 + " " + 1);
		int sum = 0;
		int count = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
			count++;
			if (count == sum) {
				System.out.println(sum);
			}

		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n to find the  nth fibonacci number : ");
		int n = sc.nextInt();
		fibNum(n);
		sc.close();
	}

}
