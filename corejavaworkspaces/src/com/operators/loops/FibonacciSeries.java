package com.operators.loops;

import java.util.Scanner;

public class FibonacciSeries {
	static void fibonacciSeries(int n, int n1) {
		System.out.print(0 + " " + 1);
		int sum = 0;
		for (int i = 1; i <= n - 2; i++) {
			sum += i;
			System.out.print(" " + sum);

		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Range how many fibonacci numbers should be printed : ");
		int n = sc.nextInt();
		System.out.println("Enter the value of n to find the  nth fibonacci number : ");
		int n1 = sc.nextInt();
		fibonacciSeries(n, n1);
		sc.close();
	}

}
