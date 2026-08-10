package com.operators.loops;

import java.util.Scanner;

//Sum of multiples of 5.
class LoopsAss7 {
	static int sumOfmultiplesOfNum(int n, int m) {
		int sum = 0;
		for (int i = 1; i <= m; i++) {
			sum += (n * i);
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		System.out.println("Enter the range for the number : ");
		int m = sc.nextInt();
		int res = sumOfmultiplesOfNum(n, m);
		System.out.println("The sum of multiples for the given number will be  :  " + res);
		sc.close();
	}

}
